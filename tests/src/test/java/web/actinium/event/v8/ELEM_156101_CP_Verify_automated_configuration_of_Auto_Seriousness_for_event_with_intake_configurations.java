package web.actinium.event.v8;

import data.enums.AppUser;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.CaseModel;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.event.EncodeEventAndSaveFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyEventAllFieldsFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

@Listeners(utils.TestListener.class)
public class ELEM_156101_CP_Verify_automated_configuration_of_Auto_Seriousness_for_event_with_intake_configurations extends NoLoginWebTest {

    private CaseComponentModel
    caseModel_1, caseModel_2, caseModel_3;

    private String event = EventEncodingTerms.COLITIS_EROSIVE;
    private EventComponentModel eventModel_NonSerious, eventModel_Serious;


    @BeforeClass(alwaysRun = true)
    public void beforeClass() {

        caseModel_1 = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL_COMPANY)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        caseModel_2 = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();



        caseModel_3 = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .caseType(CaseTypeSnowflake.UNSOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();


        eventModel_NonSerious = EventComponentModel.builder()
                .eventAsReported(event)
                .alwaysSerious(false)
                .medicallySignificantBoolean(false)
                .build();


        eventModel_Serious = EventComponentModel.builder()
                .eventAsReported(event)
                .alwaysSerious(true)
                .medicallySignificantBoolean(true)
                .build();


    }


    @TmsLinks({@TmsLink("ELEM-156101")})
    @Test(description = "V8 | CP | Verify automated configuration of Auto-Seriousness when an event is manually encoded and for all intake configurations",
            groups = {"ELEM-156101", "Actinium_Formal", "V8", "Actinium","Formal"})
    public void ELEM_1156101_CP_Verify_AESI_Event_Functionality_Calculation_AESI_Event_Override_Justification() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel_1)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EncodeEventAndSaveFeature(event)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_NonSerious))).trigger();

        add(new CreateCaseFeature(caseModel_2)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EncodeEventAndSaveFeature(event)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_Serious))).trigger();

        add(new CreateCaseFeature(caseModel_3)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EncodeEventAndSaveFeature(event)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_Serious))).trigger();

    }

}
