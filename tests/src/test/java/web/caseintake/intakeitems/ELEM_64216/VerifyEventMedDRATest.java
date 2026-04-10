package web.caseintake.intakeitems.ELEM_64216;

import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyEventMedDRAFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyEventMedDRATest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-65147"), @TmsLink("ELEM-65155")})
    @Description("MedDRA | 'Event-> 'Event as Reported ' field has existing value after MedDRA manual coding")
    @Test
    public void verifyEventAsReportedMedDRATest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new VerifyEventMedDRAFeature(intake, true, getEventModel()))
                .add(new VerifyEventMedDRAFeature(intake, false, getEventModel()))
                .trigger();
    }

    private EventComponentModel getEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.FEVER)
                .build();
    }
}