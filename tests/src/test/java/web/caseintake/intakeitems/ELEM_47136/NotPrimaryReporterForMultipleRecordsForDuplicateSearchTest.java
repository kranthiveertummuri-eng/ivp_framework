package web.caseintake.intakeitems.ELEM_47136;

import data.dto.DuplicateSearchScreenDto;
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
import static data.picklists.CountrySnowflake.RO;
import static data.enums.caseintake.ProductEncodingTerms.*;
import static data.picklists.ProductTypeSnowflake.CONCOMITANT;
import static data.picklists.ProductTypeSnowflake.COMPANY_SUSPECT;

public class NotPrimaryReporterForMultipleRecordsForDuplicateSearchTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink(value = "ELEM-48364")})
    @Description("Intake record with more than 1 Product, Event, and Reporter (neither of which are selected as primary)" +
            " ->is included to Duplicate Search DTO")
    @Test
    public void verifyNotPrimaryReporterForMultipleRecordsForDuplicateSearchTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new FillEventsComponentFeature(intakeItemModel, getInitialEventModel(), getSecondEventModel()))
                .add(new FillReportersFeature(intakeItemModel, getInitialReporterModel(), getSecondReporterModel()))
                .add(new FillProductsComponentFeature(intakeItemModel, getInitialProductModel(), getSecondProductModel()))
                .add(new VerifyDuplicateSearchFieldsFeature(intakeItemModel, getVerifyDuplicateScreenModel()))
                .trigger();
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseCategory(UNSOLICITED_LITERATURE)
                .build();
    }

    private EventComponentModel getInitialEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(FEVER)
                .build();
    }

    private EventComponentModel getSecondEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(TEST)
                .build();
    }

    private ReportersComponentModel getInitialReporterModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(false)
                .country(CA)
                .firstName("Anna")
                .lastName("Bik")
                .build();
    }

    private ReportersComponentModel getSecondReporterModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(false)
                .country(RO)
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

    private DuplicateSearchScreenDto getVerifyDuplicateScreenModel() {
        return DuplicateSearchScreenDto.builder()
                .country(CA.getLabelLocalized())
                .reporterFirstName("Anna")
                .reporterLastName("Bik")
                .eventAsReported(FEVER)
                .pt("Pyrexia")
                .productName(WONDER_DRUG_CA)
                .genericName("IVP Generic 1")
                .build();
    }
}
