package web.caseintake.intakeitems.codings.whodrug;

import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillProductsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillReportersFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductComponentFieldsFeature;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.models.caseintake.ReportersComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CaseCategorySnowflake.SPONTANEOUS;
import static data.picklists.CodingStatus.NOT_FOUND;
import static data.picklists.CountrySnowflake.RO;
import static data.enums.caseintake.ProductEncodingTerms.NON_EXISTENT_DRUG;
import static data.picklists.ProductTypeSnowflake.TREATMENT;
import static org.apache.commons.lang3.StringUtils.EMPTY;

public class WhoDrugSystemCodingNoResultsTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-19365"), @TmsLink("ELEM-19351")})
    @Description("SF receive WhoDRUG auto-coding results if auto-coding result was not found (0 products)")
    @Test
    public void whoDrugSystemCodingNoResultsTest() {
        add(new CreateIntakeManuallyFeature(getCaseOverviewModel())).trigger();
        InboxComponentModel intake = getUpdatedIntakeModel();
        add(new FillReportersFeature(intake, getReporterModel()))
                .add(new FillProductsComponentFeature(intake, getInitialProductModel()))
                .add(new VerifyProductComponentFieldsFeature(intake, getExpectedProductModel()))
                .triggerWithoutLogin();
    }

    private InitialFollowUpComponentModel getCaseOverviewModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .caseCategory(SPONTANEOUS)
                .build();
    }

    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(true)
                .country(RO)
                .build();
    }

    private ProductComponentModel getInitialProductModel() {
        return ProductComponentModel.builder()
                .productType(TREATMENT)
                .productNameAsReported(NON_EXISTENT_DRUG)
                .build();
    }

    private ProductComponentModel getExpectedProductModel() {
        return ProductComponentModel.builder()
                .codingStatus(NOT_FOUND)
                .productType(getInitialProductModel().getProductType())
                .productNameAsReported(getInitialProductModel().getProductNameAsReported())
                .productName(EMPTY)
                .genericName(EMPTY)
                .build();
    }
}
