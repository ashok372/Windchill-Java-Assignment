package question23;

public class Main {

    public static void main(String[] args) {

        ProductService service = new ProductService();


        ProductContainer p1 = new ProductContainer(
                "EV-BAT-001",
                "EV Battery",
                "ABC Motors",
                "India",
                "owner@gmail.com",
                "CREATED"
        );


        service.createContainer(p1);


        ProductContainer duplicate = new ProductContainer(
                "EV-BAT-001",
                "Battery",
                "XYZ",
                "India",
                "abc@gmail.com",
                "CREATED"
        );

        service.createContainer(duplicate);


        service.changeLifecycle("EV-BAT-001", "ACTIVE");


        service.updateMetadata(
                "EV-BAT-001",
                "Tesla",
                "USA",
                "tesla@gmail.com"
        );


        service.changeLifecycle("EV-BAT-001", "CLOSED");


        service.changeLifecycle("EV-BAT-001", "ACTIVE");


        service.searchByCode("EV-BAT-001");


        service.listAllContainers();


        service.printAuditLog();

    }

}