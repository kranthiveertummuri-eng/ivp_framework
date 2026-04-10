package web.caseprocessing.bulkprint.ELEM_90061;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCPBulkPrintTimestamp;
import domain.web.featuresimpl.caseprocessing.GenerateCaseBulkPrintFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCaseBulkPrintBellNotificationMessage;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import static domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage.existingIntakes;


public class CPBulkPrintBellNotificationTimestampTest extends NoLoginWebTest {

    @TmsLinks(@TmsLink("ELEM-102090"))
    @Description("Verify CP bulk print timestamp in print bell notification is local user time zone")
    @Test
    public void verifyCPBulkPrintTimestampInPrintBellNotificationIsLocalUserTimeZone() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING))
                .add(new GenerateCaseBulkPrintFeature("*USA", 2, true, true))
                .add(new VerifyCaseBulkPrintBellNotificationMessage(existingIntakes, false))
                .add(new VerifyCPBulkPrintTimestamp(existingIntakes, AppUser.CASE_PROCESSING_SUPERVISOR))
                .trigger();
    }

}
