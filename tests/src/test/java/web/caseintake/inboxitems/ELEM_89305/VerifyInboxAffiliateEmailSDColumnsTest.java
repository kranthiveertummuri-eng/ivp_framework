package web.caseintake.inboxitems.ELEM_89305;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySDTableColumnsFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyInboxAffiliateEmailSDColumnsTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-89558"),@TmsLink("ELEM-77747")})
    @Description("CI - IT Affiliate BU -> Inbox item -> Source Documents -> Column Order")
    @Test(groups = {"ELEM-89558","ELEM-77747", "SanityV7", "SDTable"}, enabled = false)
    public void verifyInboxSDAffiliateColumnOrderTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createAffiliateEmailInboxItem();

        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
        add(new VerifySDTableColumnsFeature(inbox, sdDto, getEmailAffiliateColumns()))
                .add(new ChangeOwnerFromRecordFeature(inbox, AppUser.IT_AFFILIATE_USER.getName()))
                .add(new VerifySDTableColumnsFeature(inbox, sdDto, getEmailAffiliateColumns()))
                .trigger(AppUser.IT_AFFILIATE_USER);
    }

    private List<String> getEmailAffiliateColumns() {
        return List.of("Preview",
                "Protected",
                "Storage File Type",
                "File Name",
                "Created Date",
                "Is Redacted",
                "Document Validity",
                "Invalid Reason");
    }
}
