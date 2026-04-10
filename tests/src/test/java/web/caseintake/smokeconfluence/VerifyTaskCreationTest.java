package web.caseintake.smokeconfluence;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.TaskComponentModel;
import data.picklists.TaskPriority;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPriorityErrorFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyTaskWorkListFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyTaskCreationTest extends CIBaseWebTest {

    private final String SUBJECT = RandomString.make(5);

    @TmsLink("26")
    @Description("Verify Task")
    @Test
    public void verifyTaskCreationTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new VerifyPriorityErrorFeature(intake, getTaskModel()))
                .add(new VerifyTaskWorkListFeature(getTaskModel().editOf(TaskComponentModel.builder().assignedUser(AppUser.US_GLOBAL_INTAKE_USER_1.getName()).build())))
                .trigger();
    }

    private TaskComponentModel getTaskModel() {
        return TaskComponentModel.builder()
                .subject(SUBJECT)
                .priority(TaskPriority.MEDIUM)
                .build();
    }
}
