package web.actinium.nullflavor.v9;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.v9.*;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_169326_CP_JP_Verify_NF_Toggle_button_Event_Hospitalization_UI extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169326_CP() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.JP)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.UNSOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.JP_GBL_BU)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-169326")})
    @Test(description = "CP | Event | Hospitalization | Verify \"null flavor\" toggle button on the UI",
            groups = {"ELEM-169326", "Actinium_Formal", "Actinium_v9"})
    public void ELEM_169326_Verify_NF_Toggle_button_UI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ELEM_169264_CI_Verify_NF_Toggle_button_Event_Hospitalization_UI_Impl()).trigger();
    }
}
