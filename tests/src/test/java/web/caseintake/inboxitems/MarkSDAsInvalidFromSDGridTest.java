package web.caseintake.inboxitems;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.MarkSDAsInvalidFromSDGridFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SwitchDocumentToProtectedFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.ItemStatus.IN_PROGRESS;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class MarkSDAsInvalidFromSDGridTest extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-11279"), @TmsLink("ELEM-11276")})
    @Description("Possibility to mark as invalid the Source Document with \"Document Status\" != \"In Progress\" via " +
            "action button \"Mark as Invalid\"")
    @Test
    public void markSDAsInvalidFromSDGridTest() {
        inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        SDDto sdDto1 = getSdModelByFileName(DUMMY_CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(getInbox(), sdDto1))
                .add(new MarkSDAsInvalidFromSDGridFeature(getInbox(), sdDto1))
                .trigger();
    }

    private InboxComponentModel getInbox() {
        return InboxComponentModel.builder()
                .itemStatus(IN_PROGRESS)
                .build()
                .editOf(inbox);
    }
}
