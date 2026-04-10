package web.caseprocessing.print.ELEM_86818;

import data.enums.caseintake.UserType;
import data.enums.caseprocessing.CaseStage;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.intakeitems.DownloadCasePrintReportFeature;
import domain.web.featuresimpl.caseprocessing.GenerateCasePrintFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintReportNotificationFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import repository.user.ConsumerUserDataRepo;
import synapsert.models.TestArtifactsCollection;
import web.caseintake.CIBaseWebTest;

import java.io.File;
import java.util.List;

public class VerifyCasePrintCaseForCPReadOnlyUserTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-87302")})
    @Description("CP | Case Print | Print report was successfully Generated for the current/logged in User-cp readonly " +
            "user 21R1(CaseOwner is different than cp readonly user 21R1) & (WorkflowState has any one of these state" +
            "->DataEntry,Review,Finalization,Submission,Closed)")
    @Test(groups = {"ELEM-87302"})
    public void verifyCasePrintCaseForCPReadOnlyUserTest() {
        UserModel cpUser = new ConsumerUserDataRepo().getCPReadOnlyUser();
        InboxComponentModel caseModel = SOQLHelpers.getCaseByStatusWithStudy(CaseStage.REVIEW, UserType.CP_USER_RO);

        add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new DownloadCasePrintReportFeature(caseModel))
                .triggerCP(cpUser);
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-87302", pdfFile.getName());
        }
    }
}
