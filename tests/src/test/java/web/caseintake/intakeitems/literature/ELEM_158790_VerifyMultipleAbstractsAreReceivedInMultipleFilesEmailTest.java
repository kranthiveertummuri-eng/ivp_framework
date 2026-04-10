package web.caseintake.intakeitems.literature;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyAttachmentsPopulatedInMultipleIntakesFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.Logout_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.FileUtil;
import utils.TimeUtils;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ELEM_158790_VerifyMultipleAbstractsAreReceivedInMultipleFilesEmailTest extends NoLoginWebTest {

    private static final String ATTACHMENT_FILE_NAME_1 = "Multiple_cases.pdf";
    private static final String ATTACHMENT_FILE_NAME_2 = "Donepezil_induced_bradycardia.pdf";

    @TmsLinks({@TmsLink("ELEM-158790")})
    @Description("CI | Literature | Email | Verify that If multiple Literature documents in single email, system should" +
            " attach the correct document in attachments to the respective intakes created.")
    @Test(groups = {"ELEM-158790", "Literature", "SanityV7"}, enabled = false)
    public void createNewLiteratureInboxWithMultipleDocumentsTest() {
            InboxComponentModel inbox = InboxItemsHelper.InboxItem.createLiteratureEmailInboxItemRealFlow(
                    FileUtil.getFileFromEmailAttachmentsByName(ATTACHMENT_FILE_NAME_1),
                    FileUtil.getFileFromEmailAttachmentsByName(ATTACHMENT_FILE_NAME_2)
            );
            add(new LoginAndSwitchApp_Impl(AppUser.LITERATURE_USER, SfAppName.CASE_INTAKE)).trigger();
            add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.LITERATURE_USER)).trigger();
            add(new Logout_Impl()).trigger();
            add(new LoginAndSwitchApp_Impl(AppUser.CP_AUTOMATION_USER, SfAppName.CASE_INTAKE)).trigger();
        TimeUtils.tryWaitUntil(()->SOQLHelpers.getIntakesByInboxId(inbox.getId(), UserType.ADMIN).size()==5, TimeUtils.TIMEOUT_4XL);
        List<String> intakes = SOQLHelpers.getIntakesByInboxId(inbox.getId(), UserType.ADMIN)
                .stream().map(intake -> intake.getId()).collect(Collectors.toList());
            Assert.assertEquals(intakes.size(), 5);
            add(new VerifyAttachmentsPopulatedInMultipleIntakesFeature(getFileNamesAndExpectedCounts(), intakes)).trigger();
        }

        private static Map<String, Integer> getFileNamesAndExpectedCounts() {
            return Map.of(
                    ATTACHMENT_FILE_NAME_1, 4,
                    ATTACHMENT_FILE_NAME_2, 1
            );
    }
}
