package question25;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        ExcelImporter importer = new ExcelImporter();

        List<BOMImportRow> bomRows =
                importer.importExcel("BOM_Input.xlsx");

        BOMService service = new BOMService();

        List<BOMProcessingResult> results =
                service.process(bomRows);

        ExcelExporter exporter = new ExcelExporter();

        exporter.exportResults(
                results,
                "Processing_Result.xlsx");

        System.out.println("BOM Import Completed Successfully.");

    }

}