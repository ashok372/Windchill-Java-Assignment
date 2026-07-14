package question18;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<String> productUsers = new ArrayList<>();

        productUsers.add("Amit");
        productUsers.add("Sneha");
        productUsers.add("Rahul");
        productUsers.add("Priya");

        ArrayList<String> libraryUsers = new ArrayList<>();

        libraryUsers.add("Sneha");
        libraryUsers.add("Priya");

        System.out.println("Users to be added to Library:");

        for (String user : productUsers) {

            if (!libraryUsers.contains(user)) {

                System.out.println(user);

            }

        }

    }

}