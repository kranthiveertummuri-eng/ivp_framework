package web.caseintake.smokeconfluence;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.TAKEDA;
import static utils.FileUtil.getSdModelByFileName;

public class DocumentProcessingEphesoftFlow extends CIBaseWebTest {

    private SDDto sdDto;

    @TmsLink("11")
    @Description("Document processing")
    @Test
    public void documentProcessingEphesoftFlow() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(TAKEDA);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inbox, getExtractedCIOMSModel()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .trigger();
    }

    private SDDto getExtractedCIOMSModel() {
        return SDDto.builder()
                .documentStatus("Extracted")
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }
}
