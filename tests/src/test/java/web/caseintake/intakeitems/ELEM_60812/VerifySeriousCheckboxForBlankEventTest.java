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

public class VerifySeriousCheckboxForBlankEventTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-61339")})
    @Description("CI | Intake record created manually or via Email channel or E2B -> 'Events' related list " +
            "-> User creates New related record without any checkbox checked for Seriousness Criteria " +
            "-> ‘Serious’ checkbox is blank (set to 'False')")
    @Test
    public void verifySeriousCheckboxOfBlankEventTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillEventWithCheckboxesFeature(intakeItemModel, List.of()))
                .add(new VerifyEventOverlayFeature(intakeItemModel, false, List.of(), false))
                .trigger();
    }
}