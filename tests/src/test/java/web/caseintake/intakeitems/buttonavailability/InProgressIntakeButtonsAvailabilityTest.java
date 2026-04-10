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
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class InProgressIntakeButtonsAvailabilityTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-29586"), @TmsLink("ELEM-6718")})
    @Description("Verify availability of buttons on Intake record with status In Progress")
    @Test
    public void verifyInProgressIntakeButtonsAvailabilityTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItemWithAllSections();
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
        add(new VerifyIntakeButtonsDisplayedFeature(intakeItemModel, getDisplayedButtons(), true))
                .add(new VerifyIntakeButtonsEnabledFeature(intakeItemModel, getEnabledButtons(), true))
//                .add(new VerifyIsRedactedCheckboxEnabledFeature(intakeItemModel, List.of(sdModel), true))
//                .add(new VerifyIsTranslationRequiredCheckboxEnabledFeature(intakeItemModel, List.of(sdModel), true))
                .add(new VerifyCsrFormEditableFeature(intakeItemModel, true))
                .trigger();
    }

    private List<Button> getDisplayedButtons() {
        return List.of(ARCHIVE, COMMENT, CREATE_NEW_CASE, ON_HOLD, MARK_AS_INVALID, NEW_TASK);
    }

    private List<Button> getEnabledButtons() {
        return List.of(UPLOAD, DUPLICATE_SEARCH, EDIT);
    }
}