package question12;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
public class PartController {

    @Autowired
    PartService service;

    @GetMapping("/parts")
    public Collection<Part> getAllParts() {

        return service.getAllParts();

    }

    @GetMapping("/parts/{partNumber}")
    public Part getPart(@PathVariable String partNumber) {

        return service.getPart(partNumber);

    }

    @PostMapping("/parts")
    public String addPart(@RequestBody Part part) {

        return service.addPart(part);

    }

    @PutMapping("/parts/{partNumber}/state")
    public String updateState(@PathVariable String partNumber,
                              @RequestParam String state) {

        return service.updateState(partNumber, state);

    }

    @DeleteMapping("/parts/{partNumber}")
    public String deletePart(@PathVariable String partNumber) {

        return service.deletePart(partNumber);

    }

}
