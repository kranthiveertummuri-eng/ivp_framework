package web.beryllium.CP.query_letter;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.picklists.*;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.query_letter.ELEM146787_146153_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.SneakyThrows;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_146153_CP_VerifyTheSystemNotifiesThatTheMessageWasSentSuccessfully extends NoLoginWebTest {
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_146153_CP() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-146153")})
    @SneakyThrows
    @Test(groups = {"Beryllium", "ELEM-146153", "English", "Formal", "Sanity", "Smoke", "V7.2"},
            alwaysRun = true, description = "CP | Query Letter | Errors and validation messages | Verify the system notifies that the message was sent successfully")
    public void ELEM146153_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ELEM146787_146153_Impl())
                .trigger();
    }

}
