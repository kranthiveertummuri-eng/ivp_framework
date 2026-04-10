package web.caseintake.inboxitems.ELEM_142859;


import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.MarkInboxInvalidFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

public class InboxInvalidJustificationDropDownFieldsTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-144588")})
    @Description("CI | Inbox | Mark as Invalid | Validate \"*Invalid Justification\" fields shows all the dropdown value")
    @Test(groups = {"ELEM-144588", "SanityV7", "Formal", "V7.2"})
    public void inboxInvalidJustificationDropDownFieldsTest() {
        InboxComponentModel globalInbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new MarkInboxInvalidFeature(globalInbox, InboxInvalidReason.NOT_VALID_AE_INFORMATION))
                .add(new SearchForInboxFeature(globalInbox, ItemsCategory.GENERAL, true))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
    }
}