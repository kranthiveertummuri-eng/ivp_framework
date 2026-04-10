package web.caseintake.intakeitems.ELEM_64216;

import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import domain.web.featuresimpl.caseintake.intakeitems.EditEventAsReportedMedDRAFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillEventsComponentFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyEditEventAsReportedMedDRATest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-67383")})
    @Description("MedDRA | Event as reported BLANK value should be replaced by LLT after MedDRA manual coding")
    @Test
    public void verifyEditBlankEventAsReportedMedDRATest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillEventsComponentFeature(intake, EventComponentModel.builder().build()))
                .add(new EditEventAsReportedMedDRAFeature(intake, getEventModel()))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-67271")})
    @Description("MedDRA | Event as reported field value entered by User is not overwritten after MedDRA manual coding")
    @Test
    public void verifyEditEventAsReportedMedDRATest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillEventsComponentFeature(intake, getNotCodedEventModel()))
                .add(new EditEventAsReportedMedDRAFeature(intake, getFakeEventModel()))
                .trigger();
    }

    private EventComponentModel getEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.FEVER)
                .build();
    }

    private EventComponentModel getNotCodedEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(ProductEncodingTerms.TEST)
                .build();
    }

    private EventComponentModel getFakeEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.FEVER)
                .fakeEventAsReported(ProductEncodingTerms.TEST)
                .build();
    }
}