package org.example.utils;

import org.apache.commons.lang3.RandomStringUtils;
import java.util.Random;

public class TestDataGenerator {

    private static final Random random = new Random();

    public static String generateRandomEmail() {
        String randomString = RandomStringUtils.randomAlphabetic(8).toLowerCase();
        return "testuser" + randomString + "@testmail.com";
    }

    public static String generateRandomName() {
        String[] firstNames = {"João", "Maria", "Pedro", "Ana", "Carlos", "Lucia", "Rafael", "Fernanda"};
        String[] lastNames = {"Silva", "Santos", "Oliveira", "Souza", "Lima", "Costa", "Pereira", "Almeida"};
        return firstNames[random.nextInt(firstNames.length)] + " " + lastNames[random.nextInt(lastNames.length)];
    }

    public static String generateRandomPassword() {
        return RandomStringUtils.randomAlphanumeric(8) + "123";
    }

    public static String generateRandomPhone() {
        return "11" + RandomStringUtils.randomNumeric(9);
    }

    public static String generateRandomZipCode() {
        return RandomStringUtils.randomNumeric(5) + "-" + RandomStringUtils.randomNumeric(3);
    }

    public static class ValidUser {
        public static final String EMAIL = "testuser@automation.com";
        public static final String PASSWORD = "password123";
        public static final String NAME = "Test User";
    }

    public static class InvalidCredentials {
        public static final String INVALID_EMAIL = "invalid@test.com";
        public static final String INVALID_PASSWORD = "wrongpassword";
        public static final String EMPTY_EMAIL = "";
        public static final String EMPTY_PASSWORD = "";
    }
}
