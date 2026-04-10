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

public class VerifyFieldsLabelsEn extends NoLoginWebTest {


    @TmsLinks({@TmsLink("ELEM-xxx")})
    @Description("Verify Field English Labels")
    @Test(groups = {"xxx"})
    public void verifyFieldEnglishLabels() {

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
            String fieldLabelEnFromCBD = fieldsTranslationDtoFromCBD.get(fieldFullNameFromCBD).getLabelEn();

            totalCounter++;

            String translationFromCSV = Objects.nonNull(fieldsTranslationDtoFromCsv.get(fieldFullNameFromCBD)) ? fieldsTranslationDtoFromCsv.get(fieldFullNameFromCBD).getLabelEn() : "Full field name not found in CSV file";

            if (translationFromCSV.equals("Full field name not found in CSV file")) {
                // Skip blacklisted picklists
                if (VerifyFieldsLabelsJa.FIELDS_TO_SKIP.stream().anyMatch(x -> fieldFullNameFromCBD.toLowerCase().contains(x.toLowerCase()))) {
                    totalCounter--;
                    continue;
                }
                fieldNotFoundInCsv.add(List.of(fieldLogicalAttributeFromCBD, fieldFullNameFromCBD, fieldSectionFromCBD, fieldLabelEnFromCBD, translationFromCSV, "Fail"));
                recordAbsentInCsvCounter++;
            } else if (translationFromCSV.equals("<!-- Translation not found -->") || translationFromCSV.isEmpty()) {
                translationNotFoundInCsv.add(List.of(fieldLogicalAttributeFromCBD, fieldFullNameFromCBD, fieldSectionFromCBD, fieldLabelEnFromCBD, translationFromCSV, "Fail"));
                translationEmptyInCsvCounter++;
            } else if (fieldsTranslationDtoFromCBD.get(fieldFullNameFromCBD).getLabelEn().equals(translationFromCSV)) {
                comparisonPassed.add(List.of(fieldLogicalAttributeFromCBD, fieldFullNameFromCBD, fieldSectionFromCBD, fieldLabelEnFromCBD, translationFromCSV, "Pass"));
                passCounter++;
            } else {
                comparisonFailed.add(List.of(fieldLogicalAttributeFromCBD, fieldFullNameFromCBD, fieldSectionFromCBD, fieldLabelEnFromCBD, translationFromCSV, "Fail"));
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
        String headersString = "Field Logical Attribute,Field Full Name,Section,LabelEn From CBD,LabelEn From Salesforce Repository,Result";
        CsvWriteUtil.writeToCsv(headersString.split(","), allData, SystemProperties.TESTS_ARTIFACTS_FOLDER_PATH + "fields_en_comparison__CBD_" + cbdVersion + ".csv");

        // Write results to Extent Report
        DataInsert_ExtentReport.dataInsertion("All Fields Statistics. CBD: " + cbdVersion,
                "<p><b>Total fields in CBD:</b> " + totalCounter
                        + "<p><b>LabelEn matches:</b> " + passCounter
                        + "<p><b>LabelEn does not match:</b> " + failCounter
                        + "<p><b>Fields with empty LabelEn:</b> " + translationEmptyInCsvCounter
                        + "<p><b>Fields with absent record:</b> " + recordAbsentInCsvCounter
        );

        String report = new CustomTableExtentReport().getMarkup(array, headersString);
        DataInsert_ExtentReport.dataInsertion("All Fields Details", report);

        Assert.assertEquals(passCounter, totalCounter, "All translations should match");

    }


}

