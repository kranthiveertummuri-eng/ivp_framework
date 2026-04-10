package web.Chromium.fccm;

import data.enums.AppUser;
import data.enums.Color;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsFeature;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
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
import java.util.Map;

import static data.constans.UIStrings.PRODUCT_INFORMATION;
import static data.enums.Color.*;

public class ELEM_166759_VerifyTechnicalFieldAvailableInDeltaJSONWHODrugCode extends NoLoginWebTest {
    private final int columnIndex1 = 1;
    private final int columnIndex2 = 2;
    private final int rowNumber1 = 1;
    private final int rowNumber2 = 2;
    private final int rowNumber3 = 3;
    private final int rowNumber4 = 4;
    private final String productName1 = "Product #1";
    private final String productName2 = "Product #2";
    private final String whoDrugNamePath1 = "csr_product[0]";
    private final String whoDrugCode1 = "127121.02.002";
    private final String whoDrugCode2 = "139502.07.008";
    private final String whoDrugNamePath2 = "csr_product[1]";
    private final String productSubsectionName1 = PRODUCT_INFORMATION + " #1";
    private final String productSubsectionName2 = PRODUCT_INFORMATION + " #2";
    Map<Integer, Color> ccExpectedProductsFooterColors;
    List<String> productNameAsReported;
    List<String> codingIndicator;
    private String whoDrugFieldLabel;
    private String productNameAsReportedFieldLabel;
    private List<String> sectionsToScroll;
    private ProductComponentModel product1MergedModel;
    private ProductComponentModel product2MergedModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166759_VerifyTechnicalFieldAvailableInDeltaJSONWHODrugCode() {

        whoDrugFieldLabel = UiSheetLabelsFromSnowflake_M_Z.WHO_DRUG_CODE__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
        productNameAsReportedFieldLabel = UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME_AS_REPORTED__CASE_OVERVIEW__PRODUCTS.getLocalizedLabel();

        ccExpectedProductsFooterColors = Map.of(1, GRAY, 2, GRAY);

        productNameAsReported = List.of(productNameAsReportedFieldLabel);
        codingIndicator = List.of(whoDrugFieldLabel);

        sectionsToScroll = List.of(Section.PATIENT.getValue(),
                Section.PRODUCT.getValue());

        product1MergedModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US)
                .whoDrugCode(whoDrugCode1)
                .build();

        product2MergedModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_VACCINE)
                .whoDrugCode(whoDrugCode2)
                .build();
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-166759-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-166759-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-166759-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-166759-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-166759")})
    @Description("FCCM | FULL IVP | Active | Matched | Product Section | Verify the field is not available in Case Compare screen, Difference Report, Summary report and Delta JSON encoded via CPD browser (Drug,Device,Vaccine,Combination Prod)")
    @Test(groups = {"ELEM-166759", "Formal", "Regression", "English", "V8.1"})
    public void ELEM_166759_VerifyTechnicalFieldAvailableInDeltaJSONWHODrugCode() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName1, Section.PRODUCT.getValue(), whoDrugFieldLabel)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), whoDrugFieldLabel)).trigger();
        add(new VerifyFooterRowsColorsFeature(Section.PRODUCT, ccExpectedProductsFooterColors)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();
        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(Section.PRODUCT.getValue(), whoDrugFieldLabel, rowNumber1)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(Section.PRODUCT.getValue(), whoDrugFieldLabel, rowNumber2)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(Section.PRODUCT.getValue(), whoDrugFieldLabel, rowNumber3)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(Section.PRODUCT.getValue(), whoDrugFieldLabel, rowNumber4)).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-166759", differenceReport.getName());
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber1)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber2)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new ChangeCaseOwnerFeature(getCaseModel().getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel().getCaseId())).trigger();
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).trigger();
        add(new ClickOnFollowUpReceivedNotificationFeature()).trigger();
        add(new OpenCaseComparisonFeature()).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName1, Section.PRODUCT.getValue(), whoDrugFieldLabel)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), whoDrugFieldLabel)).trigger();
        add(new VerifyFooterRowsColorsFeature(Section.PRODUCT, ccExpectedProductsFooterColors)).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue())).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName1)).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName1, productNameAsReported)).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName1)).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName2, productNameAsReported)).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new VerifyCountForItemsForSection(Section.PRODUCTS.getValue(), 2)).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(product1MergedModel))).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(product2MergedModel))).trigger();
        add(new VerifyCountForItemsForSection(Section.ATTACHMENTS.getValue(), 2)).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();
        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(productSubsectionName1, whoDrugFieldLabel, columnIndex1)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(productSubsectionName2, whoDrugFieldLabel, columnIndex1)).trigger();

        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-166759", summaryReport.getName());

        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameAsReportedFieldLabel, columnIndex1)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameAsReportedFieldLabel, columnIndex2)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, whoDrugNamePath1)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, whoDrugNamePath2)).trigger();
    }
}