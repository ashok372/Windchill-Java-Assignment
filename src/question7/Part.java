package question7;

public class Part {

    String partNumber;
    String partName;
    String revision;
    String state;

    public Part(String partNumber, String partName,
                String revision, String state) {

        this.partNumber = partNumber;
        this.partName = partName;
        this.revision = revision;
        this.state = state;
    }

    public void displayPart() {

        System.out.println("----------------------------");
        System.out.println("Part Number : " + partNumber);
        System.out.println("Part Name   : " + partName);
        System.out.println("Revision    : " + revision);
        System.out.println("State       : " + state);
    }

}
