package question24;

public class PartUsageLink {

    private Part parentPart;
    private Part childPart;
    private int quantity;
    private String unitOfMeasure;
    private int lineNumber;
    private int findNumber;
    private String referenceDesignator;

    public PartUsageLink() {
    }

    public PartUsageLink(Part parentPart,
                         Part childPart,
                         int quantity,
                         String unitOfMeasure,
                         int lineNumber,
                         int findNumber,
                         String referenceDesignator) {

        this.parentPart = parentPart;
        this.childPart = childPart;
        this.quantity = quantity;
        this.unitOfMeasure = unitOfMeasure;
        this.lineNumber = lineNumber;
        this.findNumber = findNumber;
        this.referenceDesignator = referenceDesignator;
    }

    public Part getParentPart() {
        return parentPart;
    }

    public void setParentPart(Part parentPart) {
        this.parentPart = parentPart;
    }

    public Part getChildPart() {
        return childPart;
    }

    public void setChildPart(Part childPart) {
        this.childPart = childPart;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getUnitOfMeasure() {
        return unitOfMeasure;
    }

    public void setUnitOfMeasure(String unitOfMeasure) {
        this.unitOfMeasure = unitOfMeasure;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(int lineNumber) {
        this.lineNumber = lineNumber;
    }

    public int getFindNumber() {
        return findNumber;
    }

    public void setFindNumber(int findNumber) {
        this.findNumber = findNumber;
    }

    public String getReferenceDesignator() {
        return referenceDesignator;
    }

    public void setReferenceDesignator(String referenceDesignator) {
        this.referenceDesignator = referenceDesignator;
    }
}