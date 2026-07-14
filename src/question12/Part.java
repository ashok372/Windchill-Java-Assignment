package question12;

public class Part {

    private String partNumber;
    private String partName;
    private String revision;
    private String state;

    // Default Constructor
    public Part() {
    }

    // Parameterized Constructor
    public Part(String partNumber,
                String partName,
                String revision,
                String state) {

        this.partNumber = partNumber;
        this.partName = partName;
        this.revision = revision;
        this.state = state;
    }

    public String getPartNumber() {
        return partNumber;
    }

    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }

    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public String getRevision() {
        return revision;
    }

    public void setRevision(String revision) {
        this.revision = revision;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
}