package web.caseintake.inboxitems.ELEM_104710;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.MDNStatusSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SendAndValidateMDNStatusFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.RandomUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static utils.E2bFormUtil.getUniqueE2bR2PlusForm;
import static utils.FileUtil.getFileByName;

public class AcceptGroupR2PlusDuplicateInboxAndVerifyACKAndMDNReceivedStatusTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel1;
    InboxComponentModel inboxItemModel2;

    @TmsLinks({@TmsLink("ELEM-101926")})
    @Description("E2B | R2 PLUS | Decoded Viewer | Duplicate inbox -> NACK | MDN Error | Decoded NACK report is opened in a new SF tab")
    @Test
    public void acceptGroupR2PlusDuplicateInboxAndVerifyACKAndMDNReceivedStatus() {
        File inputFile = getUniqueE2bR2PlusForm();
        inboxItemModel1 = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName((inboxItemModel1.getFileName()).replace("_utf8", ""));
        File renameFile = new File(String.format("target/%s.xml", RandomUtil.getRandomString()));
        file.renameTo(renameFile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel1, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                //.add(new WaitUntilInboxProcessedFeature(inboxItemModel1, getSDModel()))
                .trigger();
        inboxItemModel2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(renameFile);
        Selenide.sleep(20000);
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel2, ACKStatus.NEGATIVE_ACK.getName()))
                .add(new SendAndValidateMDNStatusFeature(inboxItemModel2, MDNStatusSnowflake.MDN_ERROR))
                .triggerWithoutLogin();
    }
}