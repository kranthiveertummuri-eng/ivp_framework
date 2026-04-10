package web.caseintake.intakeitems.buttonavailability;

import data.enums.caseintake.Button;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.Button.*;
import static utils.FileUtil.getSdModelByFileName;

public class PendingIntakeButtonsAvailabilityTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-29583")})
    @Description("Verify availability of buttons on Intake record with status Pending")
    @Test
    public void verifyPendingIntakeButtonsAvailabilityTest() {
        // TODO The logic of this test script doesn't match the test case ELEM-29583
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItemWithAllSections();
        add(new PutIntakeOnHoldFeature(intakeItemModel))
                .add(new VerifyIntakeButtonsDisplayedFeature(intakeItemModel, getDisplayedButtons(), true))
                .add(new VerifyIntakeButtonsDisplayedFeature(intakeItemModel, getHiddenButtons(), false))
                .add(new VerifyIntakeButtonsEnabledFeature(intakeItemModel, getEnabledButtons(), true))
                .add(new VerifyCsrFormEditableFeature(intakeItemModel, true))
                .trigger();
    }

    private List<Button> getDisplayedButtons() {
        return List.of(ARCHIVE, COMMENT, RELEASE_HOLD, MARK_AS_INVALID);
    }

    private List<Button> getHiddenButtons() {
        return List.of(CREATE_NEW_CASE);
    }

    private List<Button> getEnabledButtons() {
        return List.of(UPLOAD, DUPLICATE_SEARCH, EDIT);
    }
}