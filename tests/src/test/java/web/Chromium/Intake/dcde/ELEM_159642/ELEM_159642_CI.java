package web.Chromium.Intake.dcde.ELEM_159642;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import data.picklists.Status;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.chromium.VerifyDCDEPanelNotDisplayedFeature;
import domain.web.featuresimpl.chromium.VerifyIntakeStatus;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import static helpers.EnvironmentHelper.ENV;

public class ELEM_159642_CI extends NoLoginWebTest {

    private E2bDto intake;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159642_CI() {
        intake = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName("PVI_CT_ELEM-159640_INTAKE_4")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159642")})
    @Test(groups = {"ELEM-159642", "English", "Regression", "Formal", "Smoke", "V8"},
            description = "CI | DCDE | Verify that the case get created when there are no duplicates found in the system.")
    public void ELEM_159642_CI() {
        add(new LoginAndSendE2B_Impl(intake, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake.getInboxId())).trigger();
        add(new VerifyDCDEPanelNotDisplayedFeature()).trigger();
        if (ENV.getCIOnly()) {
            add(new VerifyIntakeStatus(Status.PENDING_AS_INITIAL.getName())).trigger();
        } else {
            add(new VerifyIntakeStatus(Status.NEW_CASE_CREATED.getName())).trigger();
        }    }
}
