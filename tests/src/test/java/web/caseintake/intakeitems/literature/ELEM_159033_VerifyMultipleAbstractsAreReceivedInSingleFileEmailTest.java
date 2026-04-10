package web.caseintake.intakeitems.literature;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyAttachmentIsPresentInTheGrid;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.Logout_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_159033_VerifyMultipleAbstractsAreReceivedInSingleFileEmailTest extends NoLoginWebTest {

    private static final String ATTACHMENT_FILE_NAME = "Multiple_cases.pdf";

    @TmsLinks({@TmsLink("ELEM-159033")})
    @Description("Literature | Verify that If multiple abstracts are received in a single Email,(multiple different literature document)" +
            " then system shall create intakes corresponding to each literature article/abstract received in the email.")
    @Test(groups = {"ELEM-159033", "Literature", "SanityV7"}, enabled = false)
    public void createNewLiteratureInboxWithMultipleAbstractsTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createLiteratureEmailInboxItemRealFlow(FileUtil.getFileFromEmailAttachmentsByName(ATTACHMENT_FILE_NAME));
        add(new LoginAndSwitchApp_Impl(AppUser.LITERATURE_USER, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.LITERATURE_USER)).trigger();
        add(new Logout_Impl()).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CP_AUTOMATION_USER, SfAppName.CASE_INTAKE)).trigger();
        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesByInboxId(inbox.getId(), UserType.ADMIN);
        Assert.assertEquals(intakes.size(), 4);
        intakes.forEach((intake) -> {
            add(new NavigateToIntake_Impl(intake.getId())).trigger();
            add(new VerifyAttachmentIsPresentInTheGrid(true, ATTACHMENT_FILE_NAME)).trigger();
        });
    }
}
