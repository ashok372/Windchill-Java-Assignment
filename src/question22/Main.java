package question22;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static boolean validateContainer(
            String containerName,
            String containerCode,
            String region,
            String ownerEmail,
            Set<String> existingCodes) {

        if (containerName == null || containerName.isEmpty()) {
            System.out.println("Container name is required.");
            return false;
        }

        if (containerCode == null || containerCode.isEmpty()) {
            System.out.println("Container code is required.");
            return false;
        }

        if (existingCodes.contains(containerCode)) {
            System.out.println("Duplicate container code.");
            return false;
        }

        if (!(region.equals("APAC")
                || region.equals("EMEA")
                || region.equals("AMER"))) {

            System.out.println("Invalid region.");
            return false;
        }

        if (!ownerEmail.contains("@")) {
            System.out.println("Invalid owner email.");
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        Set<String> existingCodes = new HashSet<>();

        existingCodes.add("EV-BAT-001");

        boolean result = validateContainer(
                "Battery Program",
                "EV-BAT-002",
                "APAC",
                "owner@example.com",
                existingCodes);

        if (result) {
            System.out.println("Validation Successful");
        } else {
            System.out.println("Validation Failed");
        }

    }

}