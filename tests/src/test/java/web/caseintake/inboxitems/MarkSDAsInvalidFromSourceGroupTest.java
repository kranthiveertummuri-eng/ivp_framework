package web.caseintake.inboxitems;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.MarkSDAsInvalidFromSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SwitchDocumentToProtectedFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS1;
import static utils.FileUtil.getSdModelByFileName;

public class MarkSDAsInvalidFromSourceGroupTest extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-11060"), @TmsLink("ELEM-11080"), @TmsLink("ELEM-11122")})
    @Description("Possibility to mark as invalid the Source Document with \"Document Status\" != \"In Progress\" via " +
            "action button \"Mark as Invalid\"")
    @Test(groups = {"ELEM-11060", "ELEM-11080", "ELEM-11122", "Sanity", "SanityV7"})
    public void markSDAsInvalidFromSourceGroupTest() {
        inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        SDDto sdDto1 = getSdModelByFileName(DUMMY_CIOMS);
        SDDto sdDto2 = getSdModelByFileName(DUMMY_CIOMS1);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkSDAsInvalidFromSourceGroupFeature(inbox, sdDto1))
                .add(new MarkSDAsInvalidFromSourceGroupFeature(inbox, sdDto2))
                .add(new VerifyInboxHeaderFeature(getExpectedInbox()))
                .trigger();
    }

    private InboxComponentModel getExpectedInbox() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.INVALID)
                .build()
                .editOf(inbox);
    }
}
