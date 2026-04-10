package web.caseintake.inboxitems;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SendDocumentForProcessingFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SwitchDocumentToProtectedFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySDInvalidButtonEnabledFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class MarkSDAsInvalidWithDocStatusInProgressTest extends CIBaseWebTest {
    @TmsLinks(@TmsLink("ELEM-11260"))
    @Description("Impossibility to mark as invalid the Source Document records with " +
            "\"Document Status\" = \"In Progress\" on the Inbox record page")
    @Test
    public void markSDAsInvalidWithDocStatusInProgressTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, getSDModelBeforeSendingForProcessing()))
                .add(new SendDocumentForProcessingFeature(inbox, getSDModelBeforeSendingForProcessing()))
                .add(new VerifySDInvalidButtonEnabledFeature(inbox, getSDModelAfterSendingForProcessing(), false))
                .trigger();
    }

    private SDDto getSDModelBeforeSendingForProcessing() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_CIOMS.getName())
                .build();
    }

    private SDDto getSDModelAfterSendingForProcessing() {
        return SDDto.builder()
                .fileName(getSDModelBeforeSendingForProcessing().getFileName())
                .documentStatus(DocumentExtractionStatusCIIB.IN_PROGRESS.getName())
                .build();
    }
}
