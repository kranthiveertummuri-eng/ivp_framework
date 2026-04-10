package web.caseintake.inboxitems.ELEM_94019;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.TableDateColumn;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.MarkInboxAsAffiliateComplete;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxSDCreatedDateFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyListViewRecordDateColumnValueFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class EmailAffiliateDateTimeHandlingTest extends CIBaseWebTest {

    private InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-101979")})
    @Description("Email (Affiliate) - Date/Time Handling : Verify display format for date/times (category 4) for IVP users")
    @Test(groups = {"Formal", "Regression", "DateTime", "Inbox"}, enabled = false)
    public void emailAffiliateDateTimeHandlingTest() {
        inbox = InboxItemsHelper.InboxItem.createAffiliateEmailInboxItem();
        inbox = SOQLHelpers.getInboxById(inbox.getId(), UserType.STANDARD_USER);
        String userTimezone = SOQLHelpers.getUserTimezoneByUsername(AppUser.IT_AFFILIATE_USER.getUsername());
        int secondsOffset = LocalDateTime.now().atZone(ZoneId.of(userTimezone)).getOffset().getTotalSeconds();
        LocalDateTime expectedCreatedDate = inbox.getCreatedDate().plusSeconds(secondsOffset);
        LocalDateTime expectedLastModifiedDate = inbox.getLastModifiedDate().plusSeconds(secondsOffset);

        add(new SearchForInboxFeature(inbox, ItemsCategory.POLONIUM_INBOX_WORKLIST, true))
                .add(new VerifyListViewRecordDateColumnValueFeature(inbox.getInboxItem(), TableDateColumn.CREATED_DATE, expectedCreatedDate))
                .add(new VerifyListViewRecordDateColumnValueFeature(inbox.getInboxItem(), TableDateColumn.LAST_MODIFIED_DATE, expectedLastModifiedDate))
                .add(new ChangeOwnerFromRecordFeature(inbox, AppUser.IT_AFFILIATE_USER.getName()))
                .add(new MarkInboxAsAffiliateComplete(getModel()))
                .add(new LoginAnotherUserFeature(AppUser.US_GLOBAL_INTAKE_USER_1))
                .trigger(AppUser.IT_AFFILIATE_USER);


        inbox = SOQLHelpers.getInboxById(inbox.getId(), UserType.STANDARD_USER);
        userTimezone = SOQLHelpers.getUserTimezoneByUsername(AppUser.US_GLOBAL_INTAKE_USER_1.getUsername());
        secondsOffset = LocalDateTime.now().atZone(ZoneId.of(userTimezone)).getOffset().getTotalSeconds();

        List<SDDto> sourceDocuments = SOQLHelpers.getSourceDocumentsByInboxId(inbox.getId(), UserType.STANDARD_USER);
        SDDto inboxSDDto = sourceDocuments.get(0);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        LocalDateTime expectedInboxSDCreatedDate = LocalDateTime.parse(inboxSDDto.getCreatedDate(), formatter).plusSeconds(secondsOffset);

        add(new VerifyInboxSDCreatedDateFeature(inbox, inboxSDDto, expectedInboxSDCreatedDate))
                .triggerWithoutLogin();
    }

    private InboxComponentModel getInitialModel() {
        return InboxComponentModel.builder()
                .inboxItem(inbox.getInboxItem())
                .ownerLastName("")
                .itemStatus(ItemStatus.AFFILIATE_NEW)
                .build();
    }

    private InboxComponentModel getModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.AFFILIATE_INTAKE)
//                .ownerLastName(affiliateUser.getUserFullName())
                .build()
                .editOf(getInitialModel());
    }
}
