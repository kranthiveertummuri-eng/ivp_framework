package web.caseintake.inboxitems.ELEM_154288;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.RandomUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.StorageFileName.*;
import static utils.E2bFormUtil.*;
import static utils.FileUtil.getFileByName;

public class VerifyRetryOptionForAutoIntakeCreationFailureTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-159070")})
    @Description("E2B | Auto Intake creation failure | Verify the user is not getting the Retry option in case of any data errors")
    @Test(groups = {"ELEM-159070", "SanityV7", "Formal"})
    public void verifyRetryOptionForAutoIntakeCreationFailureTest() {
        File inputFile = getUniqueE2bR2NewForm();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName(inputFile.getName());
        File renamedFile = new File(String.format("target/%s.xml", RandomUtil.getRandomString()));
        file.renameTo(renamedFile);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .trigger();

        Selenide.sleep(30000);
        InboxComponentModel duplicateInbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(renamedFile);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(duplicateInbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new VerifyInboxHeaderFeature(getHeaderModel(ItemStatus.DUPLICATE,DocumentExtractionStatusCIIB.COMPLETE, duplicateInbox)))
                .add(new VerifySgAndAcceptAllFeature(false, false))
                .triggerWithoutLogin();

        File dtdXsdfile = getUniqueE2bR2PlusForm(StorageFileName.R2_PLUS_DTD_XSD_EXCEPTION);
        InboxComponentModel dtdXsdInboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(dtdXsdfile);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(dtdXsdInboxItemModel, DocumentExtractionStatusCIIB.XML_VAL_FAILED, UserType.STANDARD_USER))
                .add(new VerifyInboxHeaderFeature(getHeaderModel(ItemStatus.INVALID, DocumentExtractionStatusCIIB.E2B_DTD_XSD_VALIDATION_FAILED, dtdXsdInboxItemModel)))
                .add(new VerifySgAndAcceptAllFeature(false, false))
                .triggerWithoutLogin();
        File dvrInputFile = getUniqueE2bPviForm(E2B_R2_PVI_DVR_FAILURE);
        InboxComponentModel dvrInboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(dvrInputFile);
        add(new ChangeOwnerFromRecordFeature(dvrInboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(dvrInboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new VerifyInboxHeaderFeature(getHeaderModel(ItemStatus.IN_PROGRESS, DocumentExtractionStatusCIIB.COMPLETE, dvrInboxItemModel)))
                .add(new VerifySgAndAcceptAllFeature(true, false))
                .triggerWithoutLogin();
    }

    private InboxComponentModel getHeaderModel(ItemStatus itemStatus, DocumentExtractionStatusCIIB documentExtractionStatusCIIB, InboxComponentModel inboxItemModel) {
        return InboxComponentModel.builder()
                .itemStatus(itemStatus)
                .documentProcessingStatus(documentExtractionStatusCIIB)
                .build()
                .editOf(inboxItemModel);
    }
}
