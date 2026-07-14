package question13;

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

        if (partNumber == null || partNumber.isBlank()) {
            return null;
        }

        return parts.get(partNumber);
    }

    // ADD PART
    public String addPart(Part part) {

        // Mandatory Part Number
        if (part.getPartNumber() == null ||
                part.getPartNumber().isBlank()) {

            return "Error : Part Number is mandatory";
        }

        // Mandatory Part Name
        if (part.getPartName() == null ||
                part.getPartName().isBlank()) {

            return "Error : Part Name is mandatory";
        }

        // Duplicate Check
        if (parts.containsKey(part.getPartNumber())) {

            return "Error : Duplicate Part Number";
        }

        // State Validation
        if (!(part.getState().equalsIgnoreCase("RELEASED")
                || part.getState().equalsIgnoreCase("INWORK")
                || part.getState().equalsIgnoreCase("OBSOLETE"))) {

            return "Error : Invalid State";
        }

        parts.put(part.getPartNumber(), part);

        return "Part Added Successfully";
    }

    // UPDATE STATE
    public String updateState(String partNumber, String state) {

        if (partNumber == null || partNumber.isBlank()) {

            return "Error : Part Number is mandatory";
        }

        Part part = parts.get(partNumber);

        if (part == null) {

            return "Error : Part Not Found";
        }

        // Validate State
        if (!(state.equalsIgnoreCase("RELEASED")
                || state.equalsIgnoreCase("INWORK")
                || state.equalsIgnoreCase("OBSOLETE"))) {

            return "Error : Invalid State";
        }

        part.setState(state);

        return "State Updated Successfully";
    }

    // DELETE PART
    public String deletePart(String partNumber) {

        if (partNumber == null || partNumber.isBlank()) {

            return "Error : Part Number is mandatory";
        }

        if (!parts.containsKey(partNumber)) {

            return "Error : Part Not Found";
        }

        parts.remove(partNumber);

        return "Part Deleted Successfully";
    }

}