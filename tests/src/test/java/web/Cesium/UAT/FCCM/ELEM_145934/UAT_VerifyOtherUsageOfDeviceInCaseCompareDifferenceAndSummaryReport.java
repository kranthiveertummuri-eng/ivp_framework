package web.Cesium.UAT.FCCM.ELEM_145934;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.picklists.Status;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsFeature;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import synapsert.models.TestArtifactsCollection;
import utils.TestData;
import utils.wsc.api_query.CaseQuery;
import web.caseintake.CIBaseWebTest;

import java.io.File;
import java.util.List;

public class UAT_VerifyOtherUsageOfDeviceInCaseCompareDifferenceAndSummaryReport  extends CIBaseWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-145934-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-145934-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-145934-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-145934-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    private String productName1 = "Product #1";
    private String productName2 = "Product #2";
    private String productName3 = "Product #3";
    private String product1SubsectionName = "Product Information #1";
    private String product2SubsectionName = "Product Information #2";
    private String product3SubsectionName = "Product Information #3";
    private int record1 = 1;
    private int record2 = 2;
    private int record3 = 3;
    private int columnIndex1 = 1;
    private int columnIndex2 = 2;
    private int columnIndex4 = 4;

    private ProductComponentModel product1ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.WONDER_FLOSSER_US)
            .additionalManufacturerNarrative(UIStrings.YES)
            .otherUsageOfDevice("Other Usage Text")
            .build();

    private ProductComponentModel product1ModelForIntake = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.WONDER_FLOSSER_US)
            .correctedDataDetails(UIStrings.NO)
            .otherUsageOfDevice("Other Usage Text")
            .build();

    private ProductComponentModel product1MergedModel = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.WONDER_FLOSSER_US)
            .otherUsageOfDevice("Other Usage Text")
            .correctedDataDetails(UIStrings.NO)
            .build();

    private ProductComponentModel product2ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.WONDER_DEVICE_WORLDWIDE)
            .additionalManufacturerNarrative(UIStrings.YES)
            .otherUsageOfDevice("Other Device 1")
            .build();

    private ProductComponentModel product2ModelForIntake = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.WONDER_DEVICE_WORLDWIDE)
            .correctedDataDetails(UIStrings.NO)
            .otherUsageOfDevice("Other Device 2")
            .build();

    private ProductComponentModel product2MergedModel = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.WONDER_DEVICE_WORLDWIDE)
            .otherUsageOfDevice("Other Device 2")
            .correctedDataDetails(UIStrings.NO)
            .build();

    private ProductComponentModel product3ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.WONDER_SANITIZER_US)
            .otherUsageOfDevice("Other Device 3")
            .build();


    @TmsLinks({@TmsLink("ELEM-145934")})
    @Description("UAT | FCCM | Full IVP | InActive Case | Verify Other Usage of Device field under Device>Investigation Details subsection in Case Compare, Difference Report, Summary Report and Perform Merge")
    @Test(groups = {"ELEM-145934", "UAT", "V7.2"})
    public void UAT_VerifyOtherUsageOfDeviceInCaseCompareDifferenceAndSummaryReport() {

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, UIStrings.PRODUCT_NAME_AS_REPORTED, product1ModelForCase.getProductNameAsReported(), product1ModelForIntake.getProductNameAsReported())).triggerWithoutLogin();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), product1ModelForCase.getOtherUsageOfDevice(), product1ModelForIntake.getOtherUsageOfDevice())).triggerWithoutLogin();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, UiSheetLabelsFromSnowflake_A_C.ADDITIONAL_MANUFACTURER_NARRATIVE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), product1ModelForCase.getAdditionalManufacturerNarrative(), columnIndex1)).triggerWithoutLogin();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, UIStrings.CORRECTED_DATA, product1ModelForIntake.getCorrectedDataDetails(), columnIndex1)).triggerWithoutLogin();

        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, UIStrings.PRODUCT_NAME_AS_REPORTED, product2ModelForCase.getProductNameAsReported(), product2ModelForIntake.getProductNameAsReported())).triggerWithoutLogin();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), product2ModelForCase.getOtherUsageOfDevice(), columnIndex1)).triggerWithoutLogin();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), product2ModelForIntake.getOtherUsageOfDevice(), columnIndex1)).triggerWithoutLogin();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, UiSheetLabelsFromSnowflake_A_C.ADDITIONAL_MANUFACTURER_NARRATIVE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), product2ModelForCase.getAdditionalManufacturerNarrative(), columnIndex1)).triggerWithoutLogin();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, UIStrings.CORRECTED_DATA, product2ModelForIntake.getCorrectedDataDetails(), columnIndex1)).triggerWithoutLogin();

        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, UIStrings.PRODUCT_NAME_AS_REPORTED, product3ModelForCase.getProductNameAsReported(), columnIndex1)).triggerWithoutLogin();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), product3ModelForCase.getOtherUsageOfDevice(), columnIndex1)).triggerWithoutLogin();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).triggerWithoutLogin();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-145934", differenceReport.getName());

        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), record1)).triggerWithoutLogin();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(product1SubsectionName, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), columnIndex2, product1ModelForCase.getOtherUsageOfDevice())).triggerWithoutLogin();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(product1SubsectionName, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), columnIndex4, product1ModelForIntake.getOtherUsageOfDevice())).triggerWithoutLogin();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UiSheetLabelsFromSnowflake_A_C.ADDITIONAL_MANUFACTURER_NARRATIVE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), 2)).triggerWithoutLogin();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport,UIStrings.CORRECTED_DATA_DETAILS, record1)).triggerWithoutLogin();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(product1SubsectionName, UIStrings.CORRECTED_DATA_DETAILS, columnIndex2, product1ModelForIntake.getCorrectedDataDetails())).triggerWithoutLogin();

        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), record2)).triggerWithoutLogin();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(product2SubsectionName, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), columnIndex2, product2ModelForCase.getOtherUsageOfDevice())).triggerWithoutLogin();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(product2SubsectionName, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), columnIndex4, product2ModelForIntake.getOtherUsageOfDevice())).triggerWithoutLogin();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UiSheetLabelsFromSnowflake_A_C.ADDITIONAL_MANUFACTURER_NARRATIVE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), 4)).triggerWithoutLogin();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport,UIStrings.CORRECTED_DATA_DETAILS, record2)).triggerWithoutLogin();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(product2SubsectionName, UIStrings.CORRECTED_DATA_DETAILS, columnIndex2, product1ModelForIntake.getCorrectedDataDetails())).triggerWithoutLogin();

        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), record3)).triggerWithoutLogin();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(product3SubsectionName, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), columnIndex2, product3ModelForCase.getOtherUsageOfDevice())).triggerWithoutLogin();

        add(new SwitchToCaseComparisonTabFeature()).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new VerifyCaseMergeScreenDisplayedFeature()).triggerWithoutLogin();
        add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue())).triggerWithoutLogin();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName2)).triggerWithoutLogin();
        add(new ClickOnToggleButtonForFieldFeature(UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel())).triggerWithoutLogin();
        add(new VerifyToggleButtonSelectedForFieldFeature(UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel())).triggerWithoutLogin();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).triggerWithoutLogin();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).triggerWithoutLogin();

        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(getCaseModel().getCaseNumber(), AppUser.CASE_PROCESSING_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_SUPERVISOR)).triggerWithoutLogin();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).triggerWithoutLogin();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId)).triggerWithoutLogin();
        add(new VerifyFollowUpCreatedNotificationFeature()).triggerWithoutLogin();
        add(new VerifyProductAllFieldsFeature(List.of(product1MergedModel))).triggerWithoutLogin();
        add(new VerifyProductAllFieldsFeature(List.of(product2MergedModel))).triggerWithoutLogin();
        add(new VerifyProductAllFieldsFeature(List.of(product3ModelForCase))).triggerWithoutLogin();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).triggerWithoutLogin();

        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(product1SubsectionName, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), columnIndex2, product1ModelForCase.getOtherUsageOfDevice())).triggerWithoutLogin();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(product1SubsectionName, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), columnIndex4, product1ModelForIntake.getOtherUsageOfDevice())).triggerWithoutLogin();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(product1SubsectionName, UIStrings.CORRECTED_DATA_DETAILS, columnIndex2, product1ModelForIntake.getCorrectedDataDetails())).triggerWithoutLogin();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(product2SubsectionName, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), columnIndex2, product2ModelForCase.getOtherUsageOfDevice())).triggerWithoutLogin();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(product2SubsectionName, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), columnIndex4, product2ModelForIntake.getOtherUsageOfDevice())).triggerWithoutLogin();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(product2SubsectionName, UIStrings.CORRECTED_DATA_DETAILS, columnIndex2, product1ModelForIntake.getCorrectedDataDetails())).triggerWithoutLogin();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(product3SubsectionName, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), columnIndex2, product3ModelForCase.getOtherUsageOfDevice())).triggerWithoutLogin();
        add(new DownloadSummaryReportAndUploadToJiraFeature("ELEM-145934")).triggerWithoutLogin();
    }
}