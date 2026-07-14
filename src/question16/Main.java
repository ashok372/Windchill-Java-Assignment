package question16;

public class Main {

    public static String generateNextPartNumber(String lastPartNumber) {

        String number = lastPartNumber.substring(2);

        int nextNumber = Integer.parseInt(number);

        nextNumber++;

        return String.format("P-%04d", nextNumber);

    }

    public static void main(String[] args) {

        String lastPartNumber = "P-0025";

        String nextPartNumber = generateNextPartNumber(lastPartNumber);

        System.out.println("Last Part Number : " + lastPartNumber);

        System.out.println("Next Part Number : " + nextPartNumber);

    }

}