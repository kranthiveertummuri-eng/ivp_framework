package web.caseprocessing.print.ELEM_86818;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.intakeitems.DownloadCasePrintReportFeature;
import domain.web.featuresimpl.caseprocessing.GenerateCasePrintFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintReportNotificationFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.enums.caseprocessing.CaseStage.DATA_ENTRY;

public class VerifyCasePrintForOwnerOfCaseTest extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-87304")})
    @Description("CP | Case Print | Print report was successfully Generated when case owner is the current/logged in" +
            " User ( data entry user 21R1 )")
    @Test(groups = {"Regression"})
    public void verifyCasePrintForOwnerOfCaseTest() {
        InboxComponentModel caseModel = SOQLHelpers.getCaseByStatusAndOwner(DATA_ENTRY, AppUser.DATA_ENTRY_USER_2.getUsername());

        add(new LoginAndSwitchApp_Impl(AppUser.DATA_ENTRY_USER_2, SfAppName.CASE_PROCESSING))
                .add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new DownloadCasePrintReportFeature(caseModel))
                .trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-87304", pdfFile.getName());
        }
    }
}
