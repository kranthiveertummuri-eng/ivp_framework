package web.caseintake.intakeitems.ELEM_143719;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ArchiveJustificationSnowflake;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseintake.listviews.VerifyInvalidJustificationColumnValueFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.ItemsCategory.ARCHIVED;
import static data.enums.caseintake.ItemsCategory.GENERAL;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class E2bIntakeArchiveTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-144984")})
    @Description("[U] Case Intake | Archive Worklist | E2B intake | Verify User is able to Unarchive records")
    @Test(groups = {"ELEM-144984", "SanityV7", "Formal", "V7.2"})
    public void e2bIntakeArchiveTest() {
        File inputfile = getUniqueE2bR2Form();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .trigger();
        InboxComponentModel intakeItemModel = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.STANDARD_USER);
        add(new ArchiveIntakeFeature(intakeItemModel, ArchiveJustificationSnowflake.QUERIES_PRODUCT_COMPLAINTS, true, AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new SearchForIntakeFeature(intakeItemModel, GENERAL, false))
                .add(new SearchForIntakeFeature(intakeItemModel, ARCHIVED, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intakeItemModel.getIntakeItem(), UIStrings.JUSTIFICATION, ArchiveJustificationSnowflake.QUERIES_PRODUCT_COMPLAINTS.getLabelLocalized()))
                .add(new VerifyIntakeListViewColumnsFeature(ARCHIVED, getColumnList()))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakeItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UnarchiveIntakeFeature(intakeItemModel, AppUser.US_GLOBAL_INTAKE_USER_1))
                .add(new SearchForIntakeFeature(intakeItemModel, GENERAL, true))
                .add(new SearchForIntakeFeature(intakeItemModel, ARCHIVED, false))
                .triggerWithoutLogin();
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