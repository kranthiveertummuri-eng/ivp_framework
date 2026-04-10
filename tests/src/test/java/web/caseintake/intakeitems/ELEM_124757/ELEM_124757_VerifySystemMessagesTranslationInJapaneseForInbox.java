package web.caseintake.intakeitems.ELEM_124757;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.UserType;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAcknowledgementDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxReassignmentWarningFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import helpers.EnvironmentHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.RandomUtil;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static data.constans.UIStrings.OWNER_CANNOT_BE_CHANGED_FOR_ACCEPTED_INBOX_STATUS;
import static data.constans.UIStrings.OWNER_CANNOT_BE_CHANGED_FOR_DUPLICATE_INBOX_STATUS;
import static utils.E2bFormUtil.getUniqueE2bR3PMDAForm;
import static utils.FileUtil.getFileByName;

public class ELEM_124757_VerifySystemMessagesTranslationInJapaneseForInbox extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-124757")})
    @Description("UI | FCCM JAPAN | Full IVP=False | Verify system messages translation in Japanese for inbox")
    @Test(groups = {"ELEM-124757", "Smoke", "V7", "Japan", "CI"})
    public void ELEM_124757_VerifySystemMessagesTranslationInJapaneseForInbox() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        File inputFile = getUniqueE2bR3PMDAForm("PMDA.xml");
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName((inboxItemModel.getFileName()).replace("_utf8", ""));
        File renamedFile = new File(String.format("target/%s.xml", RandomUtil.getRandomString()));
        file.renameTo(renamedFile);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.JP_USER)).triggerWithoutLogin();

        Selenide.sleep(40000);

        InboxComponentModel duplicateInbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(renamedFile);

        add(new VerifyAcknowledgementDataFeature(duplicateInbox, ACKStatus.NEGATIVE_ACK.getName(), "R2 FDA", expectedData(), UserType.JP_USER)).triggerWithoutLogin();
        add(new VerifyInboxReassignmentWarningFeature(duplicateInbox, AppUser.GLOBAL_INTAKE_JAPAN_USER_1.getName(), LocalizationUtils.translate(OWNER_CANNOT_BE_CHANGED_FOR_DUPLICATE_INBOX_STATUS)))
                .triggerWithoutLogin();
        add(new VerifyInboxReassignmentWarningFeature(inboxItemModel, AppUser.GLOBAL_INTAKE_JAPAN_USER_1.getName(), LocalizationUtils.translate(OWNER_CANNOT_BE_CHANGED_FOR_ACCEPTED_INBOX_STATUS)))
                .triggerWithoutLogin();
    }

    private Map<String, String> expectedData() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("ichicsrmessageheader.messagereceiveridentifier", EnvironmentHelper.ENV.getR3_pmda_sender());
        expectedData.put("ichicsrmessageheader.messagesenderidentifier", EnvironmentHelper.ENV.getR3_pmda_receiver());
        expectedData.put("acknowledgment.messageacknowledgment.icsrmessagereceiveridentifier", EnvironmentHelper.ENV.getR3_pmda_receiver());
        expectedData.put("acknowledgment.messageacknowledgment.icsrmessagesenderidentifier", EnvironmentHelper.ENV.getR3_pmda_sender());
        return expectedData;
    }
}