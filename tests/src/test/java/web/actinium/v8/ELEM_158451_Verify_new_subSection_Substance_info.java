package web.actinium.v8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM_158451_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.List;

@Listeners(utils.TestListener.class)
public class ELEM_158451_Verify_new_subSection_Substance_info extends NoLoginWebTest {

    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158451_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
    }



    @TmsLinks({@TmsLink("ELEM-158451")})
    @Test(groups = {"Actinium_Sanity", "Actinium_Formal", "Actinium_v8"},
            alwaysRun = true, description = "CP | Verify new sub-sections - Substance information added on Vaccine CSR form")
    public void ELEM_158451_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
       add(new ELEM_158451_Impl(
                "WNDG002V",
                "WNDG002V Run-In",
                "MMR-467892 (Injection (PFT) )",
                "MMR Vaccine",
                "Bababadalgharaghtakamminarronnkonnbronntonnerronntuonnthunntrovarrhounawnsdfdfghjertgyhjkmn100letter",
                "1234567890"
                )).trigger();

    }
}
