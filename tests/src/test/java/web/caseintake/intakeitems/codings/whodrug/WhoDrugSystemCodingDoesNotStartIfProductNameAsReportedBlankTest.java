package web.caseintake.intakeitems.codings.whodrug;

import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillProductsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillReportersFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductComponentFieldsFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.Issue;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.models.caseintake.ReportersComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CaseCategorySnowflake.SPONTANEOUS;
import static data.picklists.CodingStatus.NOT_STARTED;
import static data.picklists.CountrySnowflake.US;
import static data.enums.caseintake.ProductEncodingTerms.BLANK_TERM;
import static data.picklists.ProductTypeSnowflake.TREATMENT;
import static org.apache.commons.lang3.StringUtils.EMPTY;

public class WhoDrugSystemCodingDoesNotStartIfProductNameAsReportedBlankTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-10247"), @TmsLink("ELEM-43756"), @TmsLink("ELEM-43746")})
    @Description("WhoDRUG auto-coding doesn't start if \"Product Name As Reported\" field is empty and " +
            "\"Case Type\" <> Solicited on Intake record")
    @Issue("ELEM-40753")
    @Test(enabled = false)
    public void whoDrugSystemCodingDoesNotStartIfProductNameAsReportedBlankTest() {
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
                .country(US)
                .build();
    }

    private ProductComponentModel getInitialProductModel() {
        return ProductComponentModel.builder()
                .productType(TREATMENT)
                .build();
    }

    private ProductComponentModel getExpectedProductModel() {
        return ProductComponentModel.builder()
                .codingStatus(NOT_STARTED)
                .productType(getInitialProductModel().getProductType())
                .productNameAsReported(BLANK_TERM)
                .productName(EMPTY)
                .genericName(EMPTY)
                .build();
    }
}
