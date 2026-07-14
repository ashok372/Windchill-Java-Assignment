package question19;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Part> parts = Arrays.asList(

                new Part("P001", "RELEASED"),
                new Part("P002", "INWORK"),
                new Part("P003", "RELEASED")

        );

        for (Part part : parts) {

            if (part.state.equals("RELEASED")) {

                System.out.println(part.number);

            }

        }

    }
}