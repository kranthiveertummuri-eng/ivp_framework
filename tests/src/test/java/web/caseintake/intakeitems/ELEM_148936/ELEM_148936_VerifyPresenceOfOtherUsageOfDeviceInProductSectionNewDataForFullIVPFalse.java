package web.caseintake.intakeitems.ELEM_148936;

import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.sobjectfields.ProductFields;
import domain.web.featuresimpl.chromium.*;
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

public class ELEM_148936_VerifyPresenceOfOtherUsageOfDeviceInProductSectionNewDataForFullIVPFalse extends CIBaseWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder().caseId(String.valueOf(TestData.csvMap.get("ELEM-148936-CASE01").getCSR_ID().get(0))).caseNumber(String.valueOf(TestData.csvMap.get("ELEM-148936-CASE01").getCSR_NUMBER().get(0))).build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder().intakeId(String.valueOf(TestData.csvMap.get("ELEM-148936-INTAKE01").getINTAKE_ID().get(0))).intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-148936-INTAKE01").getINTAKE_NUMBER().get(0))).build();
    }

    private int rowNumber = 1;
    private String otherUsageOfDeviceField = "csr_product[0].device_usage_other_text.text_en";
    private int columIndex1 = 1;
    private String productName = "Product #1";
    private String otherUsageOfDeviceIntakeValue = "Device Intake";
    private String productSubsectionName = "Product Information #1";
    private int columIndex2 = 2;

    List<String> sectionsToScroll = List.of(Section.REPORTER.getValue(), Section.PATIENT.getValue(), Section.PARENT.getValue(), Section.EVENTS.getValue(), Section.PRODUCT.getValue());

    @TmsLinks({@TmsLink("ELEM-148936")})
    @Description("FCCM | Full IVP-False | Device | Verify the presence of 'Other usage of device' into product section (New data)")
    @Test(groups = {"ELEM-148936", "Formal", "Regression", "V7.2"})
    public void ELEM_148936_VerifyPresenceOfOtherUsageOfDeviceInProductSectionNewDataForFullIVPFalse() {

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), otherUsageOfDeviceIntakeValue, columIndex1)).triggerWithoutLogin();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).triggerWithoutLogin();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-148936", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).triggerWithoutLogin();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), otherUsageOfDeviceIntakeValue, columIndex2));
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), rowNumber)).triggerWithoutLogin();
        add(new SwitchToCaseComparisonTabFeature()).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new VerifyCaseMergeScreenDisplayedFeature()).triggerWithoutLogin();
        add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue())).triggerWithoutLogin();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName)).triggerWithoutLogin();
        add(new VerifyToggleButtonSelectedForFieldFeature(ProductFields.OTHER_USAGE_OF_DEVICE.getLabel())).triggerWithoutLogin();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).triggerWithoutLogin();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, otherUsageOfDeviceIntakeValue, otherUsageOfDeviceField)).triggerWithoutLogin();
    }
}