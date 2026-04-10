package web.caseintake.inboxitems.ELEM_119391;

import data.enums.AppUser;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyInboxTableColumnFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.ItemsCategory.GENERAL;
import static data.enums.caseintake.ItemsCategory.RECENTLY_VIEWED;


public class VerifyAffiliateBUInboxListViewTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-121179")})
    @Description("CI | Affiliate BU | Inbox Worklist | Recently Viewed worklist is updated with Standard columns")
    @Test(groups = {"Regression"}, enabled = false)
    public void verifyAffiliateBUInboxListViewTest() {
        add(new VerifyInboxTableColumnFeature(getColumnList(), RECENTLY_VIEWED))
                .add(new VerifyInboxTableColumnFeature(getColumnList(), GENERAL))
                .trigger(AppUser.IT_AFFILIATE_USER);
    }
    private List<String> getColumnList() {
        return List.of("Inbox Item#", "Channel", "Assignee", "Inbox Status",
                "Date Received", "Document Processing Status", "Source of Case", "Email Subject");
    }
}