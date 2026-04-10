package singlethread.promethium.Switch_BU.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.picklists.BusinessUnit;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.utilitybar.SwitchBusinessUnitFeature;
import domain.web.featuresimpl.utilitybar.VerifyBusinessUnitSwitchComponentCIImpl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;

@Listeners(utils.TestListener.class)
public class ELEM_137600_VerifySwitchBUForGeneralUser extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-137600")})
    @Test(groups = {"ELEM-137600", "Formal", "Sanity", "V8", "Cadmium"}, description = "Security | CI | Verify \"Switch Business Unit\" Utility Bar availability and functionality for CI Ordinary User.")
    public void verifySwitchBUForCIUser() {
        List<BusinessUnit> availableBUs = List.of(BusinessUnit.BU_ONCOLOGY, BusinessUnit.BU_SAFETY_REVIEW);
        add(new LoginAndSwitchApp_Impl(AppUser.MULTI_BU_GEN_EU_GBL_USER, SfAppName.CASE_INTAKE)).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_SAFETY_REVIEW)).trigger();
        add(new VerifyBusinessUnitSwitchComponentCIImpl(BusinessUnit.BU_SAFETY_REVIEW, BusinessUnit.BU_ONCOLOGY, availableBUs)).trigger();
    }


    @AfterMethod(alwaysRun = true)
    public void switchToDefault() {
        //switching back to default BU
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_SAFETY_REVIEW)).trigger();
    }
}
