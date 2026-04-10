package web.polonium.CI.ack.V8;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.AutoCaseCreationFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.RandomUtil;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.StorageFileName.E2B_PVI_MULTIPLE;
import static utils.E2bFormUtil.getUniqueE2bPviAutoCaseForm;

public class ELEM_157852_157844_167544_VerifyAutoCaseCreationForInitialMultipleReportTest extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-157852"), @TmsLink("ELEM-157844"), @TmsLink("ELEM-167544")})
    @Description("Full IVP | E2B | Multiple ICSR | Verify Auto case creation when the E2B report is initial with no business errors")
    @Test(groups = {"ELEM-157852", "ELEM-157844", "ELEM-167544", "Formal", "SanityV8", "CIOnlyMode", "FullIVP"})
    public void verifyAutoCaseCreationForMultipleICSRTest() {
        String reportID1 = "PVI-GB-2020-"+ RandomUtil.getRandomString(5);
        String reportID2 = "PVI-GB-2020-"+ RandomUtil.getRandomString(5);
        File file = getUniqueE2bPviAutoCaseForm(E2B_PVI_MULTIPLE, List.of(reportID1, reportID2));
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();

        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesFromInbox(inboxItemModel, UserType.STANDARD_USER);
        Assert.assertEquals(intakes.size(), 2, "Expected 2 intakes, but found " + intakes.size());
        add(new AutoCaseCreationFeature(intakes.get(0))).trigger();
        add(new AutoCaseCreationFeature(intakes.get(1))).trigger();
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName())).trigger();
    }
}
