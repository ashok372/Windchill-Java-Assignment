package question11;

public class Part {

    String partNumber;
    String partName;
    String state;

    public Part(String partNumber, String partName, String state) {

        this.partNumber = partNumber;
        this.partName = partName;
        this.state = state;

    }

    public void displayPart() {

        System.out.println("Part Number : " + partNumber);
        System.out.println("Part Name   : " + partName);
        System.out.println("State       : " + state);
        System.out.println("-------------------------");

    }

}