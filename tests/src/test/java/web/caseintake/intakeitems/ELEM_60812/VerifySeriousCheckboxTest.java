package web.caseintake.intakeitems.ELEM_60812;

import domain.web.featuresimpl.caseintake.intakeitems.FillEventWithCheckboxesFeature;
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

public class VerifySeriousCheckboxTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-61334"), @TmsLink("ELEM-61337"), @TmsLink("ELEM-61338")})
    @Description("Event Seriousness: updates to UI and DVC's")
    @Test(groups = {"ELEM-61334", "ELEM-61337", "ELEM-61338", "Sanity", "SanityV7"})
    public void verifySeriousCheckboxTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new VerifyEventOverlayFeature(intakeItemModel, false, List.of(MEDICALLY_SIGNIFICANT), false))
                .add(new FillEventWithCheckboxesFeature(intakeItemModel, List.of(MEDICALLY_SIGNIFICANT)))
                .add(new VerifyEventOverlayFeature(intakeItemModel, true, List.of(MEDICALLY_SIGNIFICANT), true))
                .trigger();
    }
}