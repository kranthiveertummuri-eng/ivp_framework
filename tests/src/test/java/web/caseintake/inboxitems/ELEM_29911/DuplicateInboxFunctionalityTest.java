package web.caseintake.inboxitems.ELEM_29911;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.GetAS2DocProcessingResultsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyDuplicateInboxFunctionalityFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.ItemStatus.IN_PROGRESS;
import static data.enums.caseintake.StorageFileName.DUMMY_E2B_REPORTS_CONTAINER;
import static utils.FileUtil.getSdModelByFileName;
import static web.caseintake.helpers.DocProcessingHelper.getDuplicateRequest;


public class DuplicateInboxFunctionalityTest extends CIBaseWebTest {
    private InboxComponentModel inbox;

    @TmsLinks(@TmsLink("ELEM-30999"))
    @Description("Inbox Item page layout with \"AS2 Gateway\" channel and \"Status\" = \"Duplicate\" -> " +
            "restriction of all actions for Inbox record")
    @Test
    public void duplicateInboxFunctionalityTest() {
        inbox = InboxItemsHelper.InboxItem.createAS2InboxItem();
        SDDto sdDto = getSdModelByFileName(DUMMY_E2B_REPORTS_CONTAINER);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new GetAS2DocProcessingResultsFeature(getInbox(), getDuplicateRequest(inbox.getId())))
                .add(new VerifyDuplicateInboxFunctionalityFeature(getInbox(), sdDto))
                .trigger();
    }

    private InboxComponentModel getInbox() {
        return InboxComponentModel.builder()
                .itemStatus(IN_PROGRESS)
                .build()
                .editOf(inbox);
    }
}
