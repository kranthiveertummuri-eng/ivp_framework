package web.caseintake.intakeitems.ELEM_143719;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.picklists.ArchiveJustificationSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseintake.listviews.VerifyInvalidJustificationColumnValueFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.ItemsCategory.ARCHIVED;
import static data.enums.caseintake.ItemsCategory.GENERAL;

public class ManualIntakeArchiveTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-144358")})
    @Description("[U] Case Intake | Archive Worklist | Manual Intake | User is able to Unarchive records")
    @Test(groups = {"ELEM-144358", "Regression", "Formal", "V7.2"})
    public void manualIntakeArchiveTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new ArchiveIntakeFeature(intakeItemModel, ArchiveJustificationSnowflake.QUERIES_PRODUCT_COMPLAINTS, true, AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new SearchForIntakeFeature(intakeItemModel, GENERAL, false))
                .add(new SearchForIntakeFeature(intakeItemModel, ARCHIVED, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intakeItemModel.getIntakeItem(), UIStrings.JUSTIFICATION, ArchiveJustificationSnowflake.QUERIES_PRODUCT_COMPLAINTS.getLabelLocalized()))
                .add(new VerifyIntakeListViewColumnsFeature(ARCHIVED, getColumnList()))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakeItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UnarchiveIntakeFeature(intakeItemModel, AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new SearchForIntakeFeature(intakeItemModel, GENERAL, true))
                .add(new SearchForIntakeFeature(intakeItemModel, ARCHIVED, false))
                .trigger();
    }
    private List<String> getColumnList() {
        return List.of("Intake Item #",
                "Archived",
                "Source of Case",
                "Assignee",
                "Created Date",
                "Date Archived",
                UIStrings.JUSTIFICATION);
    }
}