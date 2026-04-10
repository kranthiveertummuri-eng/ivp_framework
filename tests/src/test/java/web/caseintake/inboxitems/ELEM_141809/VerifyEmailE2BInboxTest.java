package web.caseintake.inboxitems.ELEM_141809;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyInvalidJustificationColumnValueFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.E2bFormUtil.getUniqueE2bR2Form;
import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class VerifyEmailE2BInboxTest extends CIBaseWebTest {
    private static final String CIOMS_FILE_NAME = "Cioms_dd_MMM_yyyy.pdf";
    private static File e2bR2File = null;
    private static File e2bR3File = null;
    private InboxComponentModel r2InboxItemModel;
    private InboxComponentModel r3InboxItemModel;

    @TmsLinks({@TmsLink("ELEM-146034")})
    @Description("UAT | Inbox | Verify E2B inbox created while sending R2/R3 and pdf Files through Email process respectively")
    @Test(groups = {"ELEM-146034", "V7.2", "UAT"})
    public void verifyEmailE2BInboxTest() {
        e2bR2File =getUniqueE2bR2Form(StorageFileName.E2B_R2);
        r2InboxItemModel = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(e2bR2File, FileUtil.getFileFromEmailAttachmentsByName(CIOMS_FILE_NAME));
        add(new SearchForInboxFeature(r2InboxItemModel, ItemsCategory.GENERAL, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(r2InboxItemModel.getInboxItem(), "Source of Case", "FDA-New"))
                .add(new VerifyInvalidJustificationColumnValueFeature(r2InboxItemModel.getInboxItem(), "Channel", "Email E2B"))
                .add(new ChangeOwnerFromRecordFeature(r2InboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(r2InboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptSourceGroupFeature(r2InboxItemModel, GROUP1))
                .trigger();
        InboxComponentModel r2Intake = SOQLHelpers.getIntakeFromInboxId(r2InboxItemModel, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(r2Intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(r2Intake))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(r2InboxItemModel, ACKStatus.POSITIVE_ACK.getName(), UserType.STANDARD_USER))
                .triggerWithoutLogin();
        logOut();
        Selenide.closeWebDriver();
        e2bR3File =getUniqueE2bR3NewForm(StorageFileName.E2B_R3);
        r3InboxItemModel = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(e2bR3File, FileUtil.getFileFromEmailAttachmentsByName(CIOMS_FILE_NAME));
        add(new SearchForInboxFeature(r3InboxItemModel, ItemsCategory.GENERAL, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(r3InboxItemModel.getInboxItem(), "Source of Case", "GSK TEST CENTER"))
                .add(new VerifyInvalidJustificationColumnValueFeature(r3InboxItemModel.getInboxItem(), "Channel", "Email E2B"))
                .add(new ChangeOwnerFromRecordFeature(r3InboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(r3InboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new AcceptSourceGroupFeature(r3InboxItemModel, GROUP1))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        InboxComponentModel r3Intake = SOQLHelpers.getIntakeFromInboxId(r3InboxItemModel, UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(r3Intake, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(r3Intake))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(r3InboxItemModel, ACKStatus.POSITIVE_ACK.getName(), UserType.EU_STANDARD_USER))
                .triggerWithoutLogin();
    }
}
