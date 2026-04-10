package web.caseintake.inboxitems;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.SourceGroup.*;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS1;
import static data.picklists.DocumentExtractionStatusCIIB.NOT_STARTED;
import static utils.FileUtil.getSdModelByFileName;

public class MarkSDAsInvalidViaDragAndDropTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-11055"), @TmsLink("ELEM-11070")})
    @Description("Source Document was moved (via drag and drop) from the \"Ungrouped Files\" section to the " +
            "\"Invalid Documents\" section")
    @Test
    public void markSDAsInvalidViaDragAndDropTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, getSDModel1(), getSDModel2()))
                .add(new MarkSDAsInvalidViaDragAndDropFeature(inbox, UNGROUPED_DOCUMENTS, getSDModel1()))
                .add(new AddDocumentToGroupViaDragAndDropFeature(inbox, INVALID_DOCUMENTS, getSDModel1().getFileName(), UNGROUPED_DOCUMENTS))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, UNGROUPED_DOCUMENTS, List.of(getSDModel1().getFileName()), false))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToGroupViaDragAndDropFeature(inbox, INVALID_DOCUMENTS, getSDModel1().getFileName(), GROUP1))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP1, List.of(getSDModel1().getFileName()), false))
                .trigger();
    }

    private SDDto getSDModel1() {
        return SDDto.builder()
                .documentStatus(NOT_STARTED.getName())
                .build()
                .editOf(getSdModelByFileName(DUMMY_CIOMS));
    }

    private SDDto getSDModel2() {
        return SDDto.builder()
                .documentStatus(NOT_STARTED.getName())
                .build()
                .editOf(getSdModelByFileName(DUMMY_CIOMS1));
    }
}
