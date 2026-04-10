package web.actinium.nullflavor.v9;

import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.v9.ELEM_169320_CP_Verify_NF_Toggle_button_Reporter_UI_Impl;
import domain.web.featuresimpl.whole_test.actinium.v9.ELEM_169322_JP_CI_Verify_NF_Toggle_button_Reporter_UI_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_169325_CP_JP_Verify_Reporter_NF_Toggle extends NoLoginWebTest{

    private CaseComponentModel caseModel;


    @BeforeClass(alwaysRun = true)
    public void ELEM_169325_CP_JP_Verify_Reporter_NF_Toggle() {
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



    @TmsLinks({@TmsLink("ELEM-169325")})
    @Test(description = "V9 | Japan - CP | Reporter | Verify null flavor toggle button on the UI",
            groups = {"ELEM-169325","Actinium_Formal","Actinium_Japan,v9"})
    public void ELEM_169322_Verify_Reporter_Browser_icon_disabled_upon_NF_Toggle_For_Reporter_Institution_Organization_field() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ELEM_169320_CP_Verify_NF_Toggle_button_Reporter_UI_Impl()).trigger();


    }
}
