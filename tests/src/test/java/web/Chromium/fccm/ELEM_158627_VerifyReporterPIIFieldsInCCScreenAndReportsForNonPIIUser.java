package web.Chromium.fccm;

import data.dto.ReportFieldsDto;
import data.enums.AppUser;
import data.enums.caseintake.PathInJSON;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ReportersComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.constans.UIStrings.*;

public class ELEM_158627_VerifyReporterPIIFieldsInCCScreenAndReportsForNonPIIUser extends NoLoginWebTest {
    IntakeComponentModel intakeModel;
    CaseComponentModel caseModel;
    String reporterSubsectionName = REPORTER + " #1";
    String titleSalutationLabel;
    String firstNameLabel;
    String middleNameLabel;
    String lastNameLabel;
    String streetAddressLabel;
    String cityLabel;
    String stateProvinceLabel;
    String countyLabel;
    String postalCodeLabel;
    String phoneNumberLabel;
    String faxNumberLabel;
    String emailAddressLabel;
    String protectedValue = PROTECTED;
    int rowNumber = 1;
    String deltaJsonKey = PathInJSON.CSR_REPORTER.getPath();
    ReportFieldsDto titleSalutationReportDto;
    ReportFieldsDto firstNameReporterDto;
    ReportFieldsDto middleNameReporterDto;
    ReportFieldsDto lastNameReporterDto;
    ReportFieldsDto streetAddressReporterDto;
    ReportFieldsDto cityReporterDto;
    ReportFieldsDto stateProvinceDto;
    ReportFieldsDto countyDto;
    ReportFieldsDto postalCodeDto;
    ReportFieldsDto phoneNumberDto;
    ReportFieldsDto faxNumberDto;
    ReportFieldsDto emailAddressDto;
    ReportersComponentModel reporterComponentModel;
    List<String> sectionsToScroll;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158627() {

        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158627-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158627-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-158627-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-158627-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        titleSalutationLabel = UiSheetLabelsFromSnowflake_M_Z.TITLE_SALUTATION__REPORTER__NA.getLocalizedLabel();
        firstNameLabel = UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__REPORTER__NA.getLocalizedLabel();
        middleNameLabel = UiSheetLabelsFromSnowflake_M_Z.MIDDLE_NAME__REPORTER__NA.getLocalizedLabel();
        lastNameLabel = UiSheetLabelsFromSnowflake_D_L.LAST_NAME__REPORTER__NA.getLocalizedLabel();
        streetAddressLabel = UiSheetLabelsFromSnowflake_M_Z.STREET_ADDRESS__REPORTER__NA.getLocalizedLabel();
        cityLabel = UiSheetLabelsFromSnowflake_A_C.CITY__REPORTER__NA.getLocalizedLabel();
        stateProvinceLabel = UiSheetLabelsFromSnowflake_M_Z.STATE_OR_PROVINCE__REPORTER__NA.getLocalizedLabel();
        countyLabel = UiSheetLabelsFromSnowflake_A_C.COUNTY__REPORTER__NA.getLocalizedLabel();
        postalCodeLabel = UiSheetLabelsFromSnowflake_M_Z.POSTAL_CODE__REPORTER__NA.getLocalizedLabel();
        phoneNumberLabel = UiSheetLabelsFromSnowflake_M_Z.PHONE_NUMBER__REPORTER__NA.getLocalizedLabel();
        faxNumberLabel = UiSheetLabelsFromSnowflake_D_L.FAX_NUMBER__REPORTER__NA.getLocalizedLabel();
        emailAddressLabel = UiSheetLabelsFromSnowflake_D_L.EMAIL_ADDRESS__REPORTER__NA.getLocalizedLabel();

        titleSalutationReportDto = ReportFieldsDto.builder()
                .section(Section.REPORTER.getValue())
                .subsection(reporterSubsectionName)
                .fieldLabel(titleSalutationLabel)
                .caseValue(protectedValue)
                .intakeValue(protectedValue)
                .build();

        firstNameReporterDto= ReportFieldsDto.builder()
                .section(Section.REPORTER.getValue())
                .subsection(reporterSubsectionName)
                .fieldLabel(firstNameLabel)
                .caseValue(protectedValue)
                .intakeValue(protectedValue)
                .build();

        middleNameReporterDto = ReportFieldsDto.builder()
                .section(Section.REPORTER.getValue())
                .subsection(reporterSubsectionName)
                .fieldLabel(middleNameLabel)
                .caseValue(protectedValue)
                .intakeValue(protectedValue)
                .build();

        lastNameReporterDto = ReportFieldsDto.builder()
                .section(Section.REPORTER.getValue())
                .subsection(reporterSubsectionName)
                .fieldLabel(lastNameLabel)
                .caseValue(protectedValue)
                .intakeValue(protectedValue)
                .build();

        streetAddressReporterDto = ReportFieldsDto.builder()
                .section(Section.REPORTER.getValue())
                .subsection(reporterSubsectionName)
                .fieldLabel(streetAddressLabel)
                .caseValue(protectedValue)
                .intakeValue(protectedValue)
                .build();

        cityReporterDto = ReportFieldsDto.builder()
                .section(Section.REPORTER.getValue())
                .subsection(reporterSubsectionName)
                .fieldLabel(cityLabel)
                .caseValue(protectedValue)
                .intakeValue(protectedValue)
                .build();

        stateProvinceDto = ReportFieldsDto.builder()
                .section(Section.REPORTER.getValue())
                .subsection(reporterSubsectionName)
                .fieldLabel(stateProvinceLabel)
                .caseValue(protectedValue)
                .intakeValue(protectedValue)
                .build();

        countyDto = ReportFieldsDto.builder()
                .section(Section.REPORTER.getValue())
                .subsection(reporterSubsectionName)
                .fieldLabel(countyLabel)
                .caseValue(protectedValue)
                .intakeValue(protectedValue)
                .build();

        postalCodeDto = ReportFieldsDto.builder()
                .section(Section.REPORTER.getValue())
                .subsection(reporterSubsectionName)
                .fieldLabel(postalCodeLabel)
                .caseValue(protectedValue)
                .intakeValue(protectedValue)
                .build();

        phoneNumberDto = ReportFieldsDto.builder()
                .section(Section.REPORTER.getValue())
                .subsection(reporterSubsectionName)
                .fieldLabel(phoneNumberLabel)
                .caseValue(protectedValue)
                .intakeValue(protectedValue)
                .build();

        faxNumberDto = ReportFieldsDto.builder()
                .section(Section.REPORTER.getValue())
                .subsection(reporterSubsectionName)
                .fieldLabel(faxNumberLabel)
                .caseValue(protectedValue)
                .intakeValue(protectedValue)
                .build();

        emailAddressDto = ReportFieldsDto.builder()
                .section(Section.REPORTER.getValue())
                .subsection(reporterSubsectionName)
                .fieldLabel(emailAddressLabel)
                .caseValue(protectedValue)
                .intakeValue(protectedValue)
                .build();

        reporterComponentModel = ReportersComponentModel.builder()
                .title(protectedValue)
                .firstName(protectedValue)
                .middleName(protectedValue)
                .lastName(protectedValue)
                .streetAddress1(protectedValue)
                .city(protectedValue)
                .stateOfProvince(protectedValue)
                .county(protectedValue)
                .postalCode(protectedValue)
                .phoneNumber(protectedValue)
                .faxNumber(protectedValue)
                .email(protectedValue)
                .build();
        sectionsToScroll = List.of(Section.REPORTER.getValue());
    }

