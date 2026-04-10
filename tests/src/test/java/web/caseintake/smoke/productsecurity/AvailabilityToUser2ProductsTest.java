package web.caseintake.smoke.productsecurity;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.models.caseintake.ReportersComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillReportersFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyNotAvailabilityToProductGroupFeature;
import helpers.DateHelper;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_US;
import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;
import static data.picklists.CountrySnowflake.US;

public class AvailabilityToUser2ProductsTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("005")})
    @Test
    public void verifyAvailabilityToUser2ProductsTest() {

        add(new CreateIntakeManuallyFeature(getInitialModel()))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_2);

        InboxComponentModel intake = getUpdatedIntakeModel();

        add(new FillReportersFeature(intake, getReporterModel()))
                .add(new VerifyNotAvailabilityToProductGroupFeature(intake, getProductCoded()))
                .triggerWithoutLogin();
    }

    private InitialFollowUpComponentModel getInitialModel() {
        return InitialFollowUpComponentModel.builder()
                .centralReceiptDate(DateHelper.getCurrentDate())
                .localReceiptDate(DateHelper.getCurrentDate())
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
                .productNameAsReported(WONDER_DRUG_US)
                .build();
    }

}
