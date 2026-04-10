package web.Chromium.Intake.case_merge;

import data.constans.UIStrings;
import data.enums.Color;
import data.enums.caseintake.*;
import data.picklists.CountrySnowflake;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import domain.web.featuresimpl.caseintake.event.EncodeEventAndSaveFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import org.testng.annotations.BeforeClass;
import data.sobjectfields.CSRReactionFields;
import data.sobjectfields.ProductFields;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsOnEventProductAssessmentPageFeature;
import domain.web.featuresimpl.chromium.*;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import data.enums.AppUser;
import web.caseintake.CIBaseWebTest;

import java.util.List;
import java.util.Map;

import static data.enums.Color.GRAY;
import static data.enums.Color.RED;

@Listeners(utils.TestListener.class)
public class ELEM_113033_VerifyDrugAndEPAAreComparedWithNewMatchingCriteriaFieldsAndMergeIsSuccessfulDrugAndEPAMatching extends CIBaseWebTest {

    private String studyProtocolId;
    private String studyArmName;
    private ProductComponentModel studyProductModelForCase;

    private ProductComponentModel studyProductModelForIntake;

    private ProductComponentModel product1ModelForCase;

    private ProductComponentModel product1ModelForIntake;

    private ProductComponentModel product2Model;

    private ProductComponentModel product3ModelForCase;

    private ProductComponentModel product3ModelForIntake;

    private String eventAsReportedForFailedEncoding;
    private String eventAsReportedForSuccessfulEncoding;
    private String eventNameForSuccessfulEncoding;

    Map<Integer, Color> ccExpectedProductsFooterColors;
    String product1CCName;
    String product1SummaryReportSectionName;
    List<String> product1CCExpectedFields;
    List<String> product1SummaryReportExpectedFields;

    Map<Integer, Color> ccExpectedEPAsFooterColors;
    String epaCCName;
    String epaSummaryReportName;
    List<String> epa1CCExpectedFields;

    List<String> epa2SummaryReportExpectedFields;

    Map<Integer, Color> ccExpectedEventsFooterColors;

    Map<String, List<String>> togglesToSelectForProducts;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_120265_120269_CI() {
        studyProtocolId = "PdM UAT 002";
        studyArmName = "Undefined Study Arm";
        studyProductModelForCase = ProductComponentModel.builder()
                .productNameAsReported("PdM UAT INV Clinical Drug 1")
                .studyProductName("PdM UAT INV Clinical Drug 1 (Injection (PFT), 50 mg)")
                .build();

        studyProductModelForIntake = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.PDM_UAT_INV_CLINICAL_DRUG_1)
                .studyProductName("PdM UAT INV Clinical Drug 1 (Injection (PFT), 50 mg)")
                .otcProduct(true)
                .build();

