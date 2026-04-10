package web.Chromium.Intake.case_merge.ELEM_146313;

import data.dto.ReportFieldsDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.sobjectfields.ProductFields;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.io.File;

public class ELEM_146313_VerifyPresenceOfOtherUsageOfDeviceInProductSectionMatchedDataForActiveCase extends NoLoginWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-146313-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-146313-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-146313-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-146313-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    private int rowNumber = 1;
    private String productName = "Product #1";
    private String productSubsectionName = "Product Information #1";
    private String otherUsageFieldValue = "Other Usage Device";

    private final ReportFieldsDto reportFieldsDto = ReportFieldsDto.builder()
            .section(Section.PRODUCT.getValue())
            .subsection(productSubsectionName)
            .fieldLabel(ProductFields.OTHER_USAGE_OF_DEVICE.getLabel())
            .caseValue(otherUsageFieldValue)
            .intakeValue(otherUsageFieldValue)
            .build();

    @TmsLinks({@TmsLink("ELEM-146313")})
    @Description("FCCM | Full IVP | Active Case | Verify the presence of 'Other Usage of device' into product section (Matched Data)")
    @Test(groups = {"ELEM-146313", "Sanity", "V7.2"})
    public void ELEM_146313_VerifyPresenceOfOtherUsageOfDeviceInProductSectionMatchedDataForActiveCase() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), otherUsageFieldValue, otherUsageFieldValue)).trigger();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-146313", differenceReport.getName());

        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), rowNumber)).trigger();
        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new ChangeCaseOwnerFeature(getCaseModel().getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel().getCaseId())).trigger();
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).trigger();
        add(new ClickOnFollowUpReceivedNotificationFeature()).trigger();
        add(new OpenCaseComparisonFeature()).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, UiSheetLabelsFromSnowflake_M_Z.OTHER_USAGE_OF_DEVICE__DEVICE__INVESTIGATION_DETAILS.getLocalizedLabel(), otherUsageFieldValue, otherUsageFieldValue)).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue())).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName)).trigger();
        add(new VerifyToggleDisabledForSectionFeature(Section.PRODUCT.getValue())).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();
        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto)).trigger();
        add(new DownloadSummaryReportAndUploadToJiraFeature("ELEM-146313")).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, otherUsageFieldValue)).trigger();
    }
}