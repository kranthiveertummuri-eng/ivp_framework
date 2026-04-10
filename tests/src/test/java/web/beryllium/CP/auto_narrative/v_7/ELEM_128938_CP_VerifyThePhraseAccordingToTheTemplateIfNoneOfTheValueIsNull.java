package web.beryllium.CP.auto_narrative.v_7;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.*;
import data.picklists.*;
import db.models.RefMedDraSynMappingModel;
import db.objects.RefMedDraSynMappingSnowflake;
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

public class ELEM_128938_CP_VerifyThePhraseAccordingToTheTemplateIfNoneOfTheValueIsNull extends NoLoginWebTest {
    private final String crdLrdMrdDateUI = "03-SEP-2023";
    private LocalDate crdLrdMrdDate = DateUtil.convertInputDateToLocalDate(crdLrdMrdDateUI);

    private EventComponentModel eventModel;
    private EventHospitalizationComponentModel eventHospitalizationModel;

    ProductComponentModel productModel;

    ProductComponentModel productSecondaryTreatmentModel;
    private RefMedDraSynMappingModel refMedDraSynMappingModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_128178_CP() {
        refMedDraSynMappingModel = RefMedDraSynMappingSnowflake.SYN_28310.getEvent();

        eventModel = EventComponentModel.builder()
//                .eventAsReported("Pyrexia")
                .eventAsReported(refMedDraSynMappingModel.getSynonymDescription())
//                .medDraRefId("SYN_28310")
                .medDraRefId(refMedDraSynMappingModel.getSynonymId())
                .startDateDate(LocalDateTime.now().minusDays(2))
                .endDateDate(LocalDateTime.now().minusDays(1))
                .outcome(EventOutcomeSnowflake.FATAL)
                .hospitalization(true)
                .death(true).build();

        eventHospitalizationModel = EventHospitalizationComponentModel.builder()
                .startDate(LocalDateTime.now().minusWeeks(2))
                .endDate(LocalDateTime.now().minusWeeks(1)).build();

        productModel = ProductComponentModel.builder()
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

        productSecondaryTreatmentModel = ProductComponentModel.builder()
                .marketAuthorizationHolder("Not specified")
                .continuing(false)
                .drugAuthorizationCountry(CountrySnowflake.US.getLabelLocalized())
                .countryWhereDrugWasObtained(CountrySnowflake.US.getLabelLocalized())
                .dictionaryName("WHO")
                .drugType("T")
                .firstDoseDateTime(LocalDateTime.now().minusWeeks(3))
                .genericName("Paracetamol")
                .lastDoseDateTime(LocalDateTime.now().minusWeeks(2))
                .licenseCountry(CountrySnowflake.US.getLabelLocalized())
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT)
                .productIndicator(ProductIndicatorSnowflake.DRUG)
                .productNameAsReported("Panadol")
                .productName("Panadol").build();


        executeBeforeClass(this.getClass(),
                () -> {
            TestContext.setAppUser(AppUser.CASE_PROCESSING_SUPERVISOR);
                    CaseIntakePageFactory.getWrappedLoginPage()
                            .performLoginAndSwitchApp(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING);

                    APIPageFactory.getAPIInsert()
                            .createCase(AppUser.CASE_PROCESSING_SUPERVISOR, crdLrdMrdDate, CountrySnowflake.US, UIStrings.SOLICITED, UIStrings.CLINICAL_TRIAL, UIStrings.CT_SPON);

                    APIPageFactory.getAPIInsert()
                            .createEventForCase(TestContext.getCaseId(), eventModel)
                            .createEventHospitalizationForEvent(TestContext.getCaseId(), TestContext.getEventId(), eventHospitalizationModel)
                    ;

                    APIPageFactory.getAPIUpdate()
                            .changeCaseOwner(TestContext.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)
                    ;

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

    @TmsLinks({@TmsLink("ELEM-128938")})
    @Test(groups = {"Beryllium", "ELEM-128938", "Sanity", "English", "V7"},
            description = "CP || Clinical Template | Narrative and Case Comment > Event Information > Verify the phrase according to the template if none of the value is null")
    public void ELEM128938_CP() {
        add(new ReplaceNarrativeAndVerifyIfItContainsPhrase("",
                UIStrings.STUDY_NARRATIVE,
                "On " + DateUtil.convertLocalDateTimeToStringFullDateTime(eventModel.getStartDateDate(), true) + ", the patient experienced " + eventModel.getEventAsReported() + " (described as " + eventModel.getEventAsReported() + ")." + System.lineSeparator() + System.lineSeparator()
                        + "The patient was hospitalized on " + DateUtil.convertLocalDateTimeToStringFullDateTime(eventHospitalizationModel.getStartDate(), true) + " to " + DateUtil.convertLocalDateTimeToStringFullDateTime(eventHospitalizationModel.getEndDate(), true) + " due to " + eventModel.getEventAsReported() + "."
        )).trigger();
    }
}

