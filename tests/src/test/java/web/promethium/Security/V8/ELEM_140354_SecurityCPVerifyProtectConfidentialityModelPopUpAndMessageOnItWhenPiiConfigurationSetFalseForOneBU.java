package web.promethium.Security.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseprocessing.GenerateCaseBulkPrintAndVerifyProtectConfidentialityCheckboxFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_140354_SecurityCPVerifyProtectConfidentialityModelPopUpAndMessageOnItWhenPiiConfigurationSetFalseForOneBU extends NoLoginWebTest {

    private final String caseNumberPrefix = "PRO140354";

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_140354() {
        // Verify that Cases are present
        TestData.csvMap.get("ELEM-140354-CASE01").getCSR_NUMBER().get(0);
        TestData.csvMap.get("ELEM-140354-CASE02").getCSR_NUMBER().get(0);
        TestData.csvMap.get("ELEM-140354-CASE03").getCSR_NUMBER().get(0);
    }

    @TmsLinks({@TmsLink("ELEM-140354")})
    @Description("Security | Case Processing | Verify \"Protect Confidentiality\" model pop-up and message on it when PII configuration set FALSE for one BU out of multiple BU assignment from element setup & all records belongs to same BU")
    @Test(groups = {"ELEM-140354", "Sanity", "V8", "Promethium"})
    public void ELEM_140354_SecurityCPVerifyProtectConfidentialityModelPopUpAndMessageOnItWhenPiiConfigurationSetFalseForOneBU() {
        add(new LoginAndSwitchApp_Impl(AppUser.MULTIBU_CP_SUPER_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new GenerateCaseBulkPrintAndVerifyProtectConfidentialityCheckboxFeature(caseNumberPrefix, 3)).trigger();
    }

}
