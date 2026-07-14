package question2;

public class Main {

    public static boolean isValidTransition(String currentState, String targetState) {

        if (currentState.equals("INWORK") &&
                targetState.equals("UNDER_REVIEW")) {
            return true;
        }

        if (currentState.equals("UNDER_REVIEW") &&
                targetState.equals("RELEASED")) {
            return true;
        }

        if (currentState.equals("RELEASED") &&
                targetState.equals("OBSOLETE")) {
            return true;
        }

        return false;
    }

    public static void checkTransition(String currentState, String targetState) {

        System.out.println("--------------------------------");
        System.out.println("Current State : " + currentState);
        System.out.println("Target State  : " + targetState);

        if (isValidTransition(currentState, targetState)) {
            System.out.println("Result        : Valid Lifecycle Transition");
        } else {
            System.out.println("Result        : Invalid Lifecycle Transition");
        }
    }

    public static void main(String[] args) {

        checkTransition("INWORK", "UNDER_REVIEW");
        checkTransition("INWORK", "RELEASED");
        checkTransition("UNDER_REVIEW", "RELEASED");
        checkTransition("RELEASED", "OBSOLETE");
        checkTransition("OBSOLETE", "INWORK");
    }
}