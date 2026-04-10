package web.beryllium.CP.whodd.v_8_2;

import data.constans.UIStrings;
import data.dto.WHODDSearchFieldsDto;
import data.enums.AppUser;
import data.enums.caseintake.WhoBrowserResultColumns;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.BusinessUnit;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.ClickNewProductAndOpenWHODDBrowser_Impl;
import domain.web.featuresimpl.caseintake.product.FillWHOSearchFieldsAndClickSearch_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyAvailableColumnsInWHOBrowser_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyAvailableFiltersInWHOBrowser_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_174220_CP_VerifyAddtionalFieldMarketingAuthorizedHolder extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    private WHODDSearchFieldsDto whoddSearchFieldsDto;
    private List<String> filters;
    private List<String> columns;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174220_CP() {
        VwRefWhodrugMpDetailsModel product = WhoDrugSnowflake.ABILIFY_4036736.getProduct();

        whoddSearchFieldsDto = WHODDSearchFieldsDto.builder()
                .medicalProductId(product.getMedicinalProdId())
                .atcCodeDescription(product.getAtcDescription())
                .build();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        filters = List.of(
                UIStrings.STRENGTH_AND_UNIT,
                UIStrings.MARKETING_AUTHORIZATION_HOLDER
        );
        columns = List.of(
                WhoBrowserResultColumns.PRODUCT_NAME.getLabel(),
                WhoBrowserResultColumns.INGREDIENTS.getLabel(),
                WhoBrowserResultColumns.FORMULATION.getLabel(),
                WhoBrowserResultColumns.STRENGTH_UNIT.getLabel(),
                WhoBrowserResultColumns.PRODUCT_TYPE.getLabel(),
                WhoBrowserResultColumns.COUNTRY.getLabel(),
                WhoBrowserResultColumns.MAH.getLabel(),
                WhoBrowserResultColumns.ATC_DESCRIPTION.getLabel(),
                WhoBrowserResultColumns.MEDICINAL_PRODUCT_ID.getLabel()
        );
    }

    @TmsLinks({@TmsLink("ELEM-174220")})
    @Test(groups = {"ELEM-174220", "English", "V8.2", "Formal", "Regression"},
            description = "V8.2 | CI/CP | WHODD | Verify user is able to see additional field - " +
                    "'Marketing Authorization Holder', next to 'Strength & Unit' field in WHODD browser screen")
    public void ELEM_174220_CP_VerifyAddtionalFieldMarketingAuthorizedHolder() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ClickNewProductAndOpenWHODDBrowser_Impl()).trigger();
        add(new VerifyAvailableFiltersInWHOBrowser_Impl(filters)).trigger();
        add(new FillWHOSearchFieldsAndClickSearch_Impl(whoddSearchFieldsDto)).trigger();
        add(new VerifyAvailableColumnsInWHOBrowser_Impl(columns)).trigger();
    }
}