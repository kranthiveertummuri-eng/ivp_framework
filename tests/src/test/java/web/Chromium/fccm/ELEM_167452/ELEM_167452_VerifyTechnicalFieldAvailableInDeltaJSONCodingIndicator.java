package web.Chromium.fccm.ELEM_167452;

import data.enums.AppUser;
import data.enums.Color;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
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
import java.util.Map;

import static data.enums.Color.GRAY;
import static data.enums.Color.RED;

public class ELEM_167452_VerifyTechnicalFieldAvailableInDeltaJSONCodingIndicator extends NoLoginWebTest {

    private final int rowNumber1 = 1;
    private final int rowNumber2 = 2;
    private final int rowNumber3 = 3;
    private final String productName1 = "Product #1";
    private final String productName2 = "Product #2";
    private final String productName3 = "Product #3";
    private final String codingIndicatorPath1 = "csr_product[0].coding_indicator.name.text_en";
    private final String codingIndicatorPath2 = "csr_product[1].coding_indicator.name.text_en";
    private final String codingIndicatorPath3 = "csr_product[2].coding_indicator.name.text_en";
    Map<Integer, Color> ccExpectedProductsFooterColors;
    List<String> productNameAsReported;
    List<String> codingIndicator;
    private String codingIndicatorFieldLabel;
    private String productNameAsReportedFieldLabel;
    private List<String> sectionsToScroll;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167452_VerifyTechnicalFieldAvailableInDeltaJSONCodingIndicator() {

        codingIndicatorFieldLabel = UiSheetLabelsFromSnowflake_A_C.CODING_INDICATOR__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel();
        productNameAsReportedFieldLabel = UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME_AS_REPORTED__CASE_OVERVIEW__PRODUCTS.getLocalizedLabel();

        ccExpectedProductsFooterColors = Map.of(1, RED, 2, GRAY, 3, GRAY);

        productNameAsReported = List.of(productNameAsReportedFieldLabel);
        codingIndicator = List.of(codingIndicatorFieldLabel);

        sectionsToScroll = List.of(Section.PATIENT.getValue(),
                Section.EVENTS.getValue(),
                Section.PRODUCT.getValue());
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-167452-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-167452-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-167452-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-167452-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167452")})
    @Description("FCCM | CI ONLY | Un-Matched | Product Section-->Drug,Vaccine,Device | Verify the technical field is to be available into Delta JSON")
    @Test(groups = {"ELEM-167452", "Formal", "Regression", "English", "V8.1"})
    public void ELEM_167452_VerifyTechnicalFieldAvailableInDeltaJSONCodingIndicator() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName1, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName3, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyFooterRowsColorsFeature(Section.PRODUCT, ccExpectedProductsFooterColors)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-167452", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();

        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber1)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber2)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber3)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();

        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName1, productNameAsReported)).trigger();
        add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue())).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName2, productNameAsReported)).trigger();
        add(new VerifyToggleDisabledForSectionFeature(Section.PRODUCT.getValue())).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName3, productNameAsReported)).trigger();
        add(new VerifyToggleDisabledForSectionFeature(Section.PRODUCT.getValue())).trigger();

        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, codingIndicatorPath1)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, codingIndicatorPath2)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, codingIndicatorPath3)).trigger();
    }
}