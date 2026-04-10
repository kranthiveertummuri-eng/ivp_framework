package web.caseintake.intakeitems.ELEM_146314;

import data.dto.ReportFieldsDto;
import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.picklists.Status;
import data.sobjectfields.ProductFields;
import domain.web.featuresimpl.chromium.*;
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
import utils.wsc.api_query.CaseQuery;
import web.caseintake.CIBaseWebTest;

import java.io.File;
import java.util.List;

public class ELEM_146314_VerifyPresenceOfOtherUsageOfDeviceInProductSectionMatchedDataForInactiveCase extends CIBaseWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-146314-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-146314-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-146314-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-146314-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    private int rowNumber = 1;
    private String productName = "Product #1";
    private String productSubsectionName = "Product Information #1";
    private String otherUsageFieldValue = "Other Usage Device";

    List<String> sectionsToScroll = List.of(Section.REPORTER.getValue(),
            Section.PATIENT.getValue(),
            Section.EVENTS.getValue(),
            Section.PRODUCT.getValue());
    private final ReportFieldsDto reportFieldsDto = ReportFieldsDto.builder()
            .section(Section.PRODUCT.getValue())
            .subsection(productSubsectionName)
            .fieldLabel(ProductFields.OTHER_USAGE_OF_DEVICE.getLabel())
            .caseValue(otherUsageFieldValue)
            .intakeValue(otherUsageFieldValue)
            .build();

    @TmsLinks({@TmsLink("ELEM-146314")})
    @Description("FCCM | Full IVP | In-Active Case | Verify the presence of 'Other Usage of device' into product section (Matched Data)")
    @Test(groups = {"ELEM-146314", "Sanity", "V7.2"})
    public void ELEM_146314_VerifyPresenceOfOtherUsageOfDeviceInProductSectionMatchedDataForActiveCase() {

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                .add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber()))
                .add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), otherUsageFieldValue, otherUsageFieldValue))
                .add(new SwitchToDifferenceReportAndVerifyItOpenedFeature())
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-146314", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll))
                .add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto))
                .add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), rowNumber))
                .add(new SwitchToCaseComparisonTabFeature())
                .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                .add(new VerifyCaseMergeScreenDisplayedFeature())
                .add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue()))
                .add(new SelectRecordWithNameOnCaseCompareFeature(productName))
                .add(new VerifyToggleDisabledForSectionFeature(Section.PRODUCT.getValue()))
                .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                .add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR))
                .triggerWithoutLogin();

        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(getCaseModel().getCaseNumber(), AppUser.CASE_PROCESSING_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId))
                .add(new VerifyFollowUpCreatedNotificationFeature())
                .add(new ClickOnDocumentNameAndSwitchToSecondTabFeature())
                .add(new ScrollToSectionOfReportFeature(sectionsToScroll))
                .add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto))
                .add(new DownloadSummaryReportAndUploadToJiraFeature("ELEM-146314"))
                .triggerWithoutLogin();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, otherUsageFieldValue))
                .triggerWithoutLogin();
    }
}