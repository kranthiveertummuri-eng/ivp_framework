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

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.SourceGroup.UNGROUPED_DOCUMENTS;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class DeleteSourceGroupTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-6541"))
    @Description("A Safety user deleted a Source Group from the \"Source Groups\" component via clicking \"OK\" " +
            "button in Pop-Up window")
    @Test
    public void deleteSourceGroupTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, sdDto.getFileName()))
                .add(new DeleteSourceGroupFeature(inbox, GROUP1))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, UNGROUPED_DOCUMENTS, List.of(sdDto.getFileName()), true))
                .trigger();
    }
}

