package question6;

import java.util.ArrayList;

public class Main {

    public static void searchParts(ArrayList<Part> parts, String material, String state) {

        System.out.println("\nSearch Result");
        System.out.println("Material : " + material);
        System.out.println("State    : " + state);

        boolean found = false;

        for (Part part : parts) {

            if (part.material.equals("Steel")
                    && part.state.equals("RELEASED")) {

                part.displayPart();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching parts found.");
        }
    }

    public static void main(String[] args) {

        ArrayList<Part> parts = new ArrayList<>();

        parts.add(new Part(
                "P001", "Bolt",
                "Steel", "RELEASED", "Ashok"));

        parts.add(new Part(
                "P002", "Nut",
                "Steel", "INWORK", "Rahul"));

        parts.add(new Part(
                "P003", "Shaft",
                "Aluminium", "RELEASED", "Kumar"));

        parts.add(new Part(
                "P004", "Bracket",
                "Steel", "RELEASED", "John"));

        searchParts(parts, "Steel", "RELEASED");
    }
}