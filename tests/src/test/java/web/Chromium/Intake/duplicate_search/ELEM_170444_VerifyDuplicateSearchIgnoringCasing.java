package web.Chromium.Intake.duplicate_search;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.duplicatesearch.VerifyCaseNumberPresentInSearchResultsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_170444_VerifyDuplicateSearchIgnoringCasing extends NoLoginWebTest {

    private String intakeId;
    private String caseNumber;
    private String caseNumberUpperCase;
    private String caseNumberLowerCase;
    private String caseNumberMixedCase;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_170444() {
        intakeId = String.valueOf(TestData.csvMap.get("ELEM-170444-INTAKE01").getINTAKE_ID().get(0));
        caseNumber = String.valueOf(TestData.csvMap.get("ELEM-170444-CASE01").getCSR_NUMBER().get(0));
        caseNumberUpperCase = caseNumber.toUpperCase();
        caseNumberLowerCase = caseNumber.toLowerCase();
        caseNumberMixedCase = caseNumber.substring(0, 24).toLowerCase() + caseNumber.substring(24).toUpperCase();
    }

    @TmsLinks({@TmsLink("ELEM-170444")})
    @Description("Full IVP - True | Duplicate Search | Verify Case number should appear in search result grid irrespective of casing (uppercase/lowercase)")
    @Test(groups = {"ELEM-170444", "Sanity", "English", "V9", "Chromium"})
    public void ELEM_170444_VerifyDuplicateSearchIgnoringCasing() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeId)).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new ClickOnSimpleSearchCheckboxAndClearAllButton()).trigger();
        add(new FillCaseNumberOnDuplicateSearchFeature(caseNumberUpperCase)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseNumberPresentInSearchResultsFeature(caseNumber)).trigger();
        add(new FillCaseNumberOnDuplicateSearchFeature(caseNumberLowerCase)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseNumberPresentInSearchResultsFeature(caseNumber)).trigger();
        add(new FillCaseNumberOnDuplicateSearchFeature(caseNumberMixedCase)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseNumberPresentInSearchResultsFeature(caseNumber)).trigger();
    }
}