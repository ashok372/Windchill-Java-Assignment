package question8;

import java.io.BufferedReader;
import java.io.FileReader;

public class Main {

    public static void main(String[] args) {

        String fileName = "parts_validation.csv";

        try {

            BufferedReader br = new BufferedReader(new FileReader(fileName));

            br.readLine(); // Skip Header

            String line;

            int rowNumber = 2;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                Part part = new Part(
                        data[0],
                        data[1],
                        data[2],
                        data[3]
                );

                // Part Number Validation
                if (part.partNumber.isEmpty()) {
                    System.out.println("Row " + rowNumber + " : Part Number is missing");
                }

                // Part Name Validation
                if (part.partName.isEmpty()) {
                    System.out.println("Row " + rowNumber + " : Part Name is missing");
                }

                // Revision Validation
                if (!part.revision.matches("[A-Z]")) {
                    System.out.println("Row " + rowNumber + " : Revision must be a single uppercase letter");
                }

                // State Validation
                if (!(part.state.equals("INWORK")
                        || part.state.equals("UNDER_REVIEW")
                        || part.state.equals("RELEASED")
                        || part.state.equals("OBSOLETE"))) {

                    System.out.println("Row " + rowNumber + " : Invalid Lifecycle State");
                }

                rowNumber++;

            }

            br.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

}
