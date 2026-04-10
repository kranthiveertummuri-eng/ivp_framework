package web.caseintake.inboxitems.ELEM_29911;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.GetAS2DocProcessingResultsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyActionButtonExist;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static web.caseintake.helpers.DocProcessingHelper.getDuplicateRequest;

public class MarkDuplicateInboxAsInvalidTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-31000"))
    @Description("Verify \"Mark as Invalid\" button is not visible in Inbox Item page layout with \"AS2 Gateway\" " +
            "channel and \"Status\" = \"Duplicate\"")
    @Test
    public void markDuplicateInboxAsInvalidTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createAS2InboxItem();
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new GetAS2DocProcessingResultsFeature(inbox, getDuplicateRequest(inbox.getId())))
                .add(new VerifyActionButtonExist(inbox, false))
                .trigger();
    }
}
