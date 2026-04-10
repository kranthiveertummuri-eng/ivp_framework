package web.caseintake.intakeitems.codings.meddra;

import domain.web.featuresimpl.caseintake.intakeitems.FillEventsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyEventSectionFieldsFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CodingStatus.*;
import static data.enums.caseintake.ProductEncodingTerms.UNKNOWN_REACTION;
import static org.apache.commons.lang3.StringUtils.EMPTY;


public class MedDraSystemCodingErrorTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-38789"), @TmsLink("ELEM-43742")})
    @Description("System triggered auto encoding for MedDRA browser initiated if \"Event as Reported\" field " +
            "is filled on CSR Form -> SF receives an error as a result AND Encoding = \"Failed\"")
    @Test
    public void medDraSystemCodingErrorTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillEventsComponentFeature(intake, getInitialEventModel()))
                .add(new VerifyEventSectionFieldsFeature(intake, getExpectedEventModel()))
                .trigger();
    }

    private EventComponentModel getInitialEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(UNKNOWN_REACTION)
                .build();
    }

    private EventComponentModel getExpectedEventModel() {
        return EventComponentModel.builder()
                .codingStatus(NOT_FOUND)
                .eventAsReported(getInitialEventModel().getEventAsReported())
                .medDraSOC(EMPTY)
                .medDraHLGT(EMPTY)
                .medDraHLT(EMPTY)
                .medDraPT(EMPTY)
                .medDraLLT(EMPTY)
                .build();
    }
}
