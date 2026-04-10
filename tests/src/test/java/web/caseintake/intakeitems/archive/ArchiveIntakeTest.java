package web.caseintake.intakeitems.archive;

import data.enums.AppUser;
import data.picklists.ArchiveJustificationSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.ArchiveIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCsrFormEditableFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import utils.EnumUtil;
import web.caseintake.CIBaseWebTest;

public class ArchiveIntakeTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-48366"), @TmsLink("ELEM-48365"), @TmsLink("ELEM-48363")})
    @Description("Verify user is able to archive Intake record")
    @Test(groups = {"Archive"})
    public void archiveIntakeTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItemWithAllSections();
        ArchiveJustificationSnowflake justification = EnumUtil.getRandomEnumExclude(ArchiveJustificationSnowflake.class, ArchiveJustificationSnowflake.OTHER);
        add(new ArchiveIntakeFeature(intakeItemModel, justification, true, AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new VerifyCsrFormEditableFeature(intakeItemModel, false))
                .trigger();
    }
}
