package web.beryllium.CI.queryletter;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInboxAndAssignToSelfFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import domain.web.featuresimpl.whole_test.beryllium.query_letter.ELEM146787_146153_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.SneakyThrows;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class ELEM_146787_CI_VerifyTheSystemNotifiesThatTheMessageWasSentSuccessfully extends NoLoginWebTest {
    private E2bDto e2bDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_146787_CI() {
        e2bDto = E2bDto.builder()
                .e2bType(E2bType.R2)
                .xmlName("ELEM-147080_E2B R2-1")
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-146787")})
    @SneakyThrows
    @Test(groups = {"Beryllium", "ELEM-146787", "English", "Formal", "Sanity", "Smoke", "V7.2"},
            alwaysRun = true, description = "CI - Inbox | Query Letter | Errors and validation messages | Verify the system notifies that the message was sent successfully")
    public void ELEM146787_CI() {
        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(e2bDto.getInboxId())).trigger();
        add(new ELEM146787_146153_Impl())
                .trigger();
    }


}
