package question24;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.util.List;

public class ExcelExporter {

    public static void exportToExcel(List<PartUsageLink> bomList) {

        try {

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("BOM Report");

            // Header Row
            Row header = sheet.createRow(0);

            header.createCell(0).setCellValue("Level");
            header.createCell(1).setCellValue("Parent Part Number");
            header.createCell(2).setCellValue("Parent Part Name");
            header.createCell(3).setCellValue("Child Part Number");
            header.createCell(4).setCellValue("Child Part Name");
            header.createCell(5).setCellValue("Child Revision");
            header.createCell(6).setCellValue("Child Lifecycle State");
            header.createCell(7).setCellValue("Quantity");
            header.createCell(8).setCellValue("Unit");
            header.createCell(9).setCellValue("Line Number");
            header.createCell(10).setCellValue("Find Number");
            header.createCell(11).setCellValue("Reference Designator");

            int rowNumber = 1;

            for (PartUsageLink link : bomList) {

                Row row = sheet.createRow(rowNumber++);

                row.createCell(0).setCellValue(1);
                row.createCell(1).setCellValue(link.getParentPart().getPartNumber());
                row.createCell(2).setCellValue(link.getParentPart().getPartName());
                row.createCell(3).setCellValue(link.getChildPart().getPartNumber());
                row.createCell(4).setCellValue(link.getChildPart().getPartName());
                row.createCell(5).setCellValue(link.getChildPart().getRevision());
                row.createCell(6).setCellValue(link.getChildPart().getLifecycleState());
                row.createCell(7).setCellValue(link.getQuantity());
                row.createCell(8).setCellValue(link.getUnitOfMeasure());
                row.createCell(9).setCellValue(link.getLineNumber());
                row.createCell(10).setCellValue(link.getFindNumber());
                row.createCell(11).setCellValue(link.getReferenceDesignator());

            }

            FileOutputStream output =
                    new FileOutputStream("BOM_Report.xlsx");

            workbook.write(output);

            output.close();

            workbook.close();

            System.out.println("Excel Report Exported Successfully.");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}