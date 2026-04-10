package web.caseprocessing.bulkprint.ELEM_100055;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.UserType;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPatientBulkPrintPIIReportFeature;
import domain.web.featuresimpl.caseprocessing.GenerateCaseBulkPrintWithSingleCaseFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCaseBulkPrintBellNotificationMessage;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.salesforce.UserModel;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import repository.user.ConsumerUserDataRepo;
import synapsert.models.TestArtifactsCollection;
import web.caseintake.CIBaseWebTest;

import java.io.File;
import java.util.List;

import static data.picklists.CountrySnowflake.US;
import static org.assertj.core.internal.bytebuddy.utility.RandomString.make;

public class VerifyCPBulkPrintReportGenerationPCCheckTrueAndFalseTest extends CIBaseWebTest {

    private static final String FIRST_NAME = make(5);
    private static final String LAST_NAME = make(5);

    @TmsLinks({@TmsLink("ELEM-100860"), @TmsLink("ELEM-100861")})
    @Description("CP Bulk Print || PDF Report Generation || Protect Confidentiality check box is FALSE And TRUE")
    @Test(groups = {"CP", "BulkPrint"})
    public void verifyBulkCasePrintTestPCTest() {
        UserModel cpUser = new ConsumerUserDataRepo().getCPSupervisorUser();
        add(new CreateIntakeManuallyFeature(getCaseModel()))
                .trigger();

        InboxComponentModel intake = getUpdatedIntakeModel();
        add(new FillPatientComponentFeature(intake, getPatientModel()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();
        Selenide.sleep(30000L);
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId(), UserType.CI_CP_US_GLOBAL);

        add(new GenerateCaseBulkPrintWithSingleCaseFeature(caseModel, true, true))
                .add(new VerifyCaseBulkPrintBellNotificationMessage(caseModel.getCaseNumber(), true))
                .add(new VerifyPatientBulkPrintPIIReportFeature(getPatientModel(), false))
                .add(new GenerateCaseBulkPrintWithSingleCaseFeature(caseModel, false, true))
                .add(new VerifyCaseBulkPrintBellNotificationMessage(caseModel.getCaseNumber(), true))
                .add(new VerifyPatientBulkPrintPIIReportFeature(getPatientModel(), true))
                .triggerCP(cpUser);
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-100860,ELEM-100861", pdfFile.getName());
        }
    }

    private InitialFollowUpComponentModel getCaseModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .countryOfIncidence(US)
                .build();
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .firstName(FIRST_NAME)
                .lastName(LAST_NAME)
                .build();
    }
}
