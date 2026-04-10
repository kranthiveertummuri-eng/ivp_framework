package utility.translations;

import data.SystemProperties;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.Assert;
import org.testng.annotations.Test;
import reporting.CustomOperations.CustomTableExtentReport;
import reporting.CustomOperations.DataInsert_ExtentReport;
import web.salesforce.NoLoginWebTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class VerifyFieldsLabelsJa extends NoLoginWebTest {

    public static final List<String> FIELDS_TO_SKIP = List.of("CreatedDate", "Name", "CreatedById", "OwnerId", "LastModifiedDate");

    @TmsLinks({@TmsLink("ELEM-180309")})
    @Description("V9 | Verify UI Fields Translations as per CBD file")
    @Test(groups = {"ELEM-180309"})
    public void verifyFieldJapaneseTranslation() {

        FileInputStream file;
        Workbook workbook;
        try {
            file = new FileInputStream(FieldsExcelUtil.CBD_PATH);
            workbook = new XSSFWorkbook(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        final String cbdVersion = PicklistExcelUtil.getCbdVersion(workbook);

        Map<String, FieldPicklistTranslationDto> fieldsTranslationDtoFromCBD = FieldsExcelUtil.getFieldsTranslationDtoFromCBD(workbook);
        Map<String, FieldPicklistTranslationDto> fieldsTranslationDtoFromCsv = FieldsCsvReadUtil.getFieldsTranslationDtoFromCsv();

        List<List<String>> translationNotFoundInCsv = new ArrayList<>();
        List<List<String>> fieldNotFoundInCsv = new ArrayList<>();
        List<List<String>> comparisonFailed = new ArrayList<>();
        List<List<String>> comparisonPassed = new ArrayList<>();

        int totalCounter = 0;
        int translationEmptyInCsvCounter = 0;
        int recordAbsentInCsvCounter = 0;
        int passCounter = 0;
        int failCounter = 0;

        for (String fieldFullNameFromCBD : fieldsTranslationDtoFromCBD.keySet()) {
            String fieldLogicalAttributeFromCBD = fieldsTranslationDtoFromCBD.get(fieldFullNameFromCBD).getUniqueId();
            String fieldSectionFromCBD = fieldsTranslationDtoFromCBD.get(fieldFullNameFromCBD).getSectionOrConfigurability();
            String fieldLabelJaFromCBD = fieldsTranslationDtoFromCBD.get(fieldFullNameFromCBD).getLabelJa();

            totalCounter++;

            String translationFromCSV = Objects.nonNull(fieldsTranslationDtoFromCsv.get(fieldFullNameFromCBD)) ? fieldsTranslationDtoFromCsv.get(fieldFullNameFromCBD).getLabelJa() : "Full field name not found in CSV file";

            if (translationFromCSV.equals("Full field name not found in CSV file")) {
                // Skip blacklisted fields
                if (FIELDS_TO_SKIP.stream().anyMatch(x -> fieldFullNameFromCBD.toLowerCase().contains(x.toLowerCase()))) {
                    totalCounter--;
                    continue;
                }
                fieldNotFoundInCsv.add(List.of(fieldLogicalAttributeFromCBD, fieldFullNameFromCBD, fieldSectionFromCBD, fieldLabelJaFromCBD, translationFromCSV, "Fail"));
                recordAbsentInCsvCounter++;
            } else if (translationFromCSV.equals("<!-- Translation not found -->") || translationFromCSV.isEmpty()) {
                translationNotFoundInCsv.add(List.of(fieldLogicalAttributeFromCBD, fieldFullNameFromCBD, fieldSectionFromCBD, fieldLabelJaFromCBD, translationFromCSV, "Fail"));
                translationEmptyInCsvCounter++;
            } else if (fieldsTranslationDtoFromCBD.get(fieldFullNameFromCBD).getLabelJa().equals(translationFromCSV)) {
                comparisonPassed.add(List.of(fieldLogicalAttributeFromCBD, fieldFullNameFromCBD, fieldSectionFromCBD, fieldLabelJaFromCBD, translationFromCSV, "Pass"));
                passCounter++;
            } else {
                comparisonFailed.add(List.of(fieldLogicalAttributeFromCBD, fieldFullNameFromCBD, fieldSectionFromCBD, fieldLabelJaFromCBD, translationFromCSV, "Fail"));
                failCounter++;
            }
        }

        List<List<String>> allData = new ArrayList<>();
        allData.addAll(comparisonPassed);
        allData.addAll(comparisonFailed);
        allData.addAll(translationNotFoundInCsv);
        allData.addAll(fieldNotFoundInCsv);

        String[][] array = new String[allData.size()][];
        String[] blankArray = new String[0];
        for (int i = 0; i < allData.size(); i++) {
            array[i] = allData.get(i).toArray(blankArray);
        }

        // Write results to CSV
        String headersString = "Field Logical Attribute,Field Full Name,Section,LabelJa From CBD,LabelJa From Salesforce Repository,Result";
        CsvWriteUtil.writeToCsv(headersString.split(","), allData, SystemProperties.TESTS_ARTIFACTS_FOLDER_PATH + "fields_ja_comparison__CBD_" + cbdVersion + ".csv");

        // Write results to Extent Report
        DataInsert_ExtentReport.dataInsertion("All Fields Statistics. CBD: " + cbdVersion,
                "<p><b>Total translated fields in CBD:</b> " + totalCounter
                        + "<p><b>Translation matches:</b> " + passCounter
                        + "<p><b>Translation does not match:</b> " + failCounter
                        + "<p><b>Fields with empty translation:</b> " + translationEmptyInCsvCounter
                        + "<p><b>Fields with absent record translation:</b> " + recordAbsentInCsvCounter
        );

        String report = new CustomTableExtentReport().getMarkup(array, headersString);
        DataInsert_ExtentReport.dataInsertion("All Fields Details", report);

        Assert.assertEquals(passCounter, totalCounter, "All translations should match");

    }

}

