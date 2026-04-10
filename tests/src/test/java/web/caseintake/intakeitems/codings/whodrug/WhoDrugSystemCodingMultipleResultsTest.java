package web.caseintake.intakeitems.codings.whodrug;

import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillProductsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillReportersFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductComponentFieldsFeature;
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

import static data.picklists.CaseCategorySnowflake.SPONTANEOUS;
import static data.picklists.CodingStatus.CODED;
import static data.picklists.CountrySnowflake.RO;
import static data.picklists.Encoding.ENCODED;
import static data.enums.caseintake.ProductEncodingTerms.BONES_PLUS;
import static data.picklists.ProductTypeSnowflake.CONCOMITANT;
import static org.apache.commons.lang3.StringUtils.EMPTY;

public class WhoDrugSystemCodingMultipleResultsTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-19364"), @TmsLink("ELEM-19350")})
    @Description("SF receive WhoDRUG auto-coding results if more than 1 auto-coding result was found (1+ products)")
    @Test
    public void whoDrugSystemCodingMultipleResultsTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intake, getCaseOverviewModel()))
                .add(new FillReportersFeature(intake, getReporterModel()))
                .add(new FillProductsComponentFeature(intake, getInitialProductModel()))
                .add(new VerifyProductComponentFieldsFeature(intake, getExpectedProductModel()))
                .trigger();
    }

    private CaseComponentModel getCaseOverviewModel() {
        return CaseComponentModel.builder()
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
                .productType(CONCOMITANT)
                .productNameAsReported(BONES_PLUS)
                .build();
    }

    private ProductComponentModel getExpectedProductModel() {
        return ProductComponentModel.builder()
                .codingStatus(CODED)
                .encoding(ENCODED)
                .productType(getInitialProductModel().getProductType())
                .productNameAsReported(getInitialProductModel().getProductNameAsReported())
                .productName(EMPTY)
                .genericName(EMPTY)
                .build();
    }
}
