package utils;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {
    public static String currDirectory = System.getProperty("user.dir");
    public String getExcelValuesByColumnAndAlias(String sheetName,String alias,String colName){
        String cellValue = null;
        try {
            String filePath = currDirectory + "\\src\\test\\data\\testData.xlsx";
            FileInputStream fis = new FileInputStream(filePath);
            Workbook wb = new XSSFWorkbook(fis);
            Sheet sheet = wb.getSheet(sheetName);
            Row headers = sheet.getRow(0);
            int rows = sheet.getPhysicalNumberOfRows();
            int cols = headers.getPhysicalNumberOfCells();

            for (int i = 1; i < rows; i++) {
                Row row = sheet.getRow(i);
                String aliasName = row.getCell(0).getStringCellValue();
                if (aliasName.equals(alias)) {
                    for (int j = 0; j < cols; j++) {
                        String headerValue = sheet.getRow(0).getCell(j).getStringCellValue();
                        if (headerValue.equals(colName)) {
                            cellValue = sheet.getRow(i).getCell(j).getStringCellValue();
                        }
                    }
                }

            }


        }catch(FileNotFoundException e){
            System.out.println("file is not found");
        }catch(IOException e){
            System.out.println("IO Exception occured");
        }

        return cellValue;
    }
}
