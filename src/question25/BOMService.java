package question25;

import java.util.ArrayList;
import java.util.List;

public class BOMService {

    private List<PartUsageLink> links = new ArrayList<>();

    public List<BOMProcessingResult> process(List<BOMImportRow> rows) {

        List<BOMProcessingResult> results = new ArrayList<>();

        int row = 2;

        for (BOMImportRow r : rows) {

            if (r.getLevel() <= 0) {

                results.add(new BOMProcessingResult(
                        row,
                        r.getParentPartNumber(),
                        r.getChildPartNumber(),
                        r.getAction(),
                        "FAILED",
                        "Level should be greater than 0"));

                row++;
                continue;
            }

            if (r.getParentPartNumber().isBlank() ||
                    r.getChildPartNumber().isBlank()) {

                results.add(new BOMProcessingResult(
                        row,
                        r.getParentPartNumber(),
                        r.getChildPartNumber(),
                        r.getAction(),
                        "FAILED",
                        "Parent or Child Part Number is blank"));

                row++;
                continue;
            }

            if (r.getParentPartNumber().equals(r.getChildPartNumber())) {

                results.add(new BOMProcessingResult(
                        row,
                        r.getParentPartNumber(),
                        r.getChildPartNumber(),
                        r.getAction(),
                        "FAILED",
                        "Parent and Child Part cannot be same"));

                row++;
                continue;
            }

            if (!(r.getAction().equalsIgnoreCase("CREATE")
                    || r.getAction().equalsIgnoreCase("UPDATE")
                    || r.getAction().equalsIgnoreCase("DELETE"))) {

                results.add(new BOMProcessingResult(
                        row,
                        r.getParentPartNumber(),
                        r.getChildPartNumber(),
                        r.getAction(),
                        "FAILED",
                        "Invalid Action"));

                row++;
                continue;
            }

            if (r.getAction().equalsIgnoreCase("CREATE")) {

                links.add(new PartUsageLink(
                        r.getParentPartNumber(),
                        r.getChildPartNumber(),
                        r.getQuantity(),
                        r.getUnit(),
                        r.getLineNumber(),
                        r.getFindNumber(),
                        r.getReferenceDesignator()));

                results.add(new BOMProcessingResult(
                        row,
                        r.getParentPartNumber(),
                        r.getChildPartNumber(),
                        "CREATE",
                        "SUCCESS",
                        "BOM Link Created Successfully"));

            }

            else if (r.getAction().equalsIgnoreCase("UPDATE")) {

                results.add(new BOMProcessingResult(
                        row,
                        r.getParentPartNumber(),
                        r.getChildPartNumber(),
                        "UPDATE",
                        "SUCCESS",
                        "BOM Updated Successfully"));

            }

            else {

                results.add(new BOMProcessingResult(
                        row,
                        r.getParentPartNumber(),
                        r.getChildPartNumber(),
                        "DELETE",
                        "SUCCESS",
                        "BOM Deleted Successfully"));

            }

            row++;

        }

        return results;

    }

}