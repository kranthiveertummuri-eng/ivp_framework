package web.caseintake.intakeitems.ELEM_146316;

import data.dto.ReportFieldsDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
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
import web.caseintake.CIBaseWebTest;

import java.io.File;
import java.util.List;

public class ELEM_146316_verifyPresenceOfOtherUsageOfDeviceIntoProductSectionUnmatchedDataActiveCase extends CIBaseWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-146316-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-146316-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-146316-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-146316-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    private int rowNumber = 1;
    private String otherUsageOfDeviceField = "csr_product[0].device_usage_other_text.text_en";
    private int columIndex1 = 1;
    private String productName = "Product #1";
    private String otherUsageOfDeviceCaseValue = "Other Usage Case";
    private String otherUsageOfDeviceIntakeValue = "Other Usage Intake";
    private String productSubsectionName = "Product Information #1";

    List<String> sectionsToScroll = List.of(Section.PRODUCT.getValue());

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

    @TmsLinks({@TmsLink("ELEM-146316")})
    @Description("FCCM | Full IVP | Active Case | Verify the presence of 'Other Usage of device' into product section (Un Matched Data)")
    @Test(groups = {"ELEM-146316", "Formal", "Regression", "V7.2"})
    public void ELEM_146316_verifyPresenceOfOtherUsageOfDeviceIntoProductSectionUnmatchedDataActiveCase() {

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                .add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber()))
                .add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), otherUsageOfDeviceCaseValue, columIndex1))
                .add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), otherUsageOfDeviceIntakeValue, columIndex1))
                .add(new SwitchToDifferenceReportAndVerifyItOpenedFeature())
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-146316", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll))
                .add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto))
                .add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), rowNumber))
                .add(new SwitchToCaseComparisonTabFeature())
                .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED))
                .add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new ChangeCaseOwnerFeature(getCaseModel().getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel().getCaseId()))
                .add(new VerifyPresenceOfFollowUpReceivedNotificationFeature())
                .add(new ClickOnFollowUpReceivedNotificationFeature())
                .add(new OpenCaseComparisonFeature())
                .add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), otherUsageOfDeviceCaseValue, columIndex1))
                .add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), otherUsageOfDeviceIntakeValue, columIndex1))
                .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                .add(new VerifyCaseMergeScreenDisplayedFeature())
                .add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue()))
                .add(new SelectRecordWithNameOnCaseCompareFeature(productName))
                .add(new VerifyToggleDisabledForSectionFeature(Section.PRODUCT.getValue()))
                .add(new ClickOnToggleButtonForFieldFeature(ProductFields.OTHER_USAGE_OF_DEVICE.getLabel()))
                .add(new VerifyToggleButtonSelectedForFieldFeature(ProductFields.OTHER_USAGE_OF_DEVICE.getLabel()))
                .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                .add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new ClickOnDocumentNameAndSwitchToSecondTabFeature())
                .add(new ScrollToSectionOfReportFeature(sectionsToScroll))
                .add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto))
                .add(new DownloadSummaryReportAndUploadToJiraFeature("ELEM-146316"))
                .triggerWithoutLogin();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, otherUsageOfDeviceIntakeValue, otherUsageOfDeviceField)).triggerWithoutLogin();
    }
}