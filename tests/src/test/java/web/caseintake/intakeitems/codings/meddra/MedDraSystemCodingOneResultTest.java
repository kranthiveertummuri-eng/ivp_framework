package web.caseintake.intakeitems.codings.meddra;

import data.enums.caseintake.EventEncodingTerms;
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

import static data.picklists.CodingStatus.CODED;

public class MedDraSystemCodingOneResultTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-38782"))
    @Description("System triggered auto encoding for MedDRA browser initiated if \"Event as Reported\" field " +
            "is filled on CSR Form -> SF receives 1 product as a result AND Encoding = \"Success\"")
    @Test(groups = {"ELEM-38782", "Sanity", "SanityV7", "MedDRA"})
    public void medDraSystemCodingOneResultTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillEventsComponentFeature(intake, getInitialEventModel()))
                .add(new VerifyEventSectionFieldsFeature(intake, getExpectedEventModel()))
                .trigger();
    }

    private EventComponentModel getInitialEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.FEVER)
                .build();
    }

    private EventComponentModel getExpectedEventModel() {
        return EventComponentModel.builder()
                .codingStatus(CODED)
                .eventAsReported(getInitialEventModel().getEventAsReported())
                .medDraSOC("General disorders and administration site conditions")
                .medDraHLGT("Body temperature conditions")
                .medDraHLT("Febrile disorders")
                .medDraPT("Pyrexia")
                .medDraLLT(getInitialEventModel().getEventAsReported())
                .build();
    }
}
