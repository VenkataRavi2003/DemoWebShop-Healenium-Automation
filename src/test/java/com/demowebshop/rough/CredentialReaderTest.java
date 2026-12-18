
package com.demowebshop.rough;

import com.demowebshop.utilities.CredentialReader;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CredentialReaderTest {

    @Test
    public void verifyCredentialsAreAvailable() {

        String email =
                CredentialReader.getCredential("TEST_USER_EMAIL");

        String password =
                CredentialReader.getCredential("TEST_USER_PASSWORD");

        assertNotNull(email);
        assertFalse(email.isBlank());

        assertNotNull(password);
        assertFalse(password.isBlank());

        System.out.println("Email environment variable is configured.");
        System.out.println("Password environment variable is configured.");
    }
}
