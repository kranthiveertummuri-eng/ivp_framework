package web.beryllium.CP.query_letter.v8;

import com.github.javafaker.Faker;
import data.constans.UIStrings;
import data.dto.QueryLetterWidgetDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.caseintake.QueryLetterComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.event.AddEventDetailsAndSaveFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.patient.EditPatientAndAddDeathDetailsSectionNFValue;
import domain.web.featuresimpl.caseintake.queryletter.SaveQueryLetterAndCloseQueryLetterTabFeature;
import domain.web.featuresimpl.caseintake.queryletter.VerifyQueryLetterDetailsInQlWidgetFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.caseintake.queryletter.VerifyTableColumnNameInEmailBodyOfFirstQueryLetter;
import domain.web.pageobjects.pages.APIPageFactory;
import helpers.DateHelper;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.enums.caseintake.EventEncodingTerms.FEVER;


public class ELEM_158465_CP_VerifyPatientDetailsDateOfDeathAndWasAutopsyPerformed extends NoLoginWebTest {
    private final int queryLetterId = 1;
    private CaseComponentModel caseModel;
    private QueryLetterComponentModel queryLetterModel;
    private QueryLetterWidgetDto queryLetterWidgetDto;
    private PatientComponentModel patientModel;
    private PatientComponentModel patientDeathModel;
    private EventComponentModel eventModel;
    private final String eventAsReported = FEVER;
    List<String> expectedColumnName;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158465_CI() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();

        patientModel = PatientComponentModel.builder()
                .initials("Mr")
                .firstName(Faker.instance().name().firstName())
                .middleName(Faker.instance().name().nameWithMiddle())
                .lastName(Faker.instance().name().lastName())
                .streetAddress(Faker.instance().address().streetAddress())
                .city(Faker.instance().address().city())
                .county(Faker.instance().address().country())
                .stateOrProvince(UIStrings.ALABAMA)
                .country(CountrySnowflake.US)
                .postalCode(Faker.instance().address().zipCode())
                .phoneNumber(Faker.instance().phoneNumber().cellPhone())
                .emailAddress("test@email.com")
                .dateOfBirth(DateHelper.getPastYearDateFormatDMY(20))
                .ageAtOnset(String.valueOf(Faker.instance().number().numberBetween(30,60)))
                .ageAtOnsetUnit(AgeUnit.YEARS.getText())
                .pWeight(String.valueOf(Faker.instance().number().numberBetween(50,80)))
                .weightUnit(CumulativeDoseFirstEventUnit.KG.getValue())
                .ageGroup(UIStrings.ADULT)
                .build();

        eventModel = EventComponentModel.builder()
                .eventAsReported(eventAsReported)
                .outcome(EventOutcomeSnowflake.FATAL)
                .resultsInDeath(true)
                .build();

        patientDeathModel = PatientComponentModel.builder()
                .initials("Mr")
                .dateOfDeathNullFlavor(NF.ASKU.getText())
                .wasAnAutopsyPerformedNullFlavor(NF.ASKU.getText())
                .build();

        expectedColumnName=List.of(UIStrings.PATIENT,UIStrings.DATE_OF_DEATH,UIStrings.WAS_AN_AUTOPSY_PERFORMED);
    }


    @TmsLinks({@TmsLink("ELEM-158465")})
    @Test(groups = {"ELEM-158465", "English", "Formal",  "V8"},
            alwaysRun = true, description = "CP | Query Letter > Email Body | Verify user is able to see the 'Date of Death (NF)' and 'Was an Autopsy Performed'" +
            " populated vertically in the tabular format for patient details if it is missing in the case form")
    public void ELEM158465_QL_CP() {
        queryLetterModel = QueryLetterComponentModel.builder()
                .from(APIPageFactory.getUserQuery().getUserEmail(AppUser.CASE_PROCESSING_SUPERVISOR))
                .build();
        queryLetterWidgetDto = QueryLetterWidgetDto.builder()
                .letterId(queryLetterId)
                .status(QueryLetterStatusSnowflake.DRAFT.getLabelLocalized())
                .build();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new FillPatientComponentFeature(patientModel)).trigger();
        add(new AddEventDetailsAndSaveFeature(eventModel)).trigger();
        add(new EditPatientAndAddDeathDetailsSectionNFValue(patientDeathModel)).trigger();
        add(new SaveQueryLetterAndCloseQueryLetterTabFeature(queryLetterModel)).trigger();
        add(new VerifyQueryLetterDetailsInQlWidgetFeature(queryLetterWidgetDto)).trigger();
        add(new VerifyTableColumnNameInEmailBodyOfFirstQueryLetter(UIStrings.PATIENT,expectedColumnName)).trigger();

    }
}
