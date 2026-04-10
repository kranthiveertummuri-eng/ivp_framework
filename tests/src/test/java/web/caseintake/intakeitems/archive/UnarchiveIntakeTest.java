package web.caseintake.intakeitems.archive;

import data.enums.AppUser;
import data.picklists.ArchiveJustificationSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.ArchiveIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.UnarchiveIntakeFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import utils.EnumUtil;
import web.caseintake.CIBaseWebTest;

public class UnarchiveIntakeTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-48375"), @TmsLink("ELEM-48533"), @TmsLink("ELEM-48536")})
    @Description("Verify user is able to unarchive Intake record")
    @Test(groups = {"Archive", "Sanity", "SanityV7", "Intake", "ELEM-48375", "ELEM-48533", "ELEM-48536"})
    public void unarchiveIntakeTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        ArchiveJustificationSnowflake justification = EnumUtil.getRandomEnumExclude(ArchiveJustificationSnowflake.class, ArchiveJustificationSnowflake.OTHER);
        add(new ArchiveIntakeFeature(intakeItemModel, justification, false, AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakeItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UnarchiveIntakeFeature(intakeItemModel, AppUser.US_GLOBAL_INTAKE_USER_1))
                .trigger();
    }
}
