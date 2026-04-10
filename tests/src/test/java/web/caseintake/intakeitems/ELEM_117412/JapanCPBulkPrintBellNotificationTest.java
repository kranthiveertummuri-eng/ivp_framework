package web.caseintake.intakeitems.ELEM_117412;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.japan.caseprocessing.bulkprint.GenerateCaseBulkPrintJPFeature;
import domain.web.featuresimpl.japan.caseprocessing.bulkprint.VerifyCPBulkPrintTimestampJPFeature;
import domain.web.featuresimpl.japan.caseprocessing.bulkprint.VerifyCaseBulkPrintBellNotificationMessageJPFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import static domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage.existingIntakes;

public class JapanCPBulkPrintBellNotificationTest extends NoLoginWebTest {

    @TmsLinks(@TmsLink("ELEM-117206"))
    @Description("Japan || CP Bulk Print || Bell Notification")
    @Test(groups = {"Japan", "BulkPrint", "Notifications", "Regression"})
    public void japanCIBulkPrintBellNotificationTest() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR, SfAppName.CASE_PROCESSING))
                .add(new GenerateCaseBulkPrintJPFeature(2, true, true))
                .add(new VerifyCaseBulkPrintBellNotificationMessageJPFeature(existingIntakes, false))
                .add(new VerifyCPBulkPrintTimestampJPFeature(existingIntakes, AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR))
                .trigger();
    }

}
