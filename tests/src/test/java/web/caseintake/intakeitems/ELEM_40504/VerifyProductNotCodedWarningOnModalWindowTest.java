package web.caseintake.intakeitems.ELEM_40504;

import data.models.caseintake.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.EventEncodingTerms.FEVER;
import static data.picklists.CaseCategorySnowflake.SPONTANEOUS;
import static data.picklists.CountrySnowflake.RO;
import static data.enums.caseintake.ProductEncodingTerms.*;
import static data.picklists.ProductTypeSnowflake.CONCOMITANT;

public class VerifyProductNotCodedWarningOnModalWindowTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink(value = "ELEM-43645"), @TmsLink(value = "ELEM-41686")})
    @Description("User tries to create new case from Intake record where at least 'Product Name'" +
            " OR 'Generic Name' field is blank in Products section -> modal window with warning shall be displayed")

    @Test
    public void verifyProductNotCodedWarningOnModalWindowTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new FillEventsComponentFeature(intakeItemModel, getEventModel()))
                .add(new FillReportersFeature(intakeItemModel, getReporterModel()))
                .add(new FillProductsComponentFeature(intakeItemModel, getTestProductModel()))
                .add(new VerifyModalWindowWarningFromDuplicateSearchScreenFeature(intakeItemModel, "The product is not encoded."))
                .add(new FillProductsComponentFeature(intakeItemModel, getCodedProductModel()))
                .add(new VerifyModalWindowWarningFromDuplicateSearchScreenFeature(intakeItemModel, "The product is not encoded."))
                .trigger();
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseCategory(SPONTANEOUS)
                .isOverrideSeriousnessChecked(true)
                .isMedicallySignificant(true)
                .build();
    }

    private EventComponentModel getEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(FEVER)
                .build();
    }

    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(true)
                .country(RO)
                .firstName("Test")
                .build();
    }

    private ProductComponentModel getTestProductModel() {
        return ProductComponentModel.builder()
                .productType(CONCOMITANT)
                .productNameAsReported(TEST)
                .build();
    }

    private ProductComponentModel getCodedProductModel() {
        return ProductComponentModel.builder()
                .productType(CONCOMITANT)
                .productNameAsReported(ACALOR)
                .build();
    }
}