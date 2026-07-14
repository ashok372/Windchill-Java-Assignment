package question14;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product-containers")
public class ProductController {

    @Autowired
    ProductService service;

    @PostMapping
    public Response createContainer(@RequestBody ProductContainer container) {

        String result = service.createContainer(container);

        if (result.equals("Product container created successfully")) {

            return new Response(
                    result,
                    container.getContainerCode(),
                    container.getStatus()
            );

        }

        return new Response(
                result,
                "",
                "FAILED"
        );

    }

}