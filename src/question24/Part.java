package question24;

import java.time.LocalDate;

public class Part {

    private String partNumber;
    private String partName;
    private String revision;
    private String lifecycleState;
    private String partType;
    private String createdBy;
    private LocalDate createdDate;

    public Part() {
    }

    public Part(String partNumber,
                String partName,
                String revision,
                String lifecycleState,
                String partType,
                String createdBy,
                LocalDate createdDate) {

        this.partNumber = partNumber;
        this.partName = partName;
        this.revision = revision;
        this.lifecycleState = lifecycleState;
        this.partType = partType;
        this.createdBy = createdBy;
        this.createdDate = createdDate;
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

    public String getLifecycleState() {
        return lifecycleState;
    }

    public void setLifecycleState(String lifecycleState) {
        this.lifecycleState = lifecycleState;
    }

    public String getPartType() {
        return partType;
    }

    public void setPartType(String partType) {
        this.partType = partType;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }
}