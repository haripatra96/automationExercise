package utils;

import java.util.UUID;

public class RandomUtils {

    private RandomUtils() {}

    public static String generateRandomEmail() {
        return "MyTest" + UUID.randomUUID().toString().substring(0, 5) + "@mytest.com";
    }
}
