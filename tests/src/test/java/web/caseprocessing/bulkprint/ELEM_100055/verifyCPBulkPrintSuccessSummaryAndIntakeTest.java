package web.caseprocessing.bulkprint.ELEM_100055;

import domain.web.featuresimpl.caseprocessing.GenerateCaseBulkPrintFeature;
import domain.web.featuresimpl.caseprocessing.VerifyBulkCasePrintPDFSummarySectionReportFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCaseBulkPrintBellNotificationMessage;
import domain.web.featuresimpl.caseprocessing.VerifyCaseBulkPrintOverlayFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.salesforce.UserModel;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

import static domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage.existingIntakes;

public class verifyCPBulkPrintSuccessSummaryAndIntakeTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-100843"), @TmsLink("ELEM-100791")})
    @Description("CP Bulk Print || n/n records get printed successfully || Summary Section and Intake Record Section")
    @Test(groups = {"ELEM-100843", "ELEM-100791", "Sanity", "Smoke", "CP", "BulkPrint", "SmokeV7", "SanityV7", "FullIVP"})
    public void verifyBulkPrintNotificationSummaryAndIntake() {
        UserModel cpUser = new ConsumerUserDataRepo().getCPSupervisorUser();

        add(new VerifyCaseBulkPrintOverlayFeature("*USA", 5))
                .add(new GenerateCaseBulkPrintFeature("*USA", 5, true, true))
                .add(new VerifyCaseBulkPrintBellNotificationMessage(existingIntakes, true))
                .add(new VerifyBulkCasePrintPDFSummarySectionReportFeature())
                .triggerCP(cpUser);
    }
}
