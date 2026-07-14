package question25;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.util.List;

public class ExcelExporter {

    public void exportResults(List<BOMProcessingResult> results,
                              String fileName) {

        try {

            XSSFWorkbook workbook = new XSSFWorkbook();

            XSSFSheet sheet = workbook.createSheet("Processing Result");

            Row header = sheet.createRow(0);

            header.createCell(0).setCellValue("Row");
            header.createCell(1).setCellValue("Parent");
            header.createCell(2).setCellValue("Child");
            header.createCell(3).setCellValue("Action");
            header.createCell(4).setCellValue("Status");
            header.createCell(5).setCellValue("Message");

            int rowNum = 1;

            for (BOMProcessingResult r : results) {

                Row row = sheet.createRow(rowNum++);

                row.createCell(0).setCellValue(r.getRowNumber());
                row.createCell(1).setCellValue(r.getParentPartNumber());
                row.createCell(2).setCellValue(r.getChildPartNumber());
                row.createCell(3).setCellValue(r.getAction());
                row.createCell(4).setCellValue(r.getStatus());
                row.createCell(5).setCellValue(r.getMessage());

            }

            FileOutputStream out = new FileOutputStream(fileName);

            workbook.write(out);

            out.close();

            workbook.close();

            System.out.println("Processing Report Exported Successfully.");

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }

}