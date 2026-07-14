package question23;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class ProductService {

    ArrayList<ProductContainer> containers = new ArrayList<>();
    ArrayList<String> auditLogs = new ArrayList<>();


    public void createContainer(ProductContainer container) {

        if (container.containerCode.isEmpty() || container.containerName.isEmpty()) {
            System.out.println("Mandatory fields missing.");
            return;
        }

        for (ProductContainer pc : containers) {

            if (pc.containerCode.equals(container.containerCode)) {
                System.out.println("Duplicate Container Code.");
                return;
            }
        }

        containers.add(container);

        auditLogs.add("Created : " + container.containerCode);

        System.out.println("Product container created successfully : "
                + container.containerCode);
    }


    public void updateMetadata(String code, String customer,
                               String region,
                               String email) {

        for (ProductContainer pc : containers) {

            if (pc.containerCode.equals(code)) {

                pc.customerName = customer;
                pc.region = region;
                pc.ownerEmail = email;
                pc.modifiedDate = LocalDateTime.now();

                auditLogs.add("Metadata Updated : " + code);

                System.out.println("Metadata updated for " + code);

                return;
            }

        }

        System.out.println("Container not found.");
    }


    public void changeLifecycle(String code, String newState) {

        for (ProductContainer pc : containers) {

            if (pc.containerCode.equals(code)) {

                String oldState = pc.lifecycleState;

                boolean valid =

                        (oldState.equals("CREATED") && newState.equals("ACTIVE"))

                                ||

                                (oldState.equals("ACTIVE") && newState.equals("ON_HOLD"))

                                ||

                                (oldState.equals("ON_HOLD") && newState.equals("ACTIVE"))

                                ||

                                (oldState.equals("ACTIVE") && newState.equals("CLOSED"));


                if (valid) {

                    pc.lifecycleState = newState;

                    auditLogs.add("Lifecycle Changed : " + oldState + " -> " + newState);

                    System.out.println("Lifecycle changed from "
                            + oldState + " to " + newState);

                } else {

                    System.out.println("Invalid lifecycle transition from "
                            + oldState + " to " + newState);

                }

                return;

            }

        }

        System.out.println("Container not found.");

    }


    public void searchByCode(String code) {

        for (ProductContainer pc : containers) {

            if (pc.containerCode.equals(code)) {

                System.out.println(pc);

                return;

            }

        }

        System.out.println("Container not found.");

    }


    public void listAllContainers() {

        for (ProductContainer pc : containers) {

            System.out.println("---------------------");

            System.out.println(pc);

        }

    }


    public void printAuditLog() {

        System.out.println("\nAudit Log");

        for (String log : auditLogs) {

            System.out.println(log);

        }

    }

}