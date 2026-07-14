package question14;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ProductService {

    Map<String, ProductContainer> containers = new HashMap<>();

    public String createContainer(ProductContainer container) {

        if (container.getContainerName() == null ||
                container.getContainerName().isBlank()) {

            return "Error : Container Name is mandatory";
        }

        if (container.getContainerCode() == null ||
                container.getContainerCode().isBlank()) {

            return "Error : Container Code is mandatory";
        }

        if (containers.containsKey(container.getContainerCode())) {

            return "Error : Duplicate Container Code";
        }

        if (!(container.getRegion().equalsIgnoreCase("APAC")
                || container.getRegion().equalsIgnoreCase("EMEA")
                || container.getRegion().equalsIgnoreCase("AMER"))) {

            return "Error : Invalid Region";
        }

        if (!container.getOwnerEmail().contains("@")) {

            return "Error : Invalid Email";
        }

        container.setStatus("CREATED");

        containers.put(container.getContainerCode(), container);

        return "Product container created successfully";
    }

}