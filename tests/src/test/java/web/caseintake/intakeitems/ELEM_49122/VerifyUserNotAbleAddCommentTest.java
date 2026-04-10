package web.caseintake.intakeitems.ELEM_49122;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ArchiveJustificationSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.ArchiveIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeCommentValueFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.EnumUtil;
import web.caseintake.CIBaseWebTest;

public class VerifyUserNotAbleAddCommentTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-50255"))
    @Description("Verify user is not able to add or update comment to archived Intake record")
    @Test
    public void verifyUserNotAbleAddCommentTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new ArchiveIntakeFeature(intakeItemModel, EnumUtil.getRandomEnumExclude(ArchiveJustificationSnowflake.class, ArchiveJustificationSnowflake.OTHER), false, AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakeItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyIntakeCommentValueFeature(intakeItemModel, "", true))
                .trigger();
    }
}