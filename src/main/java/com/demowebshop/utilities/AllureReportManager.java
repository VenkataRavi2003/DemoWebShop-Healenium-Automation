
package com.demowebshop.utilities;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.stream.Stream;

import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class AllureReportManager {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("HH-mm-ss");

    public static void main(String[] args) {

        Path projectDirectory = Paths.get("").toAbsolutePath();

        Path resultsDirectory =
                projectDirectory.resolve("target/allure-results");

        LocalDateTime now = LocalDateTime.now();

        String date = now.format(DATE_FORMAT);
        String time = now.format(TIME_FORMAT);

        Path reportDirectory =
                projectDirectory.resolve(
                        Paths.get("reports", date, time));

        Path archiveDirectory =
                projectDirectory.resolve(
                        Paths.get("reports", "raw-results", date, time));

        try {

            if (!Files.isDirectory(resultsDirectory)) {
                throw new IllegalStateException(
                        "Allure results directory not found: "
                                + resultsDirectory);
            }

            // Archive raw Allure results.
            copyDirectory(resultsDirectory, archiveDirectory);

            System.out.println(
                    "Allure results archived at: " + archiveDirectory);

            // Generate timestamped HTML report.
            Files.createDirectories(reportDirectory);

            generateAllureReport(resultsDirectory, reportDirectory);

            Path indexFile = reportDirectory.resolve("index.html");

            if (!Files.exists(indexFile)) {
                throw new IllegalStateException(
                        "Allure report index.html was not generated.");
            }

            System.out.println(
                    "Allure report generated: " + indexFile);

            // Open report through Allure local server.
//            openReport(reportDirectory);//if we uncomment this line, it will open the report in the browser automatically after generation.

            // Check actual Maven test results.
            boolean testsFailed = hasFailedTests(
                    projectDirectory.resolve("target/surefire-reports"));

            // Remove temporary results after archiving and report generation.
            deleteDirectory(resultsDirectory);

            if (testsFailed) {
                throw new IllegalStateException(
                        "One or more Cucumber scenarios failed. "
                                + "The Allure report was generated successfully.");
            }

            System.out.println("All Cucumber scenarios passed.");

        } catch (Exception e) {

            System.err.println(
                    "Allure reporting failed: " + e.getMessage());

            throw new RuntimeException(e);
        }
    }

    // Copies raw Allure results into a timestamped archive.
    private static void copyDirectory(
            Path source,
            Path destination) throws IOException {

        Files.walkFileTree(source, new SimpleFileVisitor<>() {

            @Override
            public FileVisitResult preVisitDirectory(
                    Path directory,
                    java.nio.file.attribute.BasicFileAttributes attributes)
                    throws IOException {

                Path target = destination.resolve(
                        source.relativize(directory));

                Files.createDirectories(target);

                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult visitFile(
                    Path file,
                    java.nio.file.attribute.BasicFileAttributes attributes)
                    throws IOException {

                Files.copy(
                        file,
                        destination.resolve(source.relativize(file)),
                        StandardCopyOption.REPLACE_EXISTING);

                return FileVisitResult.CONTINUE;
            }
        });
    }

    // Generates the Allure HTML report using the Allure CLI.
    private static void generateAllureReport(
            Path resultsDirectory,
            Path reportDirectory)
            throws IOException, InterruptedException {

        String command = "allure generate \""
                + resultsDirectory
                + "\" -o \""
                + reportDirectory
                + "\"";

        ProcessBuilder builder;

        if (System.getProperty("os.name")
                .toLowerCase().contains("win")) {

            builder = new ProcessBuilder(
                    "cmd.exe", "/c", command);

        } else {

            builder = new ProcessBuilder(
                    "sh", "-c", command);
        }

        builder.redirectErrorStream(true);

        Process process = builder.start();

        try (var reader = process.inputReader()) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println("[Allure] " + line);
            }
        }

        int exitCode = process.waitFor();

        if (exitCode != 0) {
            throw new IllegalStateException(
                    "Allure CLI report generation failed. Exit code: "
                            + exitCode);
        }
    }

    // Checks Maven Surefire XML reports for test failures and errors.
    private static boolean hasFailedTests(
            Path reportsDirectory) throws Exception {

        if (!Files.isDirectory(reportsDirectory)) {
            throw new IllegalStateException(
                    "Surefire reports directory not found: "
                            + reportsDirectory);
        }

        try (Stream<Path> files = Files.list(reportsDirectory)) {

            var reportFiles = files
                    .filter(path -> path.getFileName().toString()
                            .startsWith("TEST-"))
                    .filter(path -> path.toString().endsWith(".xml"))
                    .toList();

            if (reportFiles.isEmpty()) {
                throw new IllegalStateException(
                        "No Surefire XML test reports found.");
            }

            int totalFailures = 0;
            int totalErrors = 0;

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            // Secure XML parsing.
            factory.setFeature(
                    "http://apache.org/xml/features/disallow-doctype-decl",
                    true);

            factory.setAttribute(
                    javax.xml.XMLConstants.ACCESS_EXTERNAL_DTD, "");

            factory.setAttribute(
                    javax.xml.XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");

            for (Path reportFile : reportFiles) {

                var document = factory.newDocumentBuilder().parse(
                        reportFile.toFile());

                Element root = document.getDocumentElement();

                if ("testsuite".equals(root.getTagName())) {

                    totalFailures += Integer.parseInt(
                            root.getAttribute("failures"));

                    totalErrors += Integer.parseInt(
                            root.getAttribute("errors"));

                } else {

                    NodeList suites =
                            root.getElementsByTagName("testsuite");

                    for (int i = 0; i < suites.getLength(); i++) {

                        Element suite = (Element) suites.item(i);

                        totalFailures += Integer.parseInt(
                                suite.getAttribute("failures"));

                        totalErrors += Integer.parseInt(
                                suite.getAttribute("errors"));
                    }
                }
            }

            System.out.println(
                    "Surefire failures: " + totalFailures);

            System.out.println(
                    "Surefire errors: " + totalErrors);

            return totalFailures > 0 || totalErrors > 0;
        }
    }

    // Opens the generated Allure report through its local server.
    private static void openReport(
            Path reportDirectory) throws IOException {

        String command = "allure open \""
                + reportDirectory
                + "\"";

        ProcessBuilder builder = new ProcessBuilder(
                "cmd.exe", "/c", command);

        builder.redirectErrorStream(true);

        builder.start();

        System.out.println(
                "Opening Allure report through local server...");
    }

    // Deletes temporary Allure results after successful report generation.
    private static void deleteDirectory(
            Path directory) throws IOException {

        if (!Files.exists(directory)) {
            return;
        }

        try (Stream<Path> paths = Files.walk(directory)) {

            for (Path path : paths
                    .sorted(Comparator.reverseOrder())
                    .toList()) {

                Files.delete(path);
            }
        }
    }
}
