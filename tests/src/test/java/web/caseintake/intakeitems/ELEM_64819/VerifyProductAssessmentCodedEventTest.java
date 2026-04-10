package web.caseintake.intakeitems.ELEM_64819;

import data.models.caseintake.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CaseCategorySnowflake.UNSOLICITED_LITERATURE;
import static data.picklists.CountrySnowflake.CA;
import static data.enums.caseintake.EventEncodingTerms.FEVER;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_CA;
import static data.picklists.ProductTypeSnowflake.COMPANY_SUSPECT;

public class VerifyProductAssessmentCodedEventTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-65074"))
    @Description("Intake item -> 1(one) suspect product and 1(one) event are coded -> 'Event-Product Assessments' section has created related record for coded event.")
    @Test
    public void verifyProductAssessmentWithCodedEventTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new FillEventsComponentFeature(intakeItemModel, getInitialEventModel()))
                .add(new FillReportersFeature(intakeItemModel, getReporterModel()))
                .add(new FillProductsComponentFeature(intakeItemModel, getInitialProductModel()))
                .add(new VerifyEventAssessmentFeature(intakeItemModel, getEventAssessmentModel()))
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

    private EventProductAssessmentComponentModel getEventAssessmentModel() {
        return EventProductAssessmentComponentModel.builder()
                .productName(WONDER_DRUG_CA)
                .build();
    }
}
