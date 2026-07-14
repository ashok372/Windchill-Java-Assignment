package question23;

import java.time.LocalDateTime;

public class ProductContainer {

    String containerCode;
    String containerName;
    String customerName;
    String region;
    String ownerEmail;
    String lifecycleState;
    LocalDateTime createdDate;
    LocalDateTime modifiedDate;

    public ProductContainer(String containerCode,
                            String containerName,
                            String customerName,
                            String region,
                            String ownerEmail,
                            String lifecycleState) {

        this.containerCode = containerCode;
        this.containerName = containerName;
        this.customerName = customerName;
        this.region = region;
        this.ownerEmail = ownerEmail;
        this.lifecycleState = lifecycleState;
        this.createdDate = LocalDateTime.now();
        this.modifiedDate = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Code : " + containerCode +
                "\nName : " + containerName +
                "\nCustomer : " + customerName +
                "\nRegion : " + region +
                "\nOwner : " + ownerEmail +
                "\nState : " + lifecycleState;
    }
}