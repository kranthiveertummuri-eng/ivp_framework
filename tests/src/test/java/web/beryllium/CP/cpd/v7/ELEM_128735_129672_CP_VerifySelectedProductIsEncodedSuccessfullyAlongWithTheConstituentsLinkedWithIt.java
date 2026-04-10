package web.beryllium.CP.cpd.v7;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM_128735_129672_Impl;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_128735_129672_CP_VerifySelectedProductIsEncodedSuccessfullyAlongWithTheConstituentsLinkedWithIt extends NoLoginWebTest {

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_128735_129672_CP() {
        executeBeforeClass(this.getClass(),
                () -> {
                    CaseIntakePageFactory.getWrappedLoginPage()
                            .performLoginAndSwitchApp(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING);

                    add(new CreateCaseFeature(CaseComponentModel.builder()
                            .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                            .countryOfIncidence(CountrySnowflake.US)
                            .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                            .caseType(CaseTypeSnowflake.SOLICITED)
                            .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                            .businessUnit(BusinessUnit.BU_US_GBL)
                            .build())).trigger();
                });
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod_ELEM_128735_129672_CP() {
        executeBeforeMethod(() -> {
            CaseIntakePageFactory.getWrappedGlobalHeader()
                    .closeAllTabs()
                    .navigateToCaseById(TestContext.getCaseId());
        });
    }

    @TmsLinks({@TmsLink("ELEM-128735"), @TmsLink("ELEM-129672")})
    @Test(groups = {"Beryllium", "ELEM-128735", "ELEM-129672", "Formal", "Sanity", "English", "V7"},
            description = "ELEM-128735 CI/CP | CPD Browser -> Verify Selected Product is encoded successfully along with the constituents linked with it\n" +
                    "ELEM-129672 CI/CP | CPD Browser -> Verify encoded product field values are matching with the values present in Snowflake DB")
    public void ELEM_128735_129672_CP() {
        add(new ELEM_128735_129672_Impl())
                .trigger();
    }

}
