package question3;

import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

        String[] revisions = {
                "P001-A",
                "P001-B",
                "P001-C",
                "P002-A",
                "P002-B",
                "P003-A"
        };

        HashMap<String, String> latestRevision = new HashMap<>();

        for (String part : revisions) {

            String[] data = part.split("-");

            String partNumber = data[0];
            String revision = data[1];

            if (!latestRevision.containsKey(partNumber) ||
                    revision.compareTo(latestRevision.get(partNumber)) > 0)
            { latestRevision.put(partNumber, revision); } }

            System.out.println("Latest Revision of Each Part");
        System.out.println(latestRevision);

            for (String partNumber : latestRevision.keySet()) {

                System.out.println(
                        partNumber + " - " +
                               latestRevision.get(partNumber)
                );
            }
        }
    }