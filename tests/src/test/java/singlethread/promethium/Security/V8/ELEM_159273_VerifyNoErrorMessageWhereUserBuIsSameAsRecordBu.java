package singlethread.promethium.Security.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.BusinessUnit;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCaseFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCaseFieldsInWorklistFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCaseIsOpenFeature;
import domain.web.featuresimpl.caseprocessing.VerifyIfCaseIsPresentInAllCasesWorklistFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.utilitybar.SwitchBusinessUnitFeature;
import domain.web.featuresimpl.utilitybar.VerifySelectedBusinessUnitFeature;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class ELEM_159273_VerifyNoErrorMessageWhereUserBuIsSameAsRecordBu extends NoLoginWebTest {

    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159273_CP() {
        executeBeforeClass(this.getClass(), () -> {
            APIPageFactory.getAPIUpdate().changeBusinessUnit(AppUser.ALL_BU_FULL_IVP_USER, BusinessUnit.BU_US_GBL);

            caseModel = CaseComponentModel.builder()
                    .caseOwner(AppUser.ALL_BU_FULL_IVP_USER)
                    .countryOfIncidence(CountrySnowflake.FR)
                    .caseType(CaseTypeSnowflake.SOLICITED)
                    .businessUnit(BusinessUnit.BU_EU_GBL)
                    .build();
        });
    }


    @TmsLinks({@TmsLink("ELEM-159273")})
    @Description("Security | Foreign BU | CP | Verify no error message where User BU is same as Record BU.")
    @Test(groups = {"ELEM-159273", "SanityV8", "V8", "Promethium"})
    public void VerifyNoErrorMessageWhereUserBuIsSameAsRecordBu() {
        add(new LoginAndSwitchApp_Impl(AppUser.ALL_BU_FULL_IVP_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new VerifySelectedBusinessUnitFeature(BusinessUnit.BU_US_GBL)).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_EU_GBL)).trigger();
        add(new VerifyIfCaseIsPresentInAllCasesWorklistFeature(caseModel.getCaseNumber(), true)).trigger();
        add(new VerifyCaseFieldsInWorklistFeature(
                CaseComponentModel.builder()
                        .caseOwner(caseModel.getCaseOwner())
                        .businessUnit(BusinessUnit.BU_EU_GBL)
                        .caseNumber(caseModel.getCaseNumber())
                        .build())).trigger();
        add(new NavigateToCaseFeature(caseModel.getCaseId())).trigger();
        add(new VerifyCaseIsOpenFeature(caseModel.getCaseNumber())).trigger();
    }

    @AfterMethod(alwaysRun = true)
    public void afterClass_ELEM_159273_CP() {
        APIPageFactory.getAPIUpdate().changeBusinessUnit(AppUser.ALL_BU_FULL_IVP_USER, BusinessUnit.BU_US_GBL);
    }
}
