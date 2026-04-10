package web.caseintake.smokeconfluence;

import data.enums.caseintake.Button;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeAsInvalidOtherFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCsrFormEditableFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeButtonsEnabledFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.Button.UPLOAD;
import static data.enums.caseintake.ItemStatus.INVALID;

public class MarkIntakeInvalidTest extends CIBaseWebTest {
    private InboxComponentModel intake;

    @TmsLink("14")
    @Description("Verify mark intake as Invalid")
    @Test
    public void verifyMarkIntakeInvalidTest() {
        intake = IntakeItemsHelper.IntakeItem.createIntakeItemWithAllSections();
        add(new MarkIntakeAsInvalidOtherFeature(intake))
                .add(new VerifyIntakeButtonsEnabledFeature(getExpectedIntakeModel(), getDisabledButtons(), false))
                .add(new VerifyCsrFormEditableFeature(getExpectedIntakeModel(), false))
                .trigger();
    }

    private InboxComponentModel getExpectedIntakeModel() {
        return InboxComponentModel.builder()
                .itemStatus(INVALID)
                .build()
                .editOf(intake);
    }

    private List<Button> getDisabledButtons() {
        return List.of(UPLOAD);
    }
}