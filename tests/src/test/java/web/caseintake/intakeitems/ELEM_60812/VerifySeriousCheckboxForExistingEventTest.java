package web.caseintake.intakeitems.ELEM_60812;

import domain.web.featuresimpl.caseintake.intakeitems.VerifyEventOverlayFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static domain.web.pageobjects.overlays.caseintake.itemoverlay.CaseEventOverlay.CaseEventOverlayFields.MEDICALLY_SIGNIFICANT;

public class VerifySeriousCheckboxForExistingEventTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-61340")})
    @Description("CI | Intake record created via Email channel or E2B " +
            "-> 'Events' related list has related record with any checkbox checked for Seriousness Criteria " +
            "-> ‘Serious’ checkbox is autopopulated (set to 'True')")
    @Test
    public void verifySeriousCheckboxOfBlankEventTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItemWithEvent();
        add(new VerifyEventOverlayFeature(intakeItemModel, true, List.of(MEDICALLY_SIGNIFICANT), true))
                .trigger();
    }
}