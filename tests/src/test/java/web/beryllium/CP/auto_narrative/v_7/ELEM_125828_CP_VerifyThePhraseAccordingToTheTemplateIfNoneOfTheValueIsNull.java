package web.beryllium.CP.auto_narrative.v_7;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.picklists.*;
import data.models.caseintake.CaseComponentModel;
import db.objects.RefMedDraSynMappingSnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateEventForCaseFeature;
import domain.web.featuresimpl.api.CreateEventHospitalizationForCaseAndEventFeatures;
import domain.web.featuresimpl.caseintake.case_narrative.ReplaceNarrativeAndVerifyIfItContainsPhrase;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.EventHospitalizationComponentModel;
import data.models.caseintake.EventComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.DateUtil;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDateTime;

public class ELEM_125828_CP_VerifyThePhraseAccordingToTheTemplateIfNoneOfTheValueIsNull extends NoLoginWebTest {
    private String narrativeTemplate;
    private String event1InitialPhrase;
    private String event1HospitalizedPhrase;
    private String event2InitialPhrase;
    private String event2HospitalizedPhrase;
    private String caseNarrativePhraseStep1;
    private String caseNarrativePhraseStep6;
    private String caseNarrativePhraseStep9;
    private CaseComponentModel caseModel;
    private EventComponentModel eventModel1;
    private EventHospitalizationComponentModel eventHospitalizationModel1;
    private EventComponentModel eventModel2;
    private EventHospitalizationComponentModel eventHospitalizationModel2;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_125828_CI() {
        narrativeTemplate = NarrativeTemplateSnowflake.SPONTANEOUS_NARRATIVE.getLabelLocalized();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        eventModel1 = EventComponentModel.builder()
                .eventAsReported(RefMedDraSynMappingSnowflake.SYN_28310.getEvent().getSynonymDescription())
                .medDraPT(RefMedDraSynMappingSnowflake.SYN_28310.getEvent().getJsonDataPtNameLocalized())
                .medDraRefId(RefMedDraSynMappingSnowflake.SYN_28310.getEvent().getSynonymId())
                .startDateDate(LocalDateTime.now().minusDays(2))
                .endDateDate(LocalDateTime.now().minusDays(1))
                .lifeThreatening(true)
                .outcome(EventOutcomeSnowflake.STABILIZED)
                .hospitalization(true)
                .build();
        eventHospitalizationModel1 = EventHospitalizationComponentModel.builder()
                .startDate(LocalDateTime.now().minusWeeks(2))
                .endDate(LocalDateTime.now().minusWeeks(1)).build();

        eventModel2 = EventComponentModel.builder()
                .eventAsReported(RefMedDraSynMappingSnowflake.SYN_47511.getEvent().getSynonymDescription())
                .medDraPT(RefMedDraSynMappingSnowflake.SYN_47511.getEvent().getJsonDataPtNameLocalized())
                .medDraRefId(RefMedDraSynMappingSnowflake.SYN_47511.getEvent().getSynonymId())
                .startDateDate(LocalDateTime.now().minusDays(7))
                .endDateDate(LocalDateTime.now().minusDays(6))
                .medicallySignificant(true)
                .hospitalization(true)
                .outcome(EventOutcomeSnowflake.STABILIZED).build();

        eventHospitalizationModel2 = EventHospitalizationComponentModel.builder()
                .startDate(LocalDateTime.now().minusWeeks(5))
                .endDate(LocalDateTime.now().minusWeeks(4)).build();

        event1InitialPhrase = "On " + DateUtil.convertLocalDateTimeToStringFullDateTime(eventModel1.getStartDateDate(), true) + ", the patient experienced " + eventModel1.getMedDraPT() + " (described as " + eventModel1.getEventAsReported() + ")";
        event1HospitalizedPhrase = "The patient was hospitalized on " + DateUtil.convertLocalDateTimeToStringFullDateTime(eventHospitalizationModel1.getStartDate(), true) + " to " + DateUtil.convertLocalDateTimeToStringFullDateTime(eventHospitalizationModel1.getEndDate(), true) + " due to " + eventModel1.getMedDraPT();

        event2InitialPhrase = "On " + DateUtil.convertLocalDateTimeToStringFullDateTime(eventModel2.getStartDateDate(), true) + ", the patient experienced " + eventModel2.getMedDraPT() + " (described as " + eventModel2.getEventAsReported() + ")";
        event2HospitalizedPhrase = "on " + DateUtil.convertLocalDateTimeToStringFullDateTime(eventHospitalizationModel2.getStartDate(), true) + " to " + DateUtil.convertLocalDateTimeToStringFullDateTime(eventHospitalizationModel2.getEndDate(), true) + " due to " + eventModel2.getMedDraPT();

        caseNarrativePhraseStep1 = event1InitialPhrase;
        caseNarrativePhraseStep6 = caseNarrativePhraseStep1 + "." + System.lineSeparator() + System.lineSeparator() + event1HospitalizedPhrase;
        caseNarrativePhraseStep9 = event1InitialPhrase + " and " + event2InitialPhrase + "." + System.lineSeparator() + System.lineSeparator() + event1HospitalizedPhrase + " and " + event2HospitalizedPhrase;

    }

    @TmsLinks({@TmsLink("ELEM-125828")})
    @Test(groups = {"Beryllium", "ELEM-125828", "Formal", "Sanity", "English", "V7"},
            description = "CP || Spontaneous Template ||Narrative and Case Comment > Event Information > Verify the phrase according to the template if none of the value is null")
    public void ELEM_125828_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new CreateEventForCaseFeature(TestContext.getCaseId(), eventModel1)).trigger();
        add(new ReplaceNarrativeAndVerifyIfItContainsPhrase("", narrativeTemplate, caseNarrativePhraseStep1)).trigger();
        add(new CreateEventHospitalizationForCaseAndEventFeatures(TestContext.getCaseId(), TestContext.getEventId(), eventHospitalizationModel1)).trigger();
        add(new ReplaceNarrativeAndVerifyIfItContainsPhrase("", narrativeTemplate, caseNarrativePhraseStep6)).trigger();
        add(new CreateEventForCaseFeature(TestContext.getCaseId(), eventModel2)).trigger();
        add(new CreateEventHospitalizationForCaseAndEventFeatures(TestContext.getCaseId(), TestContext.getEventId(), eventHospitalizationModel2)).trigger();
        add(new ReplaceNarrativeAndVerifyIfItContainsPhrase("", narrativeTemplate, caseNarrativePhraseStep9)).trigger();

    }

}
