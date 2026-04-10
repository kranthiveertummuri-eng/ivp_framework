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
import static utils.FileUtil.getSdModelByFileName;

public class AddDocumentToGroupViaDragAndDropTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-6542"), @TmsLink("ELEM-6568")})
    @Description("Source Document was moved (via drag and drop) from the \"Ungrouped Files\" section to the Source " +
            "Group section")
    @Test
    public void addDocumentToGroupViaDragAndDropTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        SDDto sdDto1 = getSdModelByFileName(DUMMY_CIOMS);
        SDDto sdDto2 = getSdModelByFileName(DUMMY_CIOMS1);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto1, sdDto2))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToGroupViaDragAndDropFeature(inbox, UNGROUPED_DOCUMENTS, sdDto1.getFileName(), GROUP1))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, GROUP1, List.of(sdDto1.getFileName()), true))
                .add(new AddDocumentToGroupViaDragAndDropFeature(inbox, GROUP1, sdDto1.getFileName(), UNGROUPED_DOCUMENTS))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, UNGROUPED_DOCUMENTS, List.of(sdDto1.getFileName()), true))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, sdDto1.getFileName()))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new VerifyDocNotPresentInSourceGroupDropdownFeature(inbox, GROUP2, sdDto1.getFileName()))
                .trigger();
    }
}
