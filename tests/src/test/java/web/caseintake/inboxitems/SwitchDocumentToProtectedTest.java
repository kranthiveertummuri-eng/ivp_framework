package web.caseintake.inboxitems;

import data.dto.SDDto;
import data.enums.caseintake.ItemStatus;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.SwitchDocumentToProtectedFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class SwitchDocumentToProtectedTest extends CIBaseWebTest {

    private InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-27725"), @TmsLink("ELEM-27936")})
    @Description("Inbox status \"Affiliate Intake\" -> \"Protected\" toggle is available for switching" +
            "Inbox status \"Affiliate Intake\" -> Switch off \"Protected\" toggle -> " +
            "\"Protected\" toggle = FALSE for this document")
    @Test(enabled = false)
    public void switchDocumentToProtectedTest() {
        inbox = InboxItemsHelper.InboxItem.createAffiliateEmailInboxItem();
        //user deprecated
//        UserModel affiliateIntakeUserModel = new ConsumerUserDataRepo().getItAffiliateIntakeUser_1();
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
//        add(new ChangeOwnerFromRecordFeature(inbox, affiliateIntakeUserModel.getUserFullName()))
        add(new SwitchDocumentToProtectedFeature(getExpectedModel(), sdDto))
                .add(new VerifyInboxHeaderFeature(getExpectedModel()));
//                .trigger(affiliateIntakeUserModel);
    }

    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.AFFILIATE_INTAKE)
                .build()
                .editOf(inbox);
    }
}
