package web.caseintake.smokeconfluence;

import data.enums.AppUser;
import data.picklists.ArchiveJustificationSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.ArchiveIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.UnarchiveIntakeFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import utils.EnumUtil;
import web.caseintake.CIBaseWebTest;

public class ArchiveUnarchiveTest extends CIBaseWebTest {

    @TmsLink("3")
    @Description("Archive/Unarchive record")
    @Test
    public void archiveUnarchiveTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        ArchiveJustificationSnowflake justification = EnumUtil.getRandomEnumExclude(ArchiveJustificationSnowflake.class, ArchiveJustificationSnowflake.OTHER);
        add(new ArchiveIntakeFeature(intakeItemModel, justification, false, AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakeItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UnarchiveIntakeFeature(intakeItemModel, AppUser.US_GLOBAL_INTAKE_USER_1))
                .trigger();
    }
}
