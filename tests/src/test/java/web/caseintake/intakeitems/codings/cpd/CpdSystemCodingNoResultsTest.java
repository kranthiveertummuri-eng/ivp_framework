package web.caseintake.intakeitems.codings.cpd;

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

import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;
import static data.picklists.CodingStatus.NOT_FOUND;
import static data.picklists.CountrySnowflake.US;
import static data.picklists.Encoding.NOT_CODED;
import static data.enums.caseintake.ProductEncodingTerms.SUPER_DRUG_US;
import static org.apache.commons.lang3.StringUtils.EMPTY;

public class CpdSystemCodingNoResultsTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-19275"), @TmsLink("ELEM-19269")})
    @Description("SF receive CPD auto-coding results if auto-coding result was not found (0 products)")
    @Test
    public void cpdSystemCodingNoResultsTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intake, getCaseOverviewModel()))
                .add(new FillReportersFeature(intake, getReporterModel()))
                .add(new FillProductsComponentFeature(intake, getInitialProductModel()))
                .add(new VerifyProductComponentFieldsFeature(intake, getExpectedProductModel()))
                .trigger();
    }

    private CaseComponentModel getCaseOverviewModel() {
        return CaseComponentModel.builder()
                .caseCategory(UNSOLICITED_LITERATURE)
                .build();
    }

    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(true)
                .country(US)
                .build();
    }

    private ProductComponentModel getInitialProductModel() {
        return ProductComponentModel.builder()
                .productNameAsReported(SUPER_DRUG_US)
                .build();
    }

    private ProductComponentModel getExpectedProductModel() {
        return ProductComponentModel.builder()
                .codingStatus(NOT_FOUND)
                .encoding(NOT_CODED)
                .productType(getInitialProductModel().getProductType())
                .productNameAsReported(getInitialProductModel().getProductNameAsReported())
                .productName(EMPTY)
                .genericName(EMPTY)
                .build();
    }
}
