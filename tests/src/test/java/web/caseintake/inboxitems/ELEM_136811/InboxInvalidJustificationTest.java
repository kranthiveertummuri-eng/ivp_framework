package web.caseintake.inboxitems.ELEM_136811;


import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.MarkInboxInvalidFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxAsInvalidUsingOtherOptionFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyInboxTableColumnFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyInvalidJustificationColumnValueFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.ItemsCategory.GENERAL;

public class InboxInvalidJustificationTest extends CIBaseWebTest {
    private final static String COMMENT = RandomString.make(10);

    @TmsLinks({@TmsLink("ELEM-137274"), @TmsLink("ELEM-137334")})
    @Description("CI | Inbox Invalid Justification | Mark inbox as invalid")
    @Test(groups = {"ELEM-137274","ELEM-137334", "SanityV7"})
    public void inboxInvalidJustificationTest() {
        InboxComponentModel globalInbox1 = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox1, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkInboxInvalidFeature(globalInbox1, InboxInvalidReason.PATIENT_INFORMATION_MISSING))
                .add(new SearchForInboxFeature(globalInbox1, ItemsCategory.GENERAL, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(globalInbox1.getInboxItem(),"Invalid Justification" , InboxInvalidReason.PATIENT_INFORMATION_MISSING.getName()))
                .add(new VerifyInboxTableColumnFeature(getColumnList(), GENERAL))
                .trigger();
        InboxComponentModel globalInbox2 = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox2, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkInboxInvalidFeature(globalInbox2, InboxInvalidReason.EVENT_INFORMATION_MISSING))
                .add(new SearchForInboxFeature(globalInbox2, ItemsCategory.GENERAL, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(globalInbox2.getInboxItem(),"Invalid Justification" , InboxInvalidReason.EVENT_INFORMATION_MISSING.getName()))
                .triggerWithoutLogin();
        InboxComponentModel globalInbox3 = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox3, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkInboxInvalidFeature(globalInbox3, InboxInvalidReason.INVALID_LIT_META_ANALYSIS))
                .add(new SearchForInboxFeature(globalInbox3, ItemsCategory.GENERAL, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(globalInbox3.getInboxItem(),"Invalid Justification" , InboxInvalidReason.INVALID_LIT_META_ANALYSIS.getName()))
                .triggerWithoutLogin();
        InboxComponentModel globalInbox4 = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox4, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkInboxInvalidFeature(globalInbox4, InboxInvalidReason.COMPOUNDED_NON_VALID))
                .add(new SearchForInboxFeature(globalInbox4, ItemsCategory.GENERAL, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(globalInbox4.getInboxItem(),"Invalid Justification" , InboxInvalidReason.COMPOUNDED_NON_VALID.getName()))
                .triggerWithoutLogin();
        InboxComponentModel globalInbox5 = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox5, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkInboxInvalidFeature(globalInbox5, InboxInvalidReason.DEVICE_VAR_LICENSED))
                .add(new SearchForInboxFeature(globalInbox5, ItemsCategory.GENERAL, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(globalInbox5.getInboxItem(),"Invalid Justification" , InboxInvalidReason.DEVICE_VAR_LICENSED.getName()))
                .triggerWithoutLogin();
        InboxComponentModel globalInbox6 = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox6, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkInboxInvalidFeature(globalInbox6, InboxInvalidReason.NO_AE_W_SPECIAL_SITUATION))
                .add(new SearchForInboxFeature(globalInbox6, ItemsCategory.GENERAL, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(globalInbox6.getInboxItem(),"Invalid Justification" , InboxInvalidReason.NO_AE_W_SPECIAL_SITUATION.getName()))
                .triggerWithoutLogin();
        InboxComponentModel globalInbox7 = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox7, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkInboxInvalidFeature(globalInbox7, InboxInvalidReason.NO_AUTHOR))
                .add(new SearchForInboxFeature(globalInbox7, ItemsCategory.GENERAL, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(globalInbox7.getInboxItem(),"Invalid Justification" , InboxInvalidReason.NO_AUTHOR.getName()))
                .triggerWithoutLogin();
        InboxComponentModel globalInbox8 = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox8, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkInboxInvalidFeature(globalInbox8, InboxInvalidReason.NO_COMPANY_PRODUCT_SIGNAL))
                .add(new SearchForInboxFeature(globalInbox8, ItemsCategory.GENERAL, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(globalInbox8.getInboxItem(),"Invalid Justification" , InboxInvalidReason.NO_COMPANY_PRODUCT_SIGNAL.getName()))
                .triggerWithoutLogin();
        InboxComponentModel globalInbox11 = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox11, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkInboxInvalidFeature(globalInbox11, InboxInvalidReason.REPORTER_INFORMATION_MISSING))
                .add(new SearchForInboxFeature(globalInbox11, ItemsCategory.GENERAL, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(globalInbox11.getInboxItem(),"Invalid Justification" , InboxInvalidReason.REPORTER_INFORMATION_MISSING.getName()))
                .triggerWithoutLogin();
        InboxComponentModel globalInbox12 = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox12, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkInboxInvalidFeature(globalInbox12, InboxInvalidReason.SUSPECT_PRODUCT_INFORMATION_MISSING))
                .add(new SearchForInboxFeature(globalInbox12, ItemsCategory.GENERAL, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(globalInbox12.getInboxItem(),"Invalid Justification" , InboxInvalidReason.SUSPECT_PRODUCT_INFORMATION_MISSING.getName()))
                .triggerWithoutLogin();
        InboxComponentModel globalInbox13 = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(globalInbox13, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyInboxAsInvalidUsingOtherOptionFeature(globalInbox13, COMMENT))
                .add(new SearchForInboxFeature(globalInbox13, ItemsCategory.GENERAL, true))
                .add(new VerifyInvalidJustificationColumnValueFeature(globalInbox13.getInboxItem(),"Invalid Justification" , COMMENT))
                .triggerWithoutLogin();
    }

    private List<String> getColumnList() {
        return List.of("Inbox Item#", "Channel", "Assignee", "Inbox Status",
                "Date Received", "Document Processing Status", "Source of Case", "Email Subject", "Invalid Justification");
    }
}