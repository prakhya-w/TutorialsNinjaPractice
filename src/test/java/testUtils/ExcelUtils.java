package testUtils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelUtils {
    public FileInputStream fileinput;
    public FileOutputStream fileoutput;
    public XSSFWorkbook workbook;
    public XSSFSheet sheet;
    public XSSFRow row;
    public XSSFCell cell;
    String path;
    int rowCount;
    int colCount;

    public ExcelUtils(String path){
        this.path = path;
    }

    public void baseMethod(String path, String sheetName) throws IOException {
        fileinput = new FileInputStream(path);
        workbook = new XSSFWorkbook(fileinput);
        sheet = workbook.getSheet(sheetName);
    }

    public String getCellData(String path, String sheetName, int rowNum, int colNum) throws IOException {
        baseMethod(path, sheetName);
        row = sheet.getRow(rowNum);
        cell = row.getCell(colNum);

        DataFormatter df = new DataFormatter();
        String data = df.formatCellValue(cell);
        return data;
    }

    public int getRowCount(String path, String sheetName) throws IOException {
        baseMethod(path, sheetName);
        rowCount = sheet.getLastRowNum();
        return rowCount;
    }

    public int getColCount(String path, String sheetName) throws IOException {
        baseMethod(path, sheetName);
        colCount = sheet.getRow(0).getLastCellNum();
        return colCount;
    }

    public void writingToExcel(String path, String sheetName, int rowNum, int colNum, String data) throws IOException {
        baseMethod(path, sheetName);
        row = sheet.getRow(rowNum);
        cell = row.getCell(colNum);
        cell.setCellValue(data);
        fileoutput = new FileOutputStream(path);
        workbook.write(fileoutput);
        fileoutput.close();
        workbook.close();
    }


}
