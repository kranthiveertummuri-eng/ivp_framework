package web.caseintake.intakeitems.codings.cpd;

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

import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;
import static data.picklists.CodingStatus.NOT_STARTED;
import static data.enums.caseintake.ProductEncodingTerms.BLANK_TERM;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_CA;
import static data.picklists.ProductTypeSnowflake.COMPANY_SUSPECT;
import static org.apache.commons.lang3.StringUtils.EMPTY;

public class CpdSystemCodingDoesNotStartIfReporterCountryBlankTest extends CIBaseWebTest {
    @TmsLinks(@TmsLink("ELEM-18459"))
    @Description("Company Product Dictionary auto-encoding doesn't start if \"Country\" field is empty and " +
            "\"Product Type\" is Suspect/blank on Intake record")
    @Issue("ELEM-40753")
    @Test(enabled = false)
    public void cpdSystemCodingDoesNotStartIfReporterCountryBlankTest() {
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
                .build();
    }

    private ProductComponentModel getInitialProductModel() {
        return ProductComponentModel.builder()
                .productType(COMPANY_SUSPECT)
                .productNameAsReported(WONDER_DRUG_CA)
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