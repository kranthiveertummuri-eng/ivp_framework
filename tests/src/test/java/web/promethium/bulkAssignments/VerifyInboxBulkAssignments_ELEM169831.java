package web.promethium.bulkAssignments;

import data.dto.EmailDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInboxAndAssignToSelfFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.promethium.ELEM_150161_Impl;
import domain.web.featuresimpl.whole_test.promethium.VerifyInboxBulkAssignment_ELEM169831Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.caseintake.helpers.CreateEmailInboxThroughAPI;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.enums.AppUserGroup.QU_US_INBOX;

public class VerifyInboxBulkAssignments_ELEM169831 extends NoLoginWebTest {

    InboxComponentModel inbox1, inbox2, inbox3, inbox4;
    String subjectLine;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169831_CI() {
        subjectLine = "ELEM169831 " + RandomString.make(10);
        inbox1 = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(subjectLine + " 1", StorageFileName.CIOMS);
        inbox2 = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(subjectLine + " 2", StorageFileName.CIOMS);
        inbox3 = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(subjectLine + " 3", StorageFileName.CIOMS);
        inbox4 = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(subjectLine + " 4", StorageFileName.CIOMS);
    }

    @TmsLinks({@TmsLink("ELEM-169831")})
    @Description("Security | CI - Inbox | Verify logged in user is able to assign Inbox record back to QU, when record BU & User BU is same")
    @Test(groups = {"ELEM-169831", "Formal", "V9", "Promethium"})
    public void verifyInboxBulkAssignments_ELEM169831Test() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new VerifyInboxBulkAssignment_ELEM169831Impl(subjectLine, List.of(inbox1, inbox2, inbox3, inbox4))).trigger();
    }
}
