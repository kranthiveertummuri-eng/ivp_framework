package web.actinium.v_7_2;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import domain.web.featuresimpl.whole_test.actinium.ELEM131960_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

@Listeners(utils.TestListener.class)
public class ELEM_131960_Verify_Japan_DVCs_For_Initial_Follow_Up_And_Event_Section extends CIBaseWebTest {


    @TmsLinks({@TmsLink("ELEM-131960")})
    @Test(description = "V7 | JP | Verify Revised DVCs for Patient section",
            groups = {"ELEM-131960", "Smoke", "Japan","Actinium_Sanity,Actinium_Formal"})
    public void ELEM_131960_Verify_Japan_DVCs_For_Initial_Follow_Up_And_Event_Section() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        add(new ELEM131960_Impl()).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);


    }

}
