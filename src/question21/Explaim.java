package question21;

public class Explaim {
}
/*
Question 21 – AI Assisted Debugging

Original Buggy Code:

public class Main {

    public static void main(String[] args) {

        String state = "RELEASED";
        int revision = 1

        if(state == "RELEASED") {
            System.out.println("Part is Released");
        }

        if(revision = 1) {
            System.out.println("Revision A");
        }

    }

}

-----------------------------------------

AI Prompt

Debug the following Java program.
Identify all syntax errors and logical errors.
Explain each issue and provide the corrected code.

-----------------------------------------

AI Response Summary

The AI identified three issues.

1. A semicolon was missing after the revision variable declaration.
2. The code used == to compare Strings. It should use .equals() for String comparison.
3. The assignment operator (=) was used instead of the comparison operator (==) in the if condition.

The AI corrected these issues and provided the updated Java code.

-----------------------------------------

Manual Verification

I manually verified the corrected code by:

• Checking that the missing semicolon was added.
• Replacing == with .equals() for String comparison.
• Replacing = with == for integer comparison.
• Running the program successfully.
• Verifying that the output matched the expected result.

*/
