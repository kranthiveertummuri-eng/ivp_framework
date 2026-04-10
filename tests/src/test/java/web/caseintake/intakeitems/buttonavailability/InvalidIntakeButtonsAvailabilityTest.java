package web.caseintake.intakeitems.buttonavailability;

import data.enums.caseintake.Button;
import domain.web.featuresimpl.caseintake.intakeitems.UpdateIntakeStatusViaApiFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyComparisonAndCaseCreationNotAvailableFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeButtonsDisplayedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeButtonsEnabledFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.Button.*;
import static data.enums.caseintake.ItemStatus.INVALID;
import static helpers.EnvironmentHelper.ENV;

public class InvalidIntakeButtonsAvailabilityTest extends CIBaseWebTest {
    private InboxComponentModel intake;

    @TmsLinks({@TmsLink("ELEM-40386"), @TmsLink("ELEM-40388"), @TmsLink("ELEM-40443")})
    @Description("Intake page layout with Status = Invalid -> Disabled/Hidden/Enabled buttons")
    @Test
    public void verifyInvalidIntakeButtonsAvailabilityTest() {
        intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new UpdateIntakeStatusViaApiFeature(intake, INVALID))
                .add(new VerifyIntakeButtonsDisplayedFeature(getExpectedIntakeModel(), getDisplayedButtons(), true))
                .add(new VerifyIntakeButtonsDisplayedFeature(getExpectedIntakeModel(), getHiddenButtons(), false))
                .add(new VerifyIntakeButtonsEnabledFeature(getExpectedIntakeModel(), getEnabledButtons(), true))
                .add(new VerifyComparisonAndCaseCreationNotAvailableFeature(getExpectedIntakeModel()))
                .trigger();
    }

    private InboxComponentModel getExpectedIntakeModel() {
        return InboxComponentModel.builder()
                .itemStatus(INVALID)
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
}