package web.caseintake.inboxitems.ELEM_154286;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.AutoCaseCreationFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyAutoCaseNotCreatedFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.E2bFormUtil;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static data.enums.caseintake.StorageFileName.E2B_PVI;
import static utils.E2bFormUtil.getUniqueE2bPviAutoCaseForm;

public class ELEM_157949_157966_VerifyAutoCaseCreationForNotInitialReportTest extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-157949"), @TmsLink("ELEM-157966")})
    @Description("CI Only | E2B | Single ICSR | Verify Auto case creation when the report is not initial with no business errors")
    @Test(groups = {"ELEM-157949", "ELEM-157966", "Formal", "SanityV8", "CIOnlyMode", "FullIVP"})
    public void verifyAutoCaseNotCreatedForNotInitialReport() {
        File file = getUniqueE2bPviAutoCaseForm(E2B_PVI);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        add(new AutoCaseCreationFeature(inboxItemModel)).trigger();

        File secondFile = E2bFormUtil.getUniqueE2bFormWithUpdatedMessageNumb(file.getName());
        InboxComponentModel inboxItemModel2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(secondFile);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel2, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        add(new VerifyAutoCaseNotCreatedFeature(inboxItemModel2)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel2, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new CreateNewCaseFromIntakeFeature(inboxItemModel2)).trigger();
    }
}
