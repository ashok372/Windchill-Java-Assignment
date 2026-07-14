package question6;

public class Part {

    String partNumber;
    String partName;
    String material;
    String state;
    String createdBy;

    public Part(String partNumber, String partName,
                String material, String state,
                String createdBy) {

        this.partNumber = partNumber;
        this.partName = partName;
        this.material = material;
        this.state = state;
        this.createdBy = createdBy;
    }

    public void displayPart() {
        System.out.println("--------------------------------");
        System.out.println("Part Number : " + partNumber);
        System.out.println("Part Name   : " + partName);
        System.out.println("Material    : " + material);
        System.out.println("State       : " + state);
        System.out.println("Created By  : " + createdBy);
    }
}
