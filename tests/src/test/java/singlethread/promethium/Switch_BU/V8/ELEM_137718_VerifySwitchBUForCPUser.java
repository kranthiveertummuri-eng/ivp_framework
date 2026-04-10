package singlethread.promethium.Switch_BU.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.picklists.BusinessUnit;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.utilitybar.SwitchBusinessUnitFeature;
import domain.web.featuresimpl.utilitybar.VerifyBusinessUnitSwitchComponentCPImpl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;

@Listeners(utils.TestListener.class)
public class ELEM_137718_VerifySwitchBUForCPUser extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-137718")})
    @Test(groups = {"ELEM-137718", "Smoke", "V8", "Cadmium"}, description = "Security | CP | " +
            "Verify \"Switch Business Unit\" Utility Bar availability and functionality for CP Supervisor User.")
    public void verifySwitchBUForCPUser() {
        List<BusinessUnit> availableBUs = List.of(BusinessUnit.BU_NS_CASES, BusinessUnit.BU_ONCOLOGY, BusinessUnit.BU_SAFETY_REVIEW);
        add(new LoginAndSwitchApp_Impl(AppUser.MULTIBU_CP_SUPER_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_NS_CASES)).trigger();
        add(new VerifyBusinessUnitSwitchComponentCPImpl(BusinessUnit.BU_NS_CASES, BusinessUnit.BU_ONCOLOGY, availableBUs)).trigger();
        add(new VerifyBusinessUnitSwitchComponentCPImpl(BusinessUnit.BU_NS_CASES, BusinessUnit.BU_SAFETY_REVIEW, availableBUs)).trigger();
    }

    @AfterMethod(alwaysRun = true)
    public void switchToDefault() {
        //switching back to default BU
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_NS_CASES)).trigger();
    }
}
