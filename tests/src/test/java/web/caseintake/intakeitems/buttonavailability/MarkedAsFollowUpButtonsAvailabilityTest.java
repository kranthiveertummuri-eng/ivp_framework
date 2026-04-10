package web.caseintake.intakeitems.buttonavailability;

import data.enums.caseintake.Button;
import data.enums.caseintake.ItemStatus;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.Button.*;
import static data.enums.caseintake.ItemStatus.MARKED_AS_FOLLOWUP;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static helpers.EnvironmentHelper.ENV;
import static utils.FileUtil.getSdModelByFileName;

public class MarkedAsFollowUpButtonsAvailabilityTest extends CIBaseWebTest {
    private InboxComponentModel intake;
    private ItemStatus status;

    @TmsLinks({@TmsLink("ELEM-40355"), @TmsLink("ELEM-40356"), @TmsLink("ELEM-40357")})
    @Description("Intake page layout with Status = Marked As Follow-Up -> Disabled/Hidden/Enabled buttons")
    @Test
    public void verifyMarkedAsFollowUpButtonsAvailabilityTest() {
        intake = IntakeItemsHelper.IntakeItem.createIntakeItemWithAllSections();
        status = MARKED_AS_FOLLOWUP;
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
        add(new UpdateIntakeStatusViaApiFeature(intake, status))
                .add(new VerifyIntakeButtonsDisplayedFeature(getExpectedIntakeModel(), getDisplayedButtons(), true))
                .add(new VerifyIntakeButtonsDisplayedFeature(getExpectedIntakeModel(), getHiddenButtons(), false))
                .add(new VerifyIntakeButtonsEnabledFeature(getExpectedIntakeModel(), getEnabledButtons(), true))
                .add(new VerifyIntakeButtonsEnabledFeature(getExpectedIntakeModel(), getDisabledButtons(), false))
                .add(new VerifyIsRedactedCheckboxEnabledFeature(getExpectedIntakeModel(), List.of(sdDto), false))
                .add(new VerifyIsTranslationRequiredCheckboxEnabledFeature(getExpectedIntakeModel(), List.of(sdDto), false))
                .add(new VerifyCsrFormEditableFeature(getExpectedIntakeModel(), false))
                .add(new VerifyComparisonAndCaseCreationNotAvailableFeature(getExpectedIntakeModel()))
                .trigger();
    }

    private InboxComponentModel getExpectedIntakeModel() {
        return InboxComponentModel.builder()
                .itemStatus(status)
                .build()
                .editOf(intake);
    }

    private List<Button> getDisplayedButtons() {
        if (ENV.getRelease().equalsIgnoreCase("2020R3")) {
            return List.of(ARCHIVE, NEW_TASK);
        } else {
            return List.of(ARCHIVE, NEW_TASK, COMMENT);
        }
    }

    private List<Button> getHiddenButtons() {
        if (ENV.getRelease().equalsIgnoreCase("2020R3")) {
            return List.of(COMMENT, CREATE_NEW_CASE, ON_HOLD, MARK_AS_INVALID);
        } else {
            return List.of(CREATE_NEW_CASE, ON_HOLD, MARK_AS_INVALID);
        }
    }

    private List<Button> getEnabledButtons() {
        return List.of(DUPLICATE_SEARCH);
    }

    private List<Button> getDisabledButtons() {
        return List.of(UPLOAD);
    }
}