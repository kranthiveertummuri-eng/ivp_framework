package web.beryllium.CI.study.v_8;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.study.ELEM_124682_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

@Log
public class ELEM_124682_CI_E2B_R3_StudyMatchFoundNonBlindedProductConcomitantProductCombinationProvidedVerifyTheEncodingForTheGivenGrids extends NoLoginWebTest {

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName("R3_ELEM--124682")
            .build();

    @TmsLinks({@TmsLink("ELEM-124682")})
    @Test(groups = {"Beryllium", "ELEM-124682", "Regression", "English", "V8"},
            alwaysRun = true, description = "V8 | CI | Study Browser - Auto-encoding | E2B R3 | Study match found + Non-Blinded Product + Concomitant Product combination provided -> Verify the encoding for the given grids")
    public void ELEM124682_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new ELEM_124682_Impl()).trigger();
    }
}

