package web.caseintake.intakeitems.ELEM_143467;


import data.constans.UIStrings;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import domain.web.featuresimpl.caseintake.intakeitems.SearchForIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeListViewColumnsFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyInvalidJustificationColumnValueFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.ItemsCategory.GENERAL;
import static data.enums.caseintake.ItemsCategory.INVALID;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class EmailIntakeInvalidTest extends CIBaseWebTest {
    SDDto sdDto;

    @TmsLinks({@TmsLink("ELEM-139476"), @TmsLink("ELEM-142610")})
    @Description("[U] Case Intake | Full IVP - True | Email Intake |Verify New Columns into invalid worklist in Case intake app")
    @Test(groups = {"ELEM-139476", "Regression", "SmokeV7", "Formal", "V7.2"})
    public void emailIntakeInvalidTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inbox, UserType.STANDARD_USER);
        add(new MarkIntakeInvalidFeature(intake, InboxInvalidReason.PATIENT_INFORMATION_MISSING))
                .add(new SearchForIntakeFeature(intake, GENERAL, false))
                .add(new SearchForIntakeFeature(intake, INVALID, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(intake.getIntakeItem(), UIStrings.JUSTIFICATION, InboxInvalidReason.PATIENT_INFORMATION_MISSING.getName()))
                .add(new VerifyInvalidJustificationColumnValueFeature(intake.getIntakeItem(), "Invalidated By", AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new VerifyIntakeListViewColumnsFeature(INVALID, getColumnList()))
                .triggerWithoutLogin();
    }

    private List<String> getColumnList() {
        return List.of(UIStrings.INTAKE_ITEM_NO,
                UIStrings.ASSIGNEE,
                UIStrings.INVALID_DATE,
                UIStrings.INVALID_BY,
                UIStrings.SOURCE_OF_CASE,
                UIStrings.CASE_CATEGORY,
                UIStrings.LOCAL_RECEIPT_DATE,
                UIStrings.REPORTER_COUNTRY,
                UIStrings.MANUFACTURER_RECEIPT_DATE,
                UIStrings.JUSTIFICATION,
                UIStrings.RECORD_BU);
    }
}