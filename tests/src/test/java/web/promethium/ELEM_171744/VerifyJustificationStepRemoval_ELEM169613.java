package web.promethium.ELEM_171744;

import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInboxAndAssignToSelfFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeBusinessUnitAndAssignBackToQueueFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;
import static data.constans.UIStrings.INBOX;
import static data.enums.AppUserGroup.QU_US_INBOX;

public class VerifyJustificationStepRemoval_ELEM169613 extends NoLoginWebTest {
    InboxComponentModel inbox;
    private String successToastMessage;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169613_CI() {
        inbox = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(StorageFileName.CIOMS);
        successToastMessage = QU_US_INBOX.getName() + " now owns the record";
    }

    @TmsLinks({@TmsLink("ELEM-169613")})
    @Description("Security | CI - Inbox | Remove Justification Step | Verify \"Enter Justification Window\" is removed from CI app")
    @Test(groups = {"ELEM-169613", "Formal", "V9", "Promethium"})
    public void verifyJustificationStepRemoval_ELEM169613Test() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId())).trigger();
        add(new ChangeBusinessUnitAndAssignBackToQueueFeature(INBOX, successToastMessage, QU_US_INBOX.getName())).trigger();
    }
}
