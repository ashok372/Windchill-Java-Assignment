package question25;

public class PartUsageLink {

    private String parentPartNumber;
    private String childPartNumber;
    private int quantity;
    private String unit;
    private int lineNumber;
    private String findNumber;
    private String referenceDesignator;

    public PartUsageLink() {
    }

    public PartUsageLink(String parentPartNumber,
                         String childPartNumber,
                         int quantity,
                         String unit,
                         int lineNumber,
                         String findNumber,
                         String referenceDesignator) {

        this.parentPartNumber = parentPartNumber;
        this.childPartNumber = childPartNumber;
        this.quantity = quantity;
        this.unit = unit;
        this.lineNumber = lineNumber;
        this.findNumber = findNumber;
        this.referenceDesignator = referenceDesignator;
    }

    public String getParentPartNumber() {
        return parentPartNumber;
    }

    public void setParentPartNumber(String parentPartNumber) {
        this.parentPartNumber = parentPartNumber;
    }

    public String getChildPartNumber() {
        return childPartNumber;
    }

    public void setChildPartNumber(String childPartNumber) {
        this.childPartNumber = childPartNumber;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(int lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getFindNumber() {
        return findNumber;
    }

    public void setFindNumber(String findNumber) {
        this.findNumber = findNumber;
    }

    public String getReferenceDesignator() {
        return referenceDesignator;
    }

    public void setReferenceDesignator(String referenceDesignator) {
        this.referenceDesignator = referenceDesignator;
    }
}