package web.caseprocessing.bulkprint.ELEM_119380;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCPBulkPrintTimestamp;
import domain.web.featuresimpl.caseprocessing.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.caseintake.CIBaseWebTest;

import java.io.File;
import java.util.List;

import static data.picklists.CountrySnowflake.US;
import static domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage.existingIntakes;


public class VerifyCaseBulkPrintBellNotificationTimestampTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-120290"))
    @Description("CP || US BU || Intake Print & Bulk Print || Bell Notification Date Format")
    @Test(groups={"Regression","Formal"})
    public void verifyCaseBulkPrintBellNotificationTimestampTest() {
        add(new CreateIntakeManuallyFeature(getCaseModel()))
                .trigger();
        InboxComponentModel intake = getUpdatedIntakeModel(UserType.STANDARD_USER);

        add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();

        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId(), UserType.CI_CP_US_GLOBAL);
        logOut();
        add(new LoginAndSwitchApp_Impl(AppUser.DATA_ENTRY_USER_2, SfAppName.CASE_PROCESSING))
                .add(new GenerateCasePrintFeature(caseModel, false, true))
                .add(new VerifyCasePrintTimestampFeature(caseModel, AppUser.DATA_ENTRY_USER_2))
                .add(new ClosePrintReportWindowFeature())
                .triggerWithoutLogin();
        add(new GenerateCaseBulkPrintFeature("*USA", 2, true, true))
                .add(new VerifyCaseBulkPrintBellNotificationMessage(existingIntakes, false))
                .add(new VerifyCPBulkPrintTimestamp(existingIntakes, AppUser.DATA_ENTRY_USER_2))
                .triggerWithoutLogin();
        logOut();

        add(new LoginAndSwitchApp_Impl(AppUser.DATA_ENTRY_PDT, SfAppName.CASE_PROCESSING))
                .add(new GenerateCasePrintFeature(caseModel, false, true))
                .add(new VerifyCasePrintTimestampFeature(caseModel, AppUser.DATA_ENTRY_PDT))
                .add(new ClosePrintReportWindowFeature())
                .triggerWithoutLogin();
        add(new GenerateCaseBulkPrintFeature("*USA", 2, true, true))
                .add(new VerifyCaseBulkPrintBellNotificationMessage(existingIntakes, false))
                .add(new VerifyCPBulkPrintTimestamp(existingIntakes, AppUser.DATA_ENTRY_PDT))
                .triggerWithoutLogin();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-120290", pdfFile.getName());
        }
    }

    private InitialFollowUpComponentModel getCaseModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .countryOfIncidence(US)
                .build();
    }
}