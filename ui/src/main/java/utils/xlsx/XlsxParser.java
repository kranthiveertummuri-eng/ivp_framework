package utils.xlsx;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.apache.poi.ss.usermodel.CellType.BOOLEAN;
import static org.apache.poi.ss.usermodel.CellType.NUMERIC;

public class XlsxParser {

    public Map<String, String> getFilters(File file) {
        Workbook workbook = null;
        Map<String, String> filters = new HashMap<>();
        try {
            FileInputStream inputStream = new FileInputStream(file);
            workbook = new XSSFWorkbook(inputStream);
            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {
                Cell cell1 = row.getCell(0);
                Cell cell2 = row.getCell(1);
                if ((row.getRowNum() > 4 && row.getRowNum() < 41) && !cell1.getStringCellValue().isEmpty()) {
                    filters.put(cell1.getStringCellValue(), cell2.getStringCellValue());
                }
            }
            workbook.close();
            inputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return filters;
    }

    public Integer getCountOfRecords(File file, Integer sheetNum) {
        Workbook workbook = null;
        try {
            FileInputStream inputStream = new FileInputStream(file);
            workbook = new XSSFWorkbook(inputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return workbook.getSheetAt(sheetNum).getLastRowNum();
    }

    public List<String> getColumnValues(File file, Integer sheetNum, String columnName) {
        Workbook workbook = null;
        List<String> values = new ArrayList<>();
        try {
            FileInputStream inputStream = new FileInputStream(file);
            workbook = new XSSFWorkbook(inputStream);
            Sheet sheet = workbook.getSheetAt(sheetNum);
            Integer columnNumber = getColumnIndex(columnName, sheet);

            for (Row r : sheet) {
                Cell c = r.getCell(columnNumber);
                if (c != null && r.getRowNum() != 0) {
                    if(c.getCellType().equals(NUMERIC)) {
                        values.add(Double.toString(c.getNumericCellValue()).replaceAll("\\.0", ""));
                    } else if (c.getCellType().equals(BOOLEAN)){
                        String bool = Boolean.toString(c.getBooleanCellValue());
                        values.add(Character.toUpperCase(bool.charAt(0)) + bool.substring(1));
                    } else {
                        values.add(c.getStringCellValue());
                    }
                }
            }
            workbook.close();
            inputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return values;
    }

    public List<String> getColumnHeaders(File file, Integer sheetNum) {
        Workbook workbook = null;
        List<String> values = new ArrayList<>();
        try {
            FileInputStream inputStream = new FileInputStream(file);
            workbook = new XSSFWorkbook(inputStream);
            Sheet sheet = workbook.getSheetAt(sheetNum);

            values = getTableHeaders(sheet);

            workbook.close();
            inputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return values;
    }

    private List<String> getTableHeaders(Sheet sheet) {
        List<String> columns = new ArrayList<>();
        for (Row row : sheet) {
            if (row.getRowNum() == 0) {
                for (Cell cell : row) {
                    columns.add(cell.getStringCellValue());
                }
            } else {
                break;
            }
        }
        return columns;
    }

    private Integer getColumnIndex(String column, Sheet sheet) {
        return getTableHeaders(sheet).indexOf(column);
    }
}
