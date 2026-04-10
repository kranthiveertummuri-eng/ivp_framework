package web.Chromium.Intake.dcde.ELEM_160085;

import data.constans.UIStrings;
import data.dto.CaseErrorWarningDto;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.Status;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCountryOfIncidenceRuleFeature;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import static data.enums.caseintake.CaseErrors.COUNTRY_OF_INCIDENCE_IS_MISSING;
import static data.enums.caseintake.StorageFileName.PVI_CT_ALGO_CASE_COI_MISSING;
import static data.enums.casesubmission.reportscheduler.Country.UNITED_STATES;
import static data.picklists.CountrySnowflake.US;
import static helpers.EnvironmentHelper.ENV;

public class ELEM_160085_VerifyCaseNotAutoCreatedWhenCOIIsMissing extends NoLoginWebTest {

    private E2bDto intake;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_160085_VerifyCaseNotAutoCreatedWhenCOIIsMissing() {
        intake = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName(PVI_CT_ALGO_CASE_COI_MISSING.getName())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-160085")})
    @Test(groups = {"ELEM-160085", "English", "Regression", "Formal", "V8"},
            description = "CI | DCDE | Verify Case is not auto created when COI is missing.")
    public void ELEM_160085_VerifyCaseNotAutoCreatedWhenCOIIsMissing() {
        add(new LoginAndSendE2B_Impl(intake, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake.getInboxId())).trigger();
        InboxComponentModel intake = getUpdatedIntakeModel();
        add(new VerifyCaseNumberNotDisplayedFeature()).trigger();
        add(new VerifyIntakeStatus(Status.IN_PROGRESS.getName())).trigger();
        add(new VerifyCountryOfIncidenceRuleFeature(intake, getCaseErrorModel(), getCaseOverviewModel(), true)).trigger();
        add(new SetCountryOfIncidenceOnIntakeFeature(UNITED_STATES.getCountry())).trigger();
        add(new VerifyCountryOfIncidenceRuleFeature(intake, getCaseErrorModel(), getCaseOverviewModel(), false)).trigger();
        add(new CreateCaseFromIntakeWithoutProceedAnywayForCIOnlyFeature()).trigger();
        if (ENV.getCIOnly()) {
            add(new VerifyIntakeStatus(Status.PENDING_AS_INITIAL.getName())).trigger();
        } else {
            add(new VerifyCaseNumberDisplayedFeature()).trigger();
            add(new VerifyIntakeStatus(Status.NEW_CASE_CREATED.getName())).trigger();
        }
        add(new VerifyDCDEPanelNotDisplayedFeature()).trigger();
    }

    private CaseComponentModel getCaseOverviewModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(US)
                .build();
    }

    private CaseErrorWarningDto getCaseErrorModel() {
        return CaseErrorWarningDto.builder()
                .section(UIStrings.CASE)
                .message(COUNTRY_OF_INCIDENCE_IS_MISSING.getName())
                .build();
    }
}