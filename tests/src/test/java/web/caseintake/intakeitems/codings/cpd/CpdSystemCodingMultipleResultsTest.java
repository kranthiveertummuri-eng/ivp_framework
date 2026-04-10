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
import static data.picklists.CodingStatus.MULTIPLE_FOUND;
import static data.picklists.CountrySnowflake.US;
import static data.picklists.Encoding.NOT_CODED;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_US;
import static data.picklists.ProductTypeSnowflake.COMPANY_SUSPECT;
import static org.apache.commons.lang3.StringUtils.EMPTY;

public class CpdSystemCodingMultipleResultsTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-19279"), @TmsLink("ELEM-19273")})
    @Description("SF receive CPD auto-coding results if more than 1 auto-coding result was found (1+ products)")
    @Test
    public void cpdSystemCodingMultipleResultsTest() {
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
                .productType(COMPANY_SUSPECT)
                .productNameAsReported(WONDER_DRUG_US)
                .build();
    }

    private ProductComponentModel getExpectedProductModel() {
        return ProductComponentModel.builder()
                .codingStatus(MULTIPLE_FOUND)
                .encoding(NOT_CODED)
                .productType(getInitialProductModel().getProductType())
                .productNameAsReported(getInitialProductModel().getProductNameAsReported())
                .productName(EMPTY)
                .genericName(EMPTY)
                .build();
    }
}
