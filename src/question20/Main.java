package question20;

public class Main {
    public static void process(String lifecycleState) {

        if (lifecycleState == null) {
            System.out.println("Invalid");
            return;
        }

        if (lifecycleState.equals("RELEASED")) {

            System.out.println("Released");

        } else if (lifecycleState.equals("INWORK")) {

            System.out.println("In Work");

        } else if (lifecycleState.equals("UNDER_REVIEW")) {

            System.out.println("Under Review");

        } else {

            System.out.println("Invalid");

        }
    }}