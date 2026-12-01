package utils;

import java.nio.file.Files;
import java.nio.file.Paths;

public class PayloadManager {

    public static String loadPayload(
            String fileName,
            String name,
            String email,
            String gender,
            String status)
            throws Exception {

        String payload =
                Files.readString(
                        Paths.get(
                                "src/main/resources/payloads/"
                                        + fileName));

        return payload
                .replace("${name}", name)
                .replace("${email}", email)
                .replace("${gender}", gender)
                .replace("${status}", status);
    }
}