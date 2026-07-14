package question25;

public class BOMProcessingResult {

    private int rowNumber;
    private String parentPartNumber;
    private String childPartNumber;
    private String action;
    private String status;
    private String message;

    public BOMProcessingResult() {
    }

    public BOMProcessingResult(int rowNumber,
                               String parentPartNumber,
                               String childPartNumber,
                               String action,
                               String status,
                               String message) {

        this.rowNumber = rowNumber;
        this.parentPartNumber = parentPartNumber;
        this.childPartNumber = childPartNumber;
        this.action = action;
        this.status = status;
        this.message = message;
    }

    public int getRowNumber() {
        return rowNumber;
    }

    public void setRowNumber(int rowNumber) {
        this.rowNumber = rowNumber;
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

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}