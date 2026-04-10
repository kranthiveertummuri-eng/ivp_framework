package web.caseintake.intakeitems.buttonavailability;

import data.enums.caseintake.Button;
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
import static data.enums.caseintake.ItemStatus.NEW_CASE_CREATED;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static helpers.EnvironmentHelper.ENV;
import static utils.FileUtil.getSdModelByFileName;

public class NewCaseCreatedButtonsAvailabilityTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-40047")})
    @Description("Intake Status = New Case Created -> Verify buttons availability")
    @Test
    public void verifyNewCaseCreatedButtonsAvailabilityTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItemWithAllSections();
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
        add(new UpdateIntakeStatusViaApiFeature(intake, NEW_CASE_CREATED))
                .add(new VerifyIntakeButtonsDisplayedFeature(intake, getDisplayedButtons(), true))
                .add(new VerifyIntakeButtonsDisplayedFeature(intake, getHiddenButtons(), false))
                .add(new VerifyIntakeButtonsEnabledFeature(intake, getDisabledButtons(), false))
                .add(new VerifyIsRedactedCheckboxEnabledFeature(intake, List.of(sdDto), false))
                .add(new VerifyIsTranslationRequiredCheckboxEnabledFeature(intake, List.of(sdDto), false))
                .add(new VerifyCsrFormEditableFeature(intake, false))
                .trigger();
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

    private List<Button> getDisabledButtons() {
        return List.of(UPLOAD, DUPLICATE_SEARCH);
    }
}