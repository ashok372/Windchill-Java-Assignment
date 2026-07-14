package question25;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelImporter {

    public List<BOMImportRow> importExcel(String fileName) {

        List<BOMImportRow> rows = new ArrayList<>();

        try {

            FileInputStream fis = new FileInputStream(fileName);

            Workbook workbook = new XSSFWorkbook(fis);

            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                BOMImportRow bom = new BOMImportRow();

                bom.setLevel((int) row.getCell(0).getNumericCellValue());
                bom.setParentPartNumber(row.getCell(1).getStringCellValue());
                bom.setParentPartName(row.getCell(2).getStringCellValue());
                bom.setChildPartNumber(row.getCell(3).getStringCellValue());
                bom.setChildPartName(row.getCell(4).getStringCellValue());
                bom.setChildRevision(row.getCell(5).getStringCellValue());
                bom.setChildLifecycleState(row.getCell(6).getStringCellValue());
                bom.setQuantity((int) row.getCell(7).getNumericCellValue());
                bom.setUnit(row.getCell(8).getStringCellValue());
                bom.setLineNumber((int) row.getCell(9).getNumericCellValue());
                bom.setFindNumber(row.getCell(10).getStringCellValue());
                bom.setReferenceDesignator(row.getCell(11).getStringCellValue());
                bom.setAction(row.getCell(12).getStringCellValue());

                rows.add(bom);

            }

            workbook.close();
            fis.close();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return rows;

    }

}