package web.caseintake.intakeitems.ELEM_66848;

import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.models.caseintake.ReportersComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;
import static data.picklists.CountrySnowflake.AU;
import static data.enums.caseintake.ProductEncodingTerms.ALBEY_BEE_VENOM;
import static data.enums.caseintake.ProductEncodingTerms.TEST;
import static data.picklists.ProductTypeSnowflake.CONCOMITANT;

public class VerifyNotSuspectProductWDBCodingTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-69920")})
    @Description("WHO Icon verification when product is Suspected Drug")
    @Test
    public void verifyNotSuspectProductWDBCodingTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillCaseOverviewComponentFeature(intake, getCaseModel()))
                .add(new FillReportersFeature(intake, getReporterModel()))
                .add(new FillProductUsingSystemTriggerFeature(intake, getProductWDBCoded()))
                .add(new VerifyProductCodingBrowserColorFeature(intake, 1, false, true))
                .add(new FillProductUsingManualBrowserFeature(intake, getProductWDBCoded(), false))
                .add(new VerifyProductCodingBrowserColorFeature(intake, 2, false, true))
                .add(new FillProductsComponentFeature(intake, getProductNotCoded()))
                .add(new VerifyProductCodingBrowserColorFeature(intake, 3, false, false))
                .trigger();
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseCategory(UNSOLICITED_LITERATURE)
                .build();
    }

    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .country(AU)
                .primaryReporter(true)
                .build();
    }

    private ProductComponentModel getProductWDBCoded() {
        return ProductComponentModel.builder()
                .productType(CONCOMITANT)
                .productNameAsReported(ALBEY_BEE_VENOM)
                .build();
    }

    private ProductComponentModel getProductNotCoded() {
        return ProductComponentModel.builder()
                .productNameAsReported(TEST)
                .build();
    }

}