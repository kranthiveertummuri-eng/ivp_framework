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

public class VerifyTaskPriorityTest extends CIBaseWebTest {

    private final String SUBJECT = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-90845"), @TmsLink("ELEM-90862")})
    @Description("CI | Intake item | Create new Task -> Priority field should be blank -> " +
            "Error message should be displayed")
    @Test
    public void verifyTaskPriorityFieldTest() {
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
