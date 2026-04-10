package web.caseintake.inboxitems;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.picklists.DocumentExtractionStatusCIIB.NOT_STARTED;

public class RemoveDocFromSGAfterDocStatusChangedToInProgressTest extends CIBaseWebTest {
    @TmsLinks(@TmsLink("ELEM-6592"))
    @Description("A Source Document record automatically removed from Source Group after the " +
            "\"Document Extraction: Status\" of such record was changed to the value \"In Progress\"")
    @Test
    public void removeDocFromSGAfterDocStatusChangedToInProgressTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, getSDModel()))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, getSDModel().getFileName()))
                .add(new SendDocumentForProcessingFeature(inbox, getSDModel()))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP1, List.of(getSDModel().getFileName()), false))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_CIOMS.getName())
                .documentStatus(NOT_STARTED.getName())
                .build();
    }
}
