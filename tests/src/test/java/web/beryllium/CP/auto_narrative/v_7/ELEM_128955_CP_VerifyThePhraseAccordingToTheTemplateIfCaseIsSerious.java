package web.beryllium.CP.auto_narrative.v_7;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.caseintake.case_narrative.ReplaceNarrativeAndVerifyIfItContainsPhrase;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.DateUtil;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ELEM_128955_CP_VerifyThePhraseAccordingToTheTemplateIfCaseIsSerious extends NoLoginWebTest {

    private final String crdLrdMrdDateUI = "03-SEP-2023";
    private final LocalDate crdLrdMrdDate = DateUtil.convertInputDateToLocalDate(crdLrdMrdDateUI);


    private final EventComponentModel eventModel = EventComponentModel.builder()
            .eventAsReported("Heat therapy")
            .medDraRefId("SYN_47511")
            .startDateDate(LocalDateTime.now().minusDays(7))
            .endDateDate(LocalDateTime.now().minusDays(6))
            .outcome(EventOutcomeSnowflake.FATAL)
            .hospitalization(true)
            .death(true).build();
    ProductComponentModel productModel = ProductComponentModel.builder()
            .marketAuthorizationHolder("Drugs R Us (France)")
            .companyDrugCode("IVP-001")
            .concentrationUnit("mg")
            .concentration("75.0")
            .continuing(false)
            .drugAuthorizationCountry(CountrySnowflake.US.getLabelLocalized())
            .countryWhereDrugWasObtained(CountrySnowflake.US.getLabelLocalized())
            .dictionaryName("CPD")
            .drugType("S")
            .formulation("Tablet")
            .genericName("IVP Generic 1")
            .licenseCountry(CountrySnowflake.US.getLabelLocalized())
            .licenseName("FDA-111111-US")
            .licenseNumberType("preANDA")
            .licenseNumber("PANDA-1234")
            .licenseType("Marketed Drug")
            .manufacturer("Drugs R Us (UK)")
            .productCategory("DRUG")
            .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT)
            .productIndicator(ProductIndicatorSnowflake.DRUG)
            .productNameAsReported("Wonder Drug - US")
            .productName("Wonder Drug - US").build();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_128178_CP() {

        executeBeforeClass(this.getClass(),
                () -> {
                    CaseIntakePageFactory.getWrappedLoginPage()
                            .performLoginAndSwitchApp(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING);

                    APIPageFactory.getAPIInsert()
                            .createCase(AppUser.CASE_PROCESSING_SUPERVISOR, crdLrdMrdDate, CountrySnowflake.US, UIStrings.SOLICITED, UIStrings.CLINICAL_TRIAL, UIStrings.CT_SPON);

                    APIPageFactory.getAPIInsert()
                            .createEventForCase(TestContext.getCaseId(), eventModel)
                            .createProductForCase(TestContext.getCaseId(), productModel);

                    APIPageFactory.getAPIUpdate()
                            .changeCaseOwner(TestContext.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)
                            .changeEventProductAssessmentCausality(TestContext.getCaseId(), productModel.getProductName(), eventModel.getEventAsReported(), CaseCausalitySnowflake.POSSIBLE.getValueKey(), CaseCausalitySnowflake.CERTAIN.getValueKey(), CaseCausalitySnowflake.CERTAIN.getValueKey(), CaseCausalitySnowflake.CERTAIN.getValueKey());

                });
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod_ELEM_128178_CP() {
        executeBeforeMethod(() -> {
            CaseIntakePageFactory.getWrappedGlobalHeader()
                    .closeAllTabs()
                    .navigateToCaseByIdAndAssignToSelf(TestContext.getCaseId());
        });
    }

    @TmsLinks({@TmsLink("ELEM-128955")})
    @Test(groups = {"Beryllium", "ELEM-128955", "Regression", "English", "V7"},
            description = "CP || Clinical Template | Narrative and Case Comment -> Case Assessment -> Verify the phrase according to the template if case is serious")
    public void ELEM128955_CP() {
        add(new ReplaceNarrativeAndVerifyIfItContainsPhrase(
                "",
                UIStrings.STUDY_NARRATIVE,
                "The reporter considered " + eventModel.getEventAsReported() + " to be possibly related to " + productModel.getProductName() + "." + System.lineSeparator() + System.lineSeparator()
                        + "The company considered " + eventModel.getEventAsReported() + " to be certainly related to " + productModel.getProductName() + "." + System.lineSeparator() + System.lineSeparator()
                        + "The case was deemed as serious due to the listed seriousness criteria: resulting in death and hospitalization."
        )).trigger();
    }

}

