package web.caseintake.intakeitems.ELEM_88832;

import data.enums.caseintake.ItemStatus;
import data.models.IntakeStatusModel;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBellNotificationFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import repository.intake.ConsumerIntakeRecordDataRepo;
import web.caseintake.CIBaseWebTest;

public class VerifyBellNotificationForErrorCaseTest extends CIBaseWebTest {

    private InboxComponentModel intake;

    @TmsLinks({@TmsLink("ELEM-91611")})
    @Description("Full IVP mode | Intake record with Status = \"In progress\" -> Case NOT Created ->" +
            " Bell Notification is displayed with the appropriate details")
    @Test(groups = {"Regression"})
    public void verifyBellNotificationForErrorCaseTest() {
        intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        new ConsumerIntakeRecordDataRepo().updateIntakeStatus(getIntakeStatusModel());
        String notificationMessage = String.format("Your request for case creation from %s was unsuccessful.", intake.getIntakeItem());
        add(new VerifyBellNotificationFeature(intake, notificationMessage))
                .trigger();
    }

    private IntakeStatusModel getIntakeStatusModel() {
        return IntakeStatusModel.builder()
                .intakeName(intake.getIntakeItem())
                .intakeStatus(ItemStatus.ERROR_CASE_NOT_CREATED)
                .safetyCaseId("")
                .build();
    }
}
