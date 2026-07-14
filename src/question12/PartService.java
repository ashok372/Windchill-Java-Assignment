package question12;

import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Service
public class PartService {

    Map<String, Part> parts = new HashMap<>();

    // Load Sample Data
    public PartService() {

        parts.put("P001",
                new Part("P001", "Battery", "A", "RELEASED"));

        parts.put("P002",
                new Part("P002", "Motor", "B", "INWORK"));

        parts.put("P003",
                new Part("P003", "Wheel", "A", "RELEASED"));

    }

    // GET ALL PARTS
    public Collection<Part> getAllParts() {

        return parts.values();

    }

    // GET PART BY NUMBER
    public Part getPart(String partNumber) {

        return parts.get(partNumber);

    }

    // ADD PART
    public String addPart(Part part) {

        if (parts.containsKey(part.getPartNumber())) {

            return "Part Already Exists";

        }

        parts.put(part.getPartNumber(), part);

        return "Part Added Successfully";

    }

    // UPDATE STATE
    public String updateState(String partNumber,
                              String state) {

        Part part = parts.get(partNumber);

        if (part == null) {

            return "Part Not Found";

        }

        part.setState(state);

        return "State Updated Successfully";

    }

    // DELETE PART
    public String deletePart(String partNumber) {

        if (!parts.containsKey(partNumber)) {

            return "Part Not Found";

        }

        parts.remove(partNumber);

        return "Part Deleted Successfully";

    }

}