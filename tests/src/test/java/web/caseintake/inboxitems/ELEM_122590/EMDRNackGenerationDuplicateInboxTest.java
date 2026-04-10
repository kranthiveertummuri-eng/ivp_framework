package web.caseintake.inboxitems.ELEM_122590;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.RandomUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static utils.E2bFormUtil.getUniqueEMDRForm;
import static utils.FileUtil.getFileByName;

public class EMDRNackGenerationDuplicateInboxTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-130895"))
    @Description("eMDR | Verify NACK is getting generated when inbox is duplicate.")
    @Test(groups = {"ELEM-130895", "Formal", "eMDR", "SanityV7"})
    public void eMDRNackGenerationDuplicateInboxTest() {
        File inputFile = getUniqueEMDRForm("eMDR.xml");
        InboxComponentModel inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName(inputFile.getName());
        File renamedFile = new File(String.format("target/%s.xml", RandomUtil.getRandomString()));
        file.renameTo(renamedFile);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .trigger();

        InboxComponentModel duplicateInbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(renamedFile);

        add(new ClickACKAndVerifyACKFormPreviewFeature(duplicateInbox, ACKStatus.NEGATIVE_ACK.getName()))
                .triggerWithoutLogin();
    }
}
