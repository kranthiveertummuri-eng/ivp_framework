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
import java.util.*;

public class VerifyPicklistValuesJa extends NoLoginWebTest {
    public static final List<String> PICKLISTS_TO_SKIP = List.of("TASK_STATUS", "TASK_TYPE", "TASK_PRIORITY", "TIMEZONE", "LOCALE", "VAL_RULE_TYPE", "LOGIN_TYPE");

    @TmsLinks({@TmsLink("ELEM-180297")})
    @Description("V9 | Verify Picklist JP translations on UI as per CBD file")
    @Test(groups = {"ELEM-180297"})
    public void verifyPicklistJapaneseTranslations() {
        FileInputStream file;
        Workbook workbook;
        try {
            file = new FileInputStream(FieldsExcelUtil.CBD_PATH);
            workbook = new XSSFWorkbook(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        final String cbdVersion = PicklistExcelUtil.getCbdVersion(workbook);

        Map<String, FieldPicklistTranslationDto> picklistTranslationDtoFromCBD = PicklistExcelUtil.getPicklistTranslationDtoFromCBD(workbook);
        Map<String, FieldPicklistTranslationDto> picklistFieldTranslationDtoFromCsv = PicklistCsvReadUtilField.getFieldCodelistsTranslationDtoFromCsv();
        Map<String, FieldPicklistTranslationDto> picklistGlobalTranslationDtoFromCsv = PicklistCsvReadUtilGlobal.getGlobalCodelistsTranslationDtoFromCsv();

        List<List<String>> translationAbsentInCsv = new ArrayList<>();
        List<List<String>> translationNotFoundInCsv = new ArrayList<>();
        List<List<String>> comparisonFailed = new ArrayList<>();
        List<List<String>> comparisonPassed = new ArrayList<>();

        int totalCounter = 0;
        int passedCounter = 0;
        int failedCounter = 0;
        int translationNotFoundCounter = 0;
        int translationAbsentCounter = 0;
        for (String code : picklistTranslationDtoFromCBD.keySet()) {
            totalCounter++;
            String salesforceFullName = picklistTranslationDtoFromCBD.get(code).getSalesforceFullName();
            if (Objects.isNull(picklistGlobalTranslationDtoFromCsv.get(code)) && Objects.isNull(picklistFieldTranslationDtoFromCsv.get(salesforceFullName))) {
                // Skip blacklisted picklists
                if (PICKLISTS_TO_SKIP.stream().anyMatch(x -> code.toLowerCase().contains(x.toLowerCase() + "."))) {
                    totalCounter--;
                    continue;
                }
                // Skip picklists with configurability=2
                if (picklistTranslationDtoFromCBD.get(code).getSectionOrConfigurability().equals("2")) {
                    totalCounter--;
                    continue;
                }
                // Skip picklists with NA Salesforce full name
                if (picklistTranslationDtoFromCBD.get(code).getSalesforceFullName().toLowerCase().startsWith("n/a")
                        || picklistTranslationDtoFromCBD.get(code).getSalesforceFullName().toLowerCase().startsWith("na")) {
                    totalCounter--;
                    continue;
                }
                translationAbsentCounter++;
                translationAbsentInCsv.add(List.of(
                        code,
                        salesforceFullName,
                        picklistTranslationDtoFromCBD.get(code).getLabelJa(),
                        "[ Translation Record Absent ]",
                        "Fail"
                ));
                // Translation is a Global Picklist
            } else if (Objects.nonNull(picklistGlobalTranslationDtoFromCsv.get(code))) {
                if (picklistTranslationDtoFromCBD.get(code).getLabelJa().equals(picklistGlobalTranslationDtoFromCsv.get(code).getLabelJa())) {
                    passedCounter++;
                    comparisonPassed.add(List.of(
                            code,
                            salesforceFullName,
                            picklistTranslationDtoFromCBD.get(code).getLabelJa(),
                            picklistGlobalTranslationDtoFromCsv.get(code).getLabelJa(),
                            "Pass"
                    ));
                } else if (picklistGlobalTranslationDtoFromCsv.get(code).getLabelJa().equals("<!-- Translation not found -->")) {
                    translationNotFoundCounter++;
                    translationNotFoundInCsv.add(List.of(
                            code,
                            salesforceFullName,
                            picklistTranslationDtoFromCBD.get(code).getLabelJa(),
                            picklistGlobalTranslationDtoFromCsv.get(code).getLabelJa(),
                            "Fail"
                    ));
                } else {
                    failedCounter++;
                    comparisonFailed.add(List.of(
                            code,
                            salesforceFullName,
                            picklistTranslationDtoFromCBD.get(code).getLabelJa(),
                            picklistGlobalTranslationDtoFromCsv.get(code).getLabelJa(),
                            "Fail"
                    ));
                }
                // Translation is a Field Picklist
            } else if (Objects.nonNull(picklistFieldTranslationDtoFromCsv.get(salesforceFullName))) {
                if (picklistTranslationDtoFromCBD.get(code).getLabelJa().equals(picklistFieldTranslationDtoFromCsv.get(salesforceFullName).getLabelJa())) {
                    passedCounter++;
                    comparisonPassed.add(List.of(
                            code,
                            salesforceFullName,
                            picklistTranslationDtoFromCBD.get(code).getLabelJa(),
                            picklistFieldTranslationDtoFromCsv.get(salesforceFullName).getLabelJa(),
                            "Pass"
                    ));
                } else if (picklistFieldTranslationDtoFromCsv.get(salesforceFullName).getLabelJa().equals("<!-- Translation not found -->")) {
                    translationNotFoundCounter++;
                    translationNotFoundInCsv.add(List.of(
                            code,
                            salesforceFullName,
                            picklistTranslationDtoFromCBD.get(code).getLabelJa(),
                            picklistFieldTranslationDtoFromCsv.get(salesforceFullName).getLabelJa(),
                            "Fail"
                    ));
                } else {
                    failedCounter++;
                    comparisonFailed.add(List.of(
                            code,
                            salesforceFullName,
                            picklistTranslationDtoFromCBD.get(code).getLabelJa(),
                            picklistFieldTranslationDtoFromCsv.get(salesforceFullName).getLabelJa(),
                            "Fail"
                    ));
                }
            } else {
                throw new IllegalStateException("If get to this point, then something went wrong");
            }
        }

        List<List<String>> allData = new ArrayList<>();
        allData.addAll(comparisonPassed);
        allData.addAll(comparisonFailed);
        allData.addAll(translationNotFoundInCsv);
        allData.addAll(translationAbsentInCsv);

        String[][] array = new String[allData.size()][];
        String[] blankArray = new String[0];
        for (
                int i = 0; i < allData.size(); i++) {
            array[i] = allData.get(i).toArray(blankArray);
        }

        // Write results to CSV
        String headersString = "Picklist Item Code,Salesforce Valueset + Value Key,LabelJa From CBD,LabelJa From Salesforce Repository,Result";
        CsvWriteUtil.writeToCsv(headersString.split(","), allData, SystemProperties.TESTS_ARTIFACTS_FOLDER_PATH + "picklists_values_ja_comparison__CBD_" + cbdVersion + ".csv");

        // Write results to Extent Report
        DataInsert_ExtentReport.dataInsertion("All Picklists Statistics. CBD: " + cbdVersion,
                "<p><b>Total translated picklist items in CBD:</b> " + totalCounter
                        + "<p><b>Translation matches:</b> " + passedCounter
                        + "<p><b>Translation does not match:</b> " + failedCounter
                        + "<p><b>Items with empty translation:</b> " + translationNotFoundCounter
                        + "<p><b>Items with absent record translation:</b> " + translationAbsentCounter
        );

        String report = new CustomTableExtentReport().getMarkup(array, headersString);
        DataInsert_ExtentReport.dataInsertion("All Picklists Details", report);

        Assert.assertEquals(passedCounter, totalCounter, "All translations should match");
    }

}
