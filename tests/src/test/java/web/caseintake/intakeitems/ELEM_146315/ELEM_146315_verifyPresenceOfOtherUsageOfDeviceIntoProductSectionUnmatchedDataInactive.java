package web.caseintake.intakeitems.ELEM_146315;

import data.dto.ReportFieldsDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.picklists.Status;
import data.sobjectfields.ProductFields;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsFeature;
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

public class ELEM_146315_verifyPresenceOfOtherUsageOfDeviceIntoProductSectionUnmatchedDataInactive extends CIBaseWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-146315-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-146315-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-146315-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-146315-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    private int rowNumber = 1;
    private String otherUsageOfDeviceField = "csr_product[0].device_usage_other_text.text_en";
    private int columIndex1 = 1;
    private String productName = "Product #1";
    private String otherUsageOfDeviceCaseValue = "Device Case";
    private String otherUsageOfDeviceIntakeValue = "Device Intake";
    private String productSubsectionName = "Product Information #1";

    List<String> sectionsToScroll = List.of(Section.REPORTER.getValue(),
            Section.PATIENT.getValue(),
            Section.PARENT.getValue(),
            Section.EVENTS.getValue(),
            Section.PRODUCT.getValue());

    private final ReportFieldsDto reportFieldsDto = ReportFieldsDto.builder()
            .section(Section.PRODUCT.getValue())
            .subsection(productSubsectionName)
            .fieldLabel(ProductFields.OTHER_USAGE_OF_DEVICE.getLabel())
            .caseValue(otherUsageOfDeviceCaseValue)
            .intakeValue(otherUsageOfDeviceIntakeValue)
            .build();

    private ProductComponentModel productModel = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.WONDER_FLOSSER_US)
            .otherUsageOfDevice(otherUsageOfDeviceIntakeValue)
            .build();

    @TmsLinks({@TmsLink("ELEM-146315")})
    @Description("FCCM | Full IVP | In-Active Case | Verify the presence of 'Other Usage of device' into product section (Un Matched Data)")
    @Test(groups = {"ELEM-146315", "Regression", "V7.2"})
    public void ELEM_146315_verifyPresenceOfOtherUsageOfDeviceIntoProductSectionUnmatchedDataInactive() {

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), otherUsageOfDeviceCaseValue, columIndex1)).triggerWithoutLogin();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), otherUsageOfDeviceIntakeValue, columIndex1)).triggerWithoutLogin();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).triggerWithoutLogin();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-146315", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).triggerWithoutLogin();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto)).triggerWithoutLogin();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), rowNumber)).triggerWithoutLogin();
        add(new SwitchToCaseComparisonTabFeature()).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new VerifyCaseMergeScreenDisplayedFeature()).triggerWithoutLogin();
        add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue())).triggerWithoutLogin();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName)).triggerWithoutLogin();
        add(new VerifyToggleDisabledForSectionFeature(Section.PRODUCT.getValue())).triggerWithoutLogin();
        add(new ClickOnToggleButtonForFieldFeature(ProductFields.OTHER_USAGE_OF_DEVICE.getLabel())).triggerWithoutLogin();
        add(new VerifyToggleButtonSelectedForFieldFeature(ProductFields.OTHER_USAGE_OF_DEVICE.getLabel())).triggerWithoutLogin();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).triggerWithoutLogin();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).triggerWithoutLogin();

        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(getCaseModel().getCaseNumber(), AppUser.CASE_PROCESSING_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_SUPERVISOR)).triggerWithoutLogin();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).triggerWithoutLogin();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId)).triggerWithoutLogin();
        add(new VerifyFollowUpCreatedNotificationFeature()).triggerWithoutLogin();
        add(new VerifyProductAllFieldsFeature(List.of(productModel))).triggerWithoutLogin();
        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).triggerWithoutLogin();
        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).triggerWithoutLogin();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto)).triggerWithoutLogin();
        add(new DownloadSummaryReportAndUploadToJiraFeature("ELEM-146315")).triggerWithoutLogin();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, otherUsageOfDeviceIntakeValue, otherUsageOfDeviceField)).triggerWithoutLogin();
    }
}