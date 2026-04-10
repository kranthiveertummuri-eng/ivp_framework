package web.promethium.Switch_BU.V8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.AppUserGroup;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.BusinessUnit;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInboxAndAssignToSelfFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeBusinessUnitFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.globalheader.VerifyOwnerFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.Logout_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

public class ELEM_160533_VerifyManualInboxBuReassignmentFunctionalityTest extends NoLoginWebTest {

    private InboxComponentModel inboxComponentModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_160533() {
        inboxComponentModel = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
    }

    @TmsLinks({@TmsLink("ELEM-160533")})
    @Description("Security | CI -Inbox BU Assignment | Verify Manual BU Assignment flow with \"Apply\" changes button click functionality")
    @Test(groups = {"ELEM-160533", "Smoke", "V8", "Promethium"})
    public void ELEM_160533_VerifyManualInboxBuReassignmentFunctionalityTest() {
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inboxComponentModel.getId())).trigger();
        add(new ChangeBusinessUnitFeature(BusinessUnit.BU_SAFETY_REVIEW.getName(), UIStrings.CHANGE_INBOX_BU_WARNING_MESSAGE)).trigger();
        add(new Logout_Impl()).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.SAFETY_REVIEW_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(inboxComponentModel.getId())).trigger();
        add(new VerifyOwnerFeature(AppUserGroup.QU_SAFETY_INBOX.getName())).trigger();
    }
}
