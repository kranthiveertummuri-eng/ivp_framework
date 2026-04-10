package web.caseintake.intakeitems.ELEM_143719;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.picklists.ArchiveJustificationSnowflake;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseintake.listviews.VerifyInvalidJustificationColumnValueFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.ItemsCategory.ARCHIVED;
import static data.enums.caseintake.ItemsCategory.GENERAL;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class EmailIntakeArchiveTest extends CIBaseWebTest {

    SDDto sdDto;
    @TmsLinks({@TmsLink("ELEM-145025")})
    @Description("[U] Case Intake | Archive Worklist | Email intake | Verify User is able to Unarchive records")
    @Test(groups = {"ELEM-145025", "Formal", "Regression", "V7.2"})
    public void emailIntakeArchiveTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .trigger();
        InboxComponentModel intakeItemModel = SOQLHelpers.getIntakeFromInboxId(inbox, UserType.STANDARD_USER);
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