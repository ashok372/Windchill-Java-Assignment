package question14;

public class ProductContainer {

    private String containerName;
    private String containerCode;
    private String customerName;
    private String region;
    private String ownerEmail;
    private String status;

    public ProductContainer() {
    }

    public ProductContainer(String containerName,
                            String containerCode,
                            String customerName,
                            String region,
                            String ownerEmail,
                            String status) {

        this.containerName = containerName;
        this.containerCode = containerCode;
        this.customerName = customerName;
        this.region = region;
        this.ownerEmail = ownerEmail;
        this.status = status;
    }

    public String getContainerName() {
        return containerName;
    }

    public void setContainerName(String containerName) {
        this.containerName = containerName;
    }

    public String getContainerCode() {
        return containerCode;
    }

    public void setContainerCode(String containerCode) {
        this.containerCode = containerCode;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getOwnerEmail() {
        return ownerEmail;
    }

    public void setOwnerEmail(String ownerEmail) {
        this.ownerEmail = ownerEmail;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}