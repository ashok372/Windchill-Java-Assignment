package question4;

import java.util.HashSet;

public class Main {

    public static void main(String[] args) {

        String[] partNumbers = {
                "P1001",
                "P1002",
                "P1003",
                "P1001",
                "P1004",
                "P1002"
        };

        HashSet<String> uniqueParts = new HashSet<>();

        HashSet<String> duplicateParts = new HashSet<>();

        for (String part : partNumbers) {

            if (uniqueParts.contains(part)) {
                duplicateParts.add(part);
            } else {
                uniqueParts.add(part);
            }
        }

        System.out.println("Duplicate Part Numbers");
    

        for(String pat : duplicateParts){
            System.out.println(pat);
        }
        }
    }
