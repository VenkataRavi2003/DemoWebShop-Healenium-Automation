
package com.demowebshop.utilities;

public class CredentialReader {

    private CredentialReader() {
        // Prevent object creation
    }

    public static String getCredential(String key) {

        String value = System.getenv(key);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing environment variable: " + key
            );
        }

        return value;
    }
}
