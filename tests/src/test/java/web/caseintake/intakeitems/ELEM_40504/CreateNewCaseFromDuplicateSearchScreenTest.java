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
import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;
import static data.picklists.CountrySnowflake.CA;
import static data.picklists.CountrySnowflake.US;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_CA;
import static data.picklists.ProductTypeSnowflake.COMPANY_SUSPECT;

public class CreateNewCaseFromDuplicateSearchScreenTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink(value = "ELEM-15896"), @TmsLink(value = "ELEM-41707"), @TmsLink(value = "ELEM-15898")})
    @Description("Case Intake app navigation bar -> Duplicate search tab with Duplicate search criteria component -> " +
            "Create New Case button was clicked -> Yes button clicked on confirmation pop-up message -> Case creation")
    @Test
    public void verifyNewCaseCreatedFromDuplicateScreenTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new FillEventsComponentFeature(intakeItemModel, getInitialEventModel()))
                .add(new FillReportersFeature(intakeItemModel, getReporterModel()))
                .add(new FillProductsComponentFeature(intakeItemModel, getInitialProductModel()))
                .add(new CreateNewCaseFromDuplicateSearch(intakeItemModel))
                .trigger();
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseCategory(UNSOLICITED_LITERATURE)
                .isOverrideSeriousnessChecked(true)
                .isMedicallySignificant(true)
                .countryOfIncidence(US)
                .build();
    }

    private EventComponentModel getInitialEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(FEVER)
                .build();
    }

    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(true)
                .country(CA)
                .firstName("Test")
                .build();
    }

    private ProductComponentModel getInitialProductModel() {
        return ProductComponentModel.builder()
                .productType(COMPANY_SUSPECT)
                .productNameAsReported(WONDER_DRUG_CA)
                .build();
    }
}