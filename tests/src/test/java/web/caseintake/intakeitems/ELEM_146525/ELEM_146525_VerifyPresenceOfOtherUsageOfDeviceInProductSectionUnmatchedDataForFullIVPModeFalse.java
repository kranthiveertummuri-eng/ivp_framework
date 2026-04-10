package web.caseintake.intakeitems.ELEM_146525;

import data.dto.ReportFieldsDto;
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


public class ELEM_146525_VerifyPresenceOfOtherUsageOfDeviceInProductSectionUnmatchedDataForFullIVPModeFalse extends CIBaseWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-146525-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-146525-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-146525-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-146525-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    private int rowNumber = 1;
    private String productName = "Product #1";
    private String productSubsectionName = "Product Information #1";
    private String otherUsageFieldValueCase = "Other Usage Case";
    private String otherUsageFieldValueIntake = "Other Usage Intake";
    private String deltaJsonField = "csr_product[0].device_usage_other_text.text_en";


    private final ReportFieldsDto reportFieldsDto = ReportFieldsDto.builder()
            .section(Section.PRODUCT.getValue())
            .subsection(productSubsectionName)
            .fieldLabel(ProductFields.OTHER_USAGE_OF_DEVICE.getLabel())
            .caseValue(otherUsageFieldValueCase)
            .intakeValue(otherUsageFieldValueIntake)
            .build();

    @TmsLinks({@TmsLink("ELEM-146525")})
    @Description("FCCM | Full IVP-False | Device | Verify the presence of 'Other usage of device' into product section (Un Matched Data)")
    @Test(groups = {"ELEM-146525", "Formal", "V7.2"})
    public void ELEM_146525_VerifyPresenceOfOtherUsageOfDeviceInProductSectionUnmatchedDataForFullIVPModeFalse() {

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                .add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber()))
                .add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), otherUsageFieldValueCase, rowNumber))
                .add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), otherUsageFieldValueIntake, rowNumber))
                .add(new SwitchToDifferenceReportAndVerifyItOpenedFeature())
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-146525", differenceReport.getName());

        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto))
                .add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, ProductFields.OTHER_USAGE_OF_DEVICE.getLabel(), rowNumber))
                .add(new SwitchToCaseComparisonTabFeature())
                .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                .add(new VerifyCaseMergeScreenDisplayedFeature())
                .add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue()))
                .add(new SelectRecordWithNameOnCaseCompareFeature(productName))
                .add(new VerifyToggleButtonNotSelectedForFieldFeature(ProductFields.OTHER_USAGE_OF_DEVICE.getLabel()))
                .add(new ClickOnToggleButtonForFieldFeature(ProductFields.OTHER_USAGE_OF_DEVICE.getLabel()))
                .add(new VerifyToggleButtonSelectedForFieldFeature(ProductFields.OTHER_USAGE_OF_DEVICE.getLabel()))
                .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                .triggerWithoutLogin();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, otherUsageFieldValueIntake, deltaJsonField))
                .triggerWithoutLogin();
    }
}