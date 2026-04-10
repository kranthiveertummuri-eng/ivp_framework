package web.caseintake.intakeitems.ELEM_34681;

import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeReassignmentWarningFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static org.apache.commons.lang3.StringUtils.EMPTY;

public class VerifyIntakeOwnerNotSelectedWarningTest extends CIBaseWebTest {
    private final static String WARNING = "Enter a new owner for this record";
    private InboxComponentModel intake;

    @TmsLinks(@TmsLink("ELEM-35123"))
    @Description("Verify warning message is displayed if the new owner of the Intake record is not selected")
    @Test
    public void verifyInboxOwnerNotSelectedWarningTest() {
        intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new VerifyIntakeReassignmentWarningFeature(intake, EMPTY, WARNING))
                .trigger();
    }
}
