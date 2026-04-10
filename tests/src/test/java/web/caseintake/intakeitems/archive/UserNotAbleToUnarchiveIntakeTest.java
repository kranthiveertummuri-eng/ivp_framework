package web.caseintake.intakeitems.archive;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ArchiveJustificationSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.ArchiveIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyUserNotAbleToUnarchiveIntakeFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.EnumUtil;
import web.caseintake.CIBaseWebTest;

public class UserNotAbleToUnarchiveIntakeTest extends CIBaseWebTest {
    @TmsLinks(@TmsLink("ELEM-48520"))
    @Description("Verify user is able to unarchive Intake record")
    @Test(groups = {"Archive"})
    public void userNotAbleToUnarchiveIntakeTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        ArchiveJustificationSnowflake justification = EnumUtil.getRandomEnumExclude(ArchiveJustificationSnowflake.class, ArchiveJustificationSnowflake.OTHER);
        add(new ArchiveIntakeFeature(intakeItemModel, justification, false, AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakeItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyUserNotAbleToUnarchiveIntakeFeature(intakeItemModel))
                .trigger();
    }
}
