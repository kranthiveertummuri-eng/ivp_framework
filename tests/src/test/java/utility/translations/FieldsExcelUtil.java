package utility.translations;

import data.SystemProperties;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import utils.UiStringUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class FieldsExcelUtil {

    private static final boolean SKIP_REF_FIELDS = true;
    private static final List<String> SHEET_TYPE_IN_UISHEET_BLACKLIST = List.of("ADMIN");
    private static final List<String> SHEET_IN_UISHEET_BLACKLIST = List.of("Config", "Worklist", "Widget");
    private static final List<String> SECTIONS_IN_UISHEET_BLACKLIST = List.of("Config", "Worklist", "Widget");
    private static final List<String> FIELD_FULL_NAME_IN_UISHEET_BLACKLIST = List.of("_zh_");

    private static final String FIELD_SHEET_NAME = "Field";
    private static final int SALESFORCE_FULL_NAME_COLUMN_NUMBER_IN_FIELDS_SHEET = 56;
    private static final int LOGICAL_ATTRIBUTE_COLUMN_NUMBER_IN_FIELDS_SHEET = 29;

    private static final String UI_SHEET_SHEET_NAME = "UI Sheet";
    private static final int SHEET_TYPE_COLUMN_NUMBER_IN_UISHEET_SHEET = 4;
    private static final int SHEET_COLUMN_NUMBER_IN_UISHEET_SHEET = 5;
    private static final int SECTION_COLUMN_NUMBER_IN_UISHEET_SHEET = 9;
    private static final int LABEL_EN_COLUMN_NUMBER_IN_UISHEET_SHEET = 15;
    private static final int LABEL_JA_COLUMN_NUMBER_IN_UISHEET_SHEET = 16;
    private static final int LOGICAL_ATTRIBUTE_COLUMN_NUMBER_IN_UISHEET_SHEET = 28;
    private static final int DISPLAY_COLUMN_NUMBER_IN_UISHEET_SHEET = 50;

    public static final String CBD_PATH = SystemProperties.TRANSLATIONS_FOLDER_PATH + "/CBD_IVP_DEV.xlsx";

    private static Map<String, List<String>> getFieldLogicalAttributeAndSalesforceFullNameFromFieldsSheet(Workbook workbook) {

        Sheet fieldSheet = workbook.getSheetAt(workbook.getSheetIndex(FIELD_SHEET_NAME));
        Map<String, List<String>> fieldLogicalAttributeAndSalesforceFullName = new HashMap<>();

        for (Row row : fieldSheet) {
            if (row.getRowNum() < 2) {
                continue;
            }
            String salesforceFullName = UiStringUtils.removeSobjectPrefix(row.getCell(SALESFORCE_FULL_NAME_COLUMN_NUMBER_IN_FIELDS_SHEET).getStringCellValue());
            String logicalAttribute = row.getCell(LOGICAL_ATTRIBUTE_COLUMN_NUMBER_IN_FIELDS_SHEET).getStringCellValue();

            if (UiStringUtils.hasSuffix(salesforceFullName, FIELD_FULL_NAME_IN_UISHEET_BLACKLIST)) {
                continue;
            }

            if (!fieldLogicalAttributeAndSalesforceFullName.containsKey(logicalAttribute)) {
                fieldLogicalAttributeAndSalesforceFullName.put(row.getCell(LOGICAL_ATTRIBUTE_COLUMN_NUMBER_IN_FIELDS_SHEET).getStringCellValue(), new ArrayList<>() {{
                    add(salesforceFullName);
                }});
            } else {
                fieldLogicalAttributeAndSalesforceFullName.get(logicalAttribute).add(salesforceFullName);
            }
        }
        return fieldLogicalAttributeAndSalesforceFullName;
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
        Map<String, FieldPicklistTranslationDto> fieldsTranslationDtoFromCBD = getFieldsTranslationDtoFromCBD(workbook);
        System.out.println();
    }

    public static Map<String, FieldPicklistTranslationDto> getFieldsTranslationDtoFromCBD(Workbook workbook) {

        Sheet uiSheetSheet = workbook.getSheetAt(workbook.getSheetIndex(UI_SHEET_SHEET_NAME));
        DataFormatter formatter = new DataFormatter();
        Map<String, FieldPicklistTranslationDto> fieldTranslationDtoMap = new TreeMap<>();

        Map<String, List<String>> fieldLogicalAttributeAndSalesforceFullNameFromFieldsSheet = getFieldLogicalAttributeAndSalesforceFullNameFromFieldsSheet(workbook);

        for (Row row : uiSheetSheet) {
            if (row.getRowNum() < 2) {
                continue;
            }
            // Skip display=0 fields
            if (formatter.formatCellValue(row.getCell(DISPLAY_COLUMN_NUMBER_IN_UISHEET_SHEET)).equals("0")) {
                continue;
            }
            // Skip sheet types
            String sheetType = formatter.formatCellValue(row.getCell(SHEET_TYPE_COLUMN_NUMBER_IN_UISHEET_SHEET));
            if (SHEET_TYPE_IN_UISHEET_BLACKLIST.stream().anyMatch(x -> sheetType.toLowerCase().contains(x.toLowerCase()))) {
                continue;
            }
            // Skip sheets
            String sheet = formatter.formatCellValue(row.getCell(SHEET_COLUMN_NUMBER_IN_UISHEET_SHEET));
            if (SHEET_IN_UISHEET_BLACKLIST.stream().anyMatch(x -> sheet.toLowerCase().contains(x.toLowerCase()))) {
                continue;
            }
            // Skip sections
            String section = formatter.formatCellValue(row.getCell(SECTION_COLUMN_NUMBER_IN_UISHEET_SHEET));
            if (SECTIONS_IN_UISHEET_BLACKLIST.stream().anyMatch(x -> section.toLowerCase().contains(x.toLowerCase()))) {
                continue;
            }
            String logicalAttribute = formatter.formatCellValue(row.getCell(LOGICAL_ATTRIBUTE_COLUMN_NUMBER_IN_UISHEET_SHEET));
            if (logicalAttribute.isEmpty() || logicalAttribute.equals("n/a")) {
                continue;
            }
            if (UiStringUtils.startsWithRef(logicalAttribute) && SKIP_REF_FIELDS) {
                continue;
            }
            List<String> salesforceFullNames = fieldLogicalAttributeAndSalesforceFullNameFromFieldsSheet.get(logicalAttribute);
            if (!Objects.nonNull(salesforceFullNames)) {
                continue;
            }

            for (String salesforceFullName : salesforceFullNames) {
                FieldPicklistTranslationDto fieldTranslationDto = FieldPicklistTranslationDto.builder()
                        .uniqueId(logicalAttribute)
                        .salesforceFullName(salesforceFullName)
                        .sectionOrConfigurability(section)
                        .labelEn(formatter.formatCellValue(row.getCell(LABEL_EN_COLUMN_NUMBER_IN_UISHEET_SHEET)))
                        .labelJa(formatter.formatCellValue(row.getCell(LABEL_JA_COLUMN_NUMBER_IN_UISHEET_SHEET)))
                        .build();

                fieldTranslationDtoMap.put(salesforceFullName, fieldTranslationDto);
            }
        }
        return fieldTranslationDtoMap;
    }
}
