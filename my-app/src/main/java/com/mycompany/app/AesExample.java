
package com.mycompany.app;

import org.springframework.security.crypto.encrypt.Encryptors;
import org.springframework.security.crypto.encrypt.TextEncryptor;

public class AesExample {

    public static void main(String[] args) {
        // Password for AES encryption
        String password = "mySecretPassword";
        // Salt must be 16 hex characters
        String salt = "1234567890abcdef";

        // Create AES encryptor
        TextEncryptor encryptor = Encryptors.text(password, salt);

        // Original message
        String originalMessage = "Hello, this is a secret message!";

        // Encrypt the message
        String encryptedMessage = encryptor.encrypt(originalMessage);
        System.out.println("Encrypted: " + encryptedMessage);

        // Decrypt the message
        String decryptedMessage = encryptor.decrypt(encryptedMessage);
        System.out.println("Decrypted: " + decryptedMessage);
    }
}
