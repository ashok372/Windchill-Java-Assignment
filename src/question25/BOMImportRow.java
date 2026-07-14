package question25;

public class BOMImportRow {

    private int level;

    private String parentPartNumber;
    private String parentPartName;

    private String childPartNumber;
    private String childPartName;

    private String childRevision;
    private String childLifecycleState;

    private int quantity;

    private String unit;

    private int lineNumber;

    private String findNumber;

    private String referenceDesignator;

    private String action;

    public BOMImportRow() {
    }

    public BOMImportRow(int level,
                        String parentPartNumber,
                        String parentPartName,
                        String childPartNumber,
                        String childPartName,
                        String childRevision,
                        String childLifecycleState,
                        int quantity,
                        String unit,
                        int lineNumber,
                        String findNumber,
                        String referenceDesignator,
                        String action) {

        this.level = level;
        this.parentPartNumber = parentPartNumber;
        this.parentPartName = parentPartName;
        this.childPartNumber = childPartNumber;
        this.childPartName = childPartName;
        this.childRevision = childRevision;
        this.childLifecycleState = childLifecycleState;
        this.quantity = quantity;
        this.unit = unit;
        this.lineNumber = lineNumber;
        this.findNumber = findNumber;
        this.referenceDesignator = referenceDesignator;
        this.action = action;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String getParentPartNumber() {
        return parentPartNumber;
    }

    public void setParentPartNumber(String parentPartNumber) {
        this.parentPartNumber = parentPartNumber;
    }

    public String getParentPartName() {
        return parentPartName;
    }

    public void setParentPartName(String parentPartName) {
        this.parentPartName = parentPartName;
    }

    public String getChildPartNumber() {
        return childPartNumber;
    }

    public void setChildPartNumber(String childPartNumber) {
        this.childPartNumber = childPartNumber;
    }

    public String getChildPartName() {
        return childPartName;
    }

    public void setChildPartName(String childPartName) {
        this.childPartName = childPartName;
    }

    public String getChildRevision() {
        return childRevision;
    }

    public void setChildRevision(String childRevision) {
        this.childRevision = childRevision;
    }

    public String getChildLifecycleState() {
        return childLifecycleState;
    }

    public void setChildLifecycleState(String childLifecycleState) {
        this.childLifecycleState = childLifecycleState;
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

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }
}