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
import static data.enums.caseintake.StorageFileName.TAKEDA;
import static utils.FileUtil.getSdModelByFileName;

public class MarkSDAsRedactedTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-11566"), @TmsLink("ELEM-28290"), @TmsLink("ELEM-27718"), @TmsLink("ELEM-27640")})
    @Description("Enable the check-box \"Is Redacted\" in the SD grid on the Inbox page layout for manual editing " +
            "by user if Inbox \"Status\" = \"In Progress\"")
    @Test
    public void markSDAsRedactedTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxTakedaItem();
        SDDto sdDto = getSdModelByFileName(TAKEDA);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new VerifySourceGroupIsEmptyFeature(inbox, GROUP1))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new VerifyDocPresentInSourceGroupFeature(inbox, UNGROUPED_DOCUMENTS, List.of(sdDto.getFileName()), true))
                .add(new MarkSDAsRedactedFeature(inbox, sdDto))
                .trigger();
    }
}
