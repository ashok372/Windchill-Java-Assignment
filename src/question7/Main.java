package question7;


import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Part> parts = new ArrayList<>();
        String fileName = "parts.csv";
        try {

            BufferedReader br = new BufferedReader(new FileReader(fileName));

            // Skip the header row
            br.readLine();

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                Part part = new Part(
                        data[0],
                        data[1],
                        data[2],
                        data[3]
                );

                parts.add(part);

            }

            br.close();

        } catch (Exception e) {

            System.out.println("Error : " + e.getMessage());

        }

        System.out.println("All Parts");

        for (Part part : parts) {

            part.displayPart();

        }

        System.out.println("\nReleased Parts");

        for (Part part : parts) {

            if (part.state.equals("RELEASED")) {

                part.displayPart();

            }

        }

    }

}
