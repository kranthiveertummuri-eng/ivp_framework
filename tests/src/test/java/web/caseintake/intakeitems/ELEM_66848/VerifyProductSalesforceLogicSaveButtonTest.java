package web.caseintake.intakeitems.ELEM_66848;

import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.models.caseintake.ReportersComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillProductsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillReportersFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductCodingBrowserColorFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.ProductEncodingTerms.*;
import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;
import static data.picklists.CountrySnowflake.AU;
import static data.picklists.CountrySnowflake.US;
import static data.picklists.ProductTypeSnowflake.CONCOMITANT;

public class VerifyProductSalesforceLogicSaveButtonTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-68406")})
    @Description("Product Information->Product Name as Reported->salesforce logic on save button")
    @Test(groups = {"ELEM-68406", "Sanity", "SanityV7", "Access"})
    public void verifyProductSalesforceLogicSaveButtonTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillCaseOverviewComponentFeature(intake, getCaseModel()))
                .add(new FillReportersFeature(intake, getReporterModel()))
                .add(new FillProductsComponentFeature(intake, getProductCPDCoded()))
                .add(new VerifyProductCodingBrowserColorFeature(intake, 1, true, false))
                .add(new FillProductsComponentFeature(intake, getProductCPDNotCoded()))
                .add(new VerifyProductCodingBrowserColorFeature(intake, 2, false, false))
                .add(new FillReportersFeature(intake, getReporterModel2()))
                .add(new FillProductsComponentFeature(intake, getProductWDBModel()))
                .add(new VerifyProductCodingBrowserColorFeature(intake, 3, false, true))
                .trigger();
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseCategory(UNSOLICITED_LITERATURE)
                .build();
    }

    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .country(US)
                .primaryReporter(true)
                .build();
    }

    private ReportersComponentModel getReporterModel2() {
        return ReportersComponentModel.builder()
                .country(AU)
                .primaryReporter(true)
                .build();
    }

    private ProductComponentModel getProductCPDCoded() {
        return ProductComponentModel.builder()
                .productNameAsReported(WONDER_DRUG_US_COSMETIC)
                .build();
    }

    private ProductComponentModel getProductCPDNotCoded() {
        return ProductComponentModel.builder()
                .productNameAsReported(TEST)
                .build();
    }

    private ProductComponentModel getProductWDBModel() {
        return ProductComponentModel.builder()
                .productType(CONCOMITANT)
                .productNameAsReported(ABSOR_B_12_PLUS)
                .build();
    }
}