    @TmsLinks({@TmsLink("ELEM-158627")})
    @Description("CI Only | Non PII User | Event | Verify whether the PII protected fields display as PROTECTED in the CC screen and Difference report.")
    @Test(groups = {"ELEM-158627", "Regression", "Formal", "CIOnly", "V8"})
    public void ELEM_158627_VerifyReporterPIIFieldsInCCScreenAndReportsForNonPIIUser() {
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_2, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsectionName, titleSalutationLabel, protectedValue, protectedValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsectionName, firstNameLabel, protectedValue, protectedValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsectionName, middleNameLabel, protectedValue, protectedValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsectionName, lastNameLabel, protectedValue, protectedValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsectionName, streetAddressLabel, protectedValue, protectedValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsectionName, cityLabel, protectedValue, protectedValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsectionName, stateProvinceLabel, protectedValue, protectedValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsectionName, countyLabel, protectedValue, protectedValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsectionName, postalCodeLabel, protectedValue, protectedValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsectionName, phoneNumberLabel, protectedValue, protectedValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsectionName, faxNumberLabel, protectedValue, protectedValue)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.REPORTER.getValue(), reporterSubsectionName, emailAddressLabel, protectedValue, protectedValue)).trigger();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-158627", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(titleSalutationReportDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, titleSalutationLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(firstNameReporterDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, firstNameLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(lastNameReporterDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, lastNameLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(middleNameReporterDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, middleNameLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(streetAddressReporterDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, streetAddressLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(cityReporterDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, cityLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(stateProvinceDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, stateProvinceLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(countyDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, countyLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(postalCodeDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, postalCodeLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(faxNumberDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, faxNumberLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(emailAddressDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, emailAddressLabel, rowNumber)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(phoneNumberDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, phoneNumberLabel, rowNumber)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(intakeModel.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(intakeModel.getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + intakeModel.getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, deltaJsonKey)).trigger();
    }
}