        product1ModelForCase = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US)
                .build();

        product1ModelForIntake = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US)
                .compoundedProduct(true)
                .productName(ProductEncodingTerms.WONDER_DRUG_US)
                .formulation("Tablet")
                .concentration("75.000")
                .concentrationUnit("mg")
                .licenseCodeType("PMA")
                .licenseNumber("PMA-692")
                .licenseCountry(CountrySnowflake.US.getLabelLocalized())
                .build();

        product2Model = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH)
                .formulation("")
                .build();

        product3ModelForCase = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.BLANK_TERM)
                .formulation("Aerosol")
                .concentration("10")
                .concentrationUnit("%")
                .build();

        product3ModelForIntake = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.BLANK_TERM)
                .genericProduct(true)
                .formulation("Aerosol")
                .concentration("10")
                .concentrationUnit("%")
                .build();

        eventAsReportedForFailedEncoding = "ABC";
        eventAsReportedForSuccessfulEncoding = "Fever";
        eventNameForSuccessfulEncoding = "Pyrexia";

        ccExpectedProductsFooterColors = Map.of(1, RED, 2, GRAY, 3, RED, 4, RED);
        product1CCName = "Product #1";
        product1SummaryReportSectionName = "Product Information #1";
        product1CCExpectedFields = List.of(ProductFields.PRODUCT_NAME_EN.getLabel(),
                ProductFields.FORMULATION.getLabel(),
                ProductFields.CONCENTRATION.getLabel(),
                ProductFields.CONCENTRATION_UNIT_ID.getLabel(),
                ProductFields.LICENSE_NUMBER_TYPE.getLabel(),
                ProductFields.LICENSE_NUMBER.getLabel(),
                UIStrings.LICENSE_COUNTRY);
        product1SummaryReportExpectedFields = List.of(ProductFields.PRODUCT_NAME_EN.getLabel(),
                ProductFields.FORMULATION.getLabel(),
                ProductFields.CONCENTRATION.getLabel(),
                ProductFields.CONCENTRATION_UNIT_ID.getLabel(),
                ProductFields.LICENSE_NUMBER_TYPE.getLabel(),
                ProductFields.LICENSE_NUMBER.getLabel(),
                UIStrings.LICENSE_COUNTRY);

        ccExpectedEPAsFooterColors = Map.of(1, GRAY, 2, GRAY, 3, GRAY, 4, GRAY, 5, GRAY, 6, GRAY);
        epaCCName = "Event - Product Assessment #5";
        epaSummaryReportName = "Event-Product Assessment #5";
        List<String> epa1CCExpectedFields = List.of(ProductFields.PRODUCT_NAME_EN.getLabel(),
                ProductFields.PRODUCT_NAME_EN.getLabel(),
                ProductFields.FORMULATION.getLabel(),
                ProductFields.CONCENTRATION.getLabel(),
                ProductFields.CONCENTRATION_UNIT_ID.getLabel(),
                ProductFields.LICENSE_NUMBER_TYPE.getLabel(),
                ProductFields.LICENSE_NUMBER.getLabel(),
                UIStrings.LICENSE_COUNTRY,
                CSRReactionFields.REPORTED_TERM_TRANSLATED_EN.getLabel(),
                UIStrings.EVENT_MED_DRA_LLT);

        epa2SummaryReportExpectedFields = List.of(ProductFields.PRODUCT_NAME_EN.getLabel(),
                ProductFields.PRODUCT_NAME_EN.getLabel(),
                ProductFields.FORMULATION.getLabel(),
                ProductFields.CONCENTRATION.getLabel(),
                ProductFields.CONCENTRATION_UNIT_ID.getLabel(),
                ProductFields.LICENSE_NUMBER_TYPE.getLabel(),
                ProductFields.LICENSE_NUMBER.getLabel(),
                UIStrings.LICENSE_COUNTRY,
                CSRReactionFields.REPORTED_TERM_TRANSLATED_EN.getLabel(),
                UIStrings.EVENT_MED_DRA_LLT);

        ccExpectedEventsFooterColors = Map.of(1, GRAY, 2, GRAY);

        togglesToSelectForProducts = Map.of(
                "Product #1", List.of(ProductFields.COMPOUNDED_PRODUCT.getLabel()),
                "Product #3", List.of(ProductFields.GENERIC_PRODUCT.getLabel()),
                "Product #4", List.of(ProductFields.OTC_PRODUCT.getLabel())
        );

    }

    @TmsLinks({@TmsLink("ELEM-113033")})
    @Test(description = "[U] | FCCM | Full IVP - True | Active Case | Drug | EPA | " +
            "Verify Drug and EPA are compared with new matching criteria fields and merge is successful (Matching Drug and EPA)",
            groups = {"ELEM-113033"})
    public void verifyDrugAndEPAAreComparedWithNewMatchingCriteriaFieldsAndMergeIsSuccessfulDrugAndEPAMatching() {
        add(new CreateBasicIntakeFeature())
                .add(new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(product1ModelForCase))
                .add(new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(product2Model))
                .add(new EditProductAndSaveFeature(product2Model))
                .add(new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(product3ModelForCase))
                .add(new EncodeStudyAndSaveFeature(studyProtocolId, studyArmName, studyProductModelForCase.getStudyProductName()))
                .add(new AddEventAndSaveFeature(eventAsReportedForFailedEncoding))
                .add(new EncodeEventAndSaveFeature(eventAsReportedForSuccessfulEncoding))
                .add(new CreateCaseFromIntakeWithProceedAnywayFeature())
                .add(new CreateBasicIntakeFeature())
                .add(new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(product1ModelForIntake))
                .add(new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(product2Model))
                .add(new EditProductAndSaveFeature(product2Model))
                .add(new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(product3ModelForIntake))
                .add(new EncodeStudyAndSaveFeature(studyProtocolId, studyArmName, studyProductModelForIntake.getStudyProductName()))
                .add(new EditProductAndSaveFeature(studyProductModelForIntake))
                .add(new AddEventAndSaveFeature(eventAsReportedForFailedEncoding))
                .add(new EncodeEventAndSaveFeature(eventAsReportedForSuccessfulEncoding))
                .trigger();

        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(TestContext.getCaseNumber()))
                .add(new VerifyFooterRowsColorsFeature(Section.PRODUCT, ccExpectedProductsFooterColors))
                .add(new VerifyIfFieldsLabelsAreDisplayedFeature(Section.PRODUCT, product1CCName, product1CCExpectedFields))
                .add(new VerifyFooterRowsColorsFeature(Section.EVENT_PRODUCT_ASSESSMENT, ccExpectedEPAsFooterColors))
                .add(new VerifyIfFieldsLabelsAreDisplayedFeature(Section.EVENT_PRODUCT_ASSESSMENT, epaCCName, epa1CCExpectedFields))
                .add(new VerifyFooterRowsColorsFeature(Section.EVENT, ccExpectedEventsFooterColors))
                .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED))
                .add(new WaitUntilFollowUpCreatedFeature(TestContext.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new ChangeCaseOwnerFeature(TestContext.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(TestContext.getCaseId()))
                .add(new ClickOnFollowUpReceivedNotificationFeature())
                .add(new OpenCaseComparisonFeature())
                .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                .add(new SelectTogglesForProductsFeature(togglesToSelectForProducts))
                .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                .add(new VerifyProductAllFieldsFeature(List.of(product1ModelForIntake)))
                .add(new VerifyProductAllFieldsOnEventProductAssessmentPageFeature(eventNameForSuccessfulEncoding, product1ModelForIntake))
                .add(new VerifyFollowUpCreatedNotificationFeature())
                .add(new ClickOnDocumentNameAndSwitchToSecondTabFeature())
                .add(new VerifyThatFieldsUnderSectionOfSummaryReportArePresentFeature(product1SummaryReportSectionName, product1SummaryReportExpectedFields))
                .add(new VerifyThatFieldsUnderSectionOfSummaryReportArePresentFeature(epaSummaryReportName, epa2SummaryReportExpectedFields))
                .trigger();
    }

}
