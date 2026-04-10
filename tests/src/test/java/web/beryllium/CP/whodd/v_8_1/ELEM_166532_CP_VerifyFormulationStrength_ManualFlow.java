package web.beryllium.CP.whodd.v_8_1;

import data.dto.WHODDSearchFieldsDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.ClickNewProductAndOpenWHODDBrowser_Impl;
import domain.web.featuresimpl.caseintake.product.FillWHOSearchFieldsAndClickSearch_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.whodd.ELEM_166532_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_166532_CP_VerifyFormulationStrength_ManualFlow extends NoLoginWebTest {


    private CaseComponentModel caseModel;
    private WHODDSearchFieldsDto whoddSearchFieldsDto;
    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166532_CP() {

        whoddSearchFieldsDto = WHODDSearchFieldsDto.builder()
                .productName("Kwitz")
                .country(CountrySnowflake.IN.getLabelLocalized())
                .formulation("Gum, chewing (NOS)")
                .strengthAndUnit("2 mg")
                .concentration("2")
                .concentrationUnit("mg")
                .build();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();
    }



    @TmsLinks({@TmsLink("ELEM-166532")})
    @Test(groups = {"Beryllium", "ELEM-166532", "English", "V8.1", "Formal"},
            description = "V8.1 | CI/CP | WHODD | Manual Flow | Auto encoding is successful -> Verify Formulation & Strength / Strength Unit from WHO drug dictionary" +
                    " is populated on CSR Form based on the mapping between WHODD/IVP values")
    public void ELEM_166532_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ClickNewProductAndOpenWHODDBrowser_Impl()).trigger();
        add(new FillWHOSearchFieldsAndClickSearch_Impl(whoddSearchFieldsDto)).trigger();
        add(new ELEM_166532_Impl(whoddSearchFieldsDto)).trigger();

    }
}
