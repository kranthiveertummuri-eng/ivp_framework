package web.polonium.CI.ack.V8;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.ArchiveJustificationSnowflake;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ArchiveIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.Assert;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class ELEM_167539_VerifyACKGeneratedForR3MultipleICSRTest extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-167539")})
    @Description("E2B ACK Generation | MULTIPLE ICSR | Verify if ACK is generated for multiple intakes statuses with R3 profile")
    @Test(groups = {"ELEM-167539", "Formal", "Regression", "ACK", "R3", "SanityV8"})
    public void ELEM_167539_VerifyACKGeneratedForR3MultipleICSRTest() {
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.R3_EMA_NEW_PARTY_ID_MULTIPLE_ICSR);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER)).trigger();
        add(new AcceptAllGroupsFeature(inboxItemModel)).trigger();
        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesFromInbox(inboxItemModel, UserType.EU_STANDARD_USER);
        Assert.assertEquals(intakes.size(), 3, "Expected 3 intakes, but found " + intakes.size());
        Selenide.sleep(40000);
        InboxComponentModel model = InboxComponentModel.builder().ackStatus(ACKStatus.PENDING_ACK).build().editOf(inboxItemModel);
        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(0), AppUser.CASE_INTAKE_EU_USER1.getName())).trigger();
        add(new MarkIntakeInvalidFeature(InboxInvalidReason.NOT_VALID_AE_INFORMATION, false)).trigger();
        add(new VerifyInboxHeaderFeature(model)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(1), AppUser.CASE_INTAKE_EU_USER1.getName())).trigger();
        add(new CreateNewCaseFromIntakeFeature(intakes.get(1))).trigger();
        add(new VerifyInboxHeaderFeature(model)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(2), AppUser.CASE_INTAKE_EU_USER1.getName())).trigger();
        add(new ArchiveIntakeFeature(intakes.get(2), ArchiveJustificationSnowflake.QUERIES_PRODUCT_COMPLAINTS, false, AppUser.CASE_INTAKE_EU_USER1)).trigger();
        add(new VerifyInboxHeaderFeature(model)).trigger();
    }
}
