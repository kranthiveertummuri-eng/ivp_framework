package web.caseintake.smokeconfluence;

import data.enums.caseintake.ItemStatus;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.MarkInboxAsAffiliateComplete;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxStatusFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class VerifyAffiliateStatuses extends CIBaseWebTest {
    InboxComponentModel inbox;

    @TmsLink("21")
    @Description("Affiliate status verification")
    @Test
    public void verifyAffiliateStatusesTest() {
        inbox = InboxItemsHelper.InboxItem.createAffiliateEmailInboxItem();
//        User outdated, use AppUser if needed
//        UserModel user = UserHelper.UserClient.createItAffiliateIntakeSupervisorUser();
        add(new VerifyInboxStatusFeature(getAffNewModel()))
//                .add(new ChangeOwnerFromRecordFeature(inbox, user.getUserFullName()))
                .add(new VerifyInboxStatusFeature(getAffIntakeModel()))
                .add(new MarkInboxAsAffiliateComplete(inbox))
                .add(new VerifyInboxStatusFeature(getAffCompleteModel()))
                .trigger();
    }

    private InboxComponentModel getAffNewModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.AFFILIATE_NEW)
                .build()
                .editOf(inbox);
    }

    private InboxComponentModel getAffIntakeModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.AFFILIATE_INTAKE)
                .build()
                .editOf(inbox);
    }

    private InboxComponentModel getAffCompleteModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.AFFILIATE_COMPLETE)
                .build()
                .editOf(inbox);
    }
}
