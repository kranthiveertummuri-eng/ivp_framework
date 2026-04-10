package utility.translations;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import utils.UiStringUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import static utility.translations.FieldsExcelUtil.CBD_PATH;

public class PicklistExcelUtil {


    private static final boolean SKIP_REF_FIELDS = true;
    private static final String PICKLIST_VALUE_SHEET_NAME = "Picklist Value";
    private static final int PICKLIST_COLUMN_NUMBER_IN_PICKLIST_VALUE_SHEET = 2;
    private static final int CODE_COLUMN_NUMBER_IN_PICKLIST_VALUE_SHEET = 3;
    private static final int VALUE_KEY_COLUMN_NUMBER_IN_PICKLIST_VALUE_SHEET = 4;
    private static final int VALUE_EN_COLUMN_NUMBER_IN_PICKLIST_VALUE_SHEET = 5;
    private static final int VALUE_JA_COLUMN_NUMBER_IN_PICKLIST_VALUE_SHEET = 6;
    private static final int DISPLAY_COLUMN_NUMBER_IN_PICKLIST_VALUE_SHEET = 9;
    private static final int VALUESET_COLUMN_NUMBER_IN_PICKLIST_VALUE_SHEET = 11;

    private static final String PICKLIST_SHEET_NAME = "Picklist";
    private static final int CODE_COLUMN_NUMBER_IN_PICKLIST_SHEET = 2;
    private static final int CONFIGURABILITY_COLUMN_NUMBER_IN_PICKLIST_SHEET = 5;

    private static final String CHANGE_HISTORY_SHEET_NAME = "Change History";
    private static final int DATE_COLUMN_NUMBER_IN_CHANGE_HISTORY_SHEET = 1;
    private static final int VERSION_COLUMN_NUMBER_IN_CHANGE_HISTORY_SHEET = 5;
    private static final int VERSION_ROW_NUMBER_IN_CHANGE_HISTORY_SHEET = 1;


    private static Map<String, String> getPicklistNameAndConfigurability(Workbook workbook) {

        Sheet fieldSheet = workbook.getSheetAt(workbook.getSheetIndex(PICKLIST_SHEET_NAME));
        Map<String, String> picklistNameAndConfigurability = new HashMap<>();

        for (Row row : fieldSheet) {
            if (row.getRowNum() < 2) {
                continue;
            }
            String picklistName = row.getCell(CODE_COLUMN_NUMBER_IN_PICKLIST_SHEET).getStringCellValue();
            String logicalAttribute = String.valueOf(Math.round(row.getCell(CONFIGURABILITY_COLUMN_NUMBER_IN_PICKLIST_SHEET).getNumericCellValue()));

            picklistNameAndConfigurability.put(picklistName, logicalAttribute);
        }
        return picklistNameAndConfigurability;
    }

    public static void main(String[] args) {
        FileInputStream file;
        Workbook workbook;
        try {
            file = new FileInputStream(CBD_PATH);
            workbook = new XSSFWorkbook(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
//        Map<String, String> picklistNameAndConfigurability = getPicklistNameAndConfigurability(workbook);
//        Map<String, FieldPicklistTranslationDto> picklistTranslationDtoFromCBD = getPicklistTranslationDtoFromCBD(workbook);

        String cbdVersion = getCbdVersion(workbook);
        System.out.println();
    }

    public static String getCbdVersion(Workbook workbook) {
        Sheet sheet = workbook.getSheetAt(workbook.getSheetIndex(CHANGE_HISTORY_SHEET_NAME));
        DataFormatter formatter = new DataFormatter();

        return formatter.formatCellValue(sheet.getRow(VERSION_ROW_NUMBER_IN_CHANGE_HISTORY_SHEET).getCell(VERSION_COLUMN_NUMBER_IN_CHANGE_HISTORY_SHEET))
                + "_" + formatter.formatCellValue(sheet.getRow(VERSION_ROW_NUMBER_IN_CHANGE_HISTORY_SHEET).getCell(DATE_COLUMN_NUMBER_IN_CHANGE_HISTORY_SHEET));
    }

    public static Map<String, FieldPicklistTranslationDto> getPicklistTranslationDtoFromCBD(Workbook workbook) {
        DataFormatter formatter = new DataFormatter();
        Sheet sheet = workbook.getSheetAt(workbook.getSheetIndex(PICKLIST_VALUE_SHEET_NAME));
        Map<String, FieldPicklistTranslationDto> fieldTranslationDtoMap = new TreeMap<>();
        for (Row row : sheet) {
            if (row.getRowNum() < 2) {
                continue;
            }
            // Skip display=0 picklist items
            if (formatter.formatCellValue(row.getCell(DISPLAY_COLUMN_NUMBER_IN_PICKLIST_VALUE_SHEET)).equals("0")) {
                continue;
            }

            String valueSet = "NA";
            try {
                valueSet = UiStringUtils.removeSobjectPrefix(row.getCell(VALUESET_COLUMN_NUMBER_IN_PICKLIST_VALUE_SHEET).getStringCellValue());
            } catch (IllegalStateException ignored) {
            }
            String code = row.getCell(CODE_COLUMN_NUMBER_IN_PICKLIST_VALUE_SHEET).getStringCellValue();
            String picklist = row.getCell(PICKLIST_COLUMN_NUMBER_IN_PICKLIST_VALUE_SHEET).getStringCellValue();
            // Skip reference fields
            if (SKIP_REF_FIELDS && (UiStringUtils.startsWithRef(code) || UiStringUtils.startsWithRef(valueSet))) {
                continue;
            }

            String valueKey = "[ERROR: Not able to read value_key]";
            try {
                valueKey = row.getCell(VALUE_KEY_COLUMN_NUMBER_IN_PICKLIST_VALUE_SHEET).getStringCellValue();
            } catch (IllegalStateException ignored) {
                try {
                    valueKey = String.valueOf(Math.round(row.getCell(VALUE_KEY_COLUMN_NUMBER_IN_PICKLIST_VALUE_SHEET).getNumericCellValue()));
                } catch (IllegalStateException ignored2) {
                    throw new RuntimeException("Error reading value_key from row " + row.getRowNum());
                }
            }

            FieldPicklistTranslationDto fieldTranslationDto = FieldPicklistTranslationDto.builder()
                    .uniqueId(code)
                    .salesforceFullName(valueSet + "." + valueKey)
                    .sectionOrConfigurability(getPicklistNameAndConfigurability(workbook).get(picklist))
                    .labelEn(formatter.formatCellValue(row.getCell(VALUE_EN_COLUMN_NUMBER_IN_PICKLIST_VALUE_SHEET)))
                    .labelJa(formatter.formatCellValue(row.getCell(VALUE_JA_COLUMN_NUMBER_IN_PICKLIST_VALUE_SHEET)))
                    .build();

            fieldTranslationDtoMap.put(code, fieldTranslationDto);
        }
        return fieldTranslationDtoMap;
    }
}
