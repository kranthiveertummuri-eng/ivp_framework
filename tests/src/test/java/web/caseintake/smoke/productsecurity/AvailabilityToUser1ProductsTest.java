package web.caseintake.smoke.productsecurity;

import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillReportersFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyNotAvailabilityToProductGroupFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.models.caseintake.ReportersComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;
import static data.picklists.CountrySnowflake.US;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_VACCINE_US;
import static data.picklists.ProductIndicatorSnowflake.VACCINE;

public class AvailabilityToUser1ProductsTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("006")})
    @Test
    public void verifyAvailabilityToUser1ProductsTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillCaseOverviewComponentFeature(intake, getCaseModel()))
                .add(new FillReportersFeature(intake, getReporterModel()))
                .add(new VerifyNotAvailabilityToProductGroupFeature(intake, getProductCoded()))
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

    private ProductComponentModel getProductCoded() {
        return ProductComponentModel.builder()
                .productIndicator(VACCINE)
                .productNameAsReported(WONDER_VACCINE_US)
                .build();
    }

}
