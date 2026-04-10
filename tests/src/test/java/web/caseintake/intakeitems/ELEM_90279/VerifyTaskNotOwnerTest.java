package web.caseintake.intakeitems.ELEM_90279;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.TaskComponentModel;
import data.picklists.TaskPriority;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPriorityErrorFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyTaskWorkListFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyTaskNotOwnerTest extends CIBaseWebTest {

    private final String SUBJECT = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-90866")})
    @Description("CI | Intake item | Click on the 'New Task' button from the multifunctional button-> " +
            "Change the 'Assignee user' of task to another User -> Create task and verify the Owner of task")
    @Test
    public void verifyTaskNotOwnerTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new VerifyPriorityErrorFeature(intake, getTaskModel()))
                .add(new VerifyTaskWorkListFeature(getTaskModel()))
                .trigger();
    }

    private TaskComponentModel getTaskModel() {
        return TaskComponentModel.builder()
                .subject(SUBJECT)
                .priority(TaskPriority.MEDIUM)
                .assignedUser(AppUser.US_GLOBAL_INTAKE_USER_2.getName())
                .build();
    }
}
