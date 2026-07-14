package question15;

public class Main {

    public static boolean canPerformAction(
            String role,
            String state,
            String action) {

        if (role.equals("Admin")) {
            return true;
        }

        // Designer can edit only INWORK parts
        if (role.equals("Designer")
                && state.equals("INWORK")
                && action.equals("Edit")) {

            return true;
        }

        // Reviewer can approve only UNDER_REVIEW parts
        if (role.equals("Reviewer")
                && state.equals("UNDER_REVIEW")
                && action.equals("Approve")) {

            return true;
        }

        // All other combinations are denied
        return false;
    }

    public static void checkAccess(String role, String state, String action) {

        System.out.println("--------------------------------");
        System.out.println("Role   : " + role);
        System.out.println("State  : " + state);
        System.out.println("Action : " + action);

        if (canPerformAction(role, state, action)) {
            System.out.println("Result : Access Granted");
        } else {
            System.out.println("Result : Access Denied");
        }
    }

    public static void main(String[] args) {

        checkAccess("Designer", "INWORK", "Edit");

        checkAccess("Designer", "RELEASED", "Edit");

        checkAccess("Reviewer", "UNDER_REVIEW", "Approve");

        checkAccess("Reviewer", "INWORK", "Approve");

        checkAccess("Admin", "RELEASED", "Delete");
    }
}