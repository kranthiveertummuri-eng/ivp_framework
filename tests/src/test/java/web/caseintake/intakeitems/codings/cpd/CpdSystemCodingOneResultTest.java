package web.caseintake.intakeitems.codings.cpd;

import data.picklists.ProductIdentifierSnowflake;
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
import static data.picklists.CodingStatus.CODED;
import static data.picklists.CountrySnowflake.CA;
import static data.picklists.Encoding.ENCODED;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_CA;
import static data.picklists.ProductIndicatorSnowflake.DRUG;
import static data.picklists.ProductTypeSnowflake.COMPANY_SUSPECT;

public class CpdSystemCodingOneResultTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-19254"), @TmsLink("ELEM-19265")})
    @Description("SF receive CPD auto-coding results if only 1 auto-coding result was found")
    @Test(groups = {"ELEM-19254", "ELEM-19265","SanityV7", "CPD"})
    public void cpdSystemCodingOneResultTest() {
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
                .country(CA)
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
                .codingStatus(CODED)
                .encoding(ENCODED)
                .productIndicator(DRUG)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT)
                .productType(getInitialProductModel().getProductType())
                .productNameAsReported(getInitialProductModel().getProductNameAsReported())
             //   .productName(getInitialProductModel().getProductNameAsReported())
                .genericName("IVP Generic 1")
                .build();
    }
}
