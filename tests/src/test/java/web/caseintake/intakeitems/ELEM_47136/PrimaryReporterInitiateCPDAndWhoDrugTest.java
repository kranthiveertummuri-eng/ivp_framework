package web.caseintake.intakeitems.ELEM_47136;

import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillReportersFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductBrowserOverlayFieldsFeature;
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
import static data.picklists.CountrySnowflake.CA;
import static data.picklists.CountrySnowflake.RO;
import static data.enums.caseintake.ProductEncodingTerms.ACALOR;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_CA;
import static data.picklists.ProductTypeSnowflake.CONCOMITANT;
import static data.picklists.ProductTypeSnowflake.COMPANY_SUSPECT;

public class PrimaryReporterInitiateCPDAndWhoDrugTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink(value = "ELEM-48380")})
    @Description("Intake record with more than 1 product, event, and reporter (selected as primary) -> " +
            "initiate system triggered autoencoding with CPD AND WHODRUG")
    @Test
    public void verifyPrimaryReporterInitiatedForCPDAndWhoDrugTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new FillReportersFeature(intakeItemModel, getInitialReporterModel(), getSecondReporterModel()))
                .add(new VerifyProductBrowserOverlayFieldsFeature(intakeItemModel, getInitialProductModel(), getVerifiedProductCountryModel()))
                .add(new VerifyProductBrowserOverlayFieldsFeature(intakeItemModel, getSecondProductModel(), getVerifiedProductCountryModel()))
                .trigger();
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseCategory(UNSOLICITED_LITERATURE)
                .build();
    }

    private ReportersComponentModel getInitialReporterModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(false)
                .country(RO)
                .firstName("Anna")
                .lastName("Bik")
                .build();
    }

    private ReportersComponentModel getSecondReporterModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(true)
                .country(CA)
                .firstName("Ira")
                .lastName("Sam")
                .build();
    }

    private ProductComponentModel getInitialProductModel() {
        return ProductComponentModel.builder()
                .productType(COMPANY_SUSPECT)
                .productNameAsReported(WONDER_DRUG_CA)
                .build();
    }

    private ProductComponentModel getSecondProductModel() {
        return ProductComponentModel.builder()
                .productType(CONCOMITANT)
                .productNameAsReported(ACALOR)
                .build();
    }

    private ProductComponentModel getVerifiedProductCountryModel() {
        return ProductComponentModel.builder()
                .country(RO)
                .build();
    }
}