package web.caseprocessing.print.ELEM_86818;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.enums.caseprocessing.CaseStage;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.intakeitems.DownloadCasePrintReportFeature;
import domain.web.featuresimpl.caseprocessing.GenerateCasePrintFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintReportNotificationFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.Logout_Impl;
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

public class VerifyCasePrintCaseForDataEntryUserTest extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-87299"), @TmsLink("ELEM-87276")})
    @Description("CP | Case Print | Print report was successfully Generated for the current/logged in User - review user " +
            "21R1(Case Owner is different than review user 21R1 ) AND (Workflow State has any one of these state -> " +
            "Data Entry, Finalization, Submission, Closed)")
    @Test(groups = {"ELEM-87299", "ELEM-87276", "Sanity", "Smoke", "SmokeV7", "CP", "CasePrint", "SanityV7", "FullIVP"})
    public void verifyCasePrintCaseForDataEntryUserTest() {

        add(new LoginAndSwitchApp_Impl(AppUser.DATA_ENTRY_USER_2, SfAppName.CASE_PROCESSING)).trigger();
        InboxComponentModel caseModel = SOQLHelpers.getCaseByStatusAndOwner(CaseStage.DATA_ENTRY, AppUser.DATA_ENTRY_USER_2.getUsername());
        add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new DownloadCasePrintReportFeature(caseModel))
                .trigger();
        //Logout is required because not able to close the print tab
        add(new Logout_Impl()).trigger();
        Selenide.closeWebDriver();

        add(new LoginAndSwitchApp_Impl(AppUser.DATA_ENTRY_USER_2, SfAppName.CASE_PROCESSING))
                .add(new GenerateCasePrintFeature(caseModel, false, false))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new DownloadCasePrintReportFeature(caseModel))
                .trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-87299,ELEM-87276", pdfFile.getName());
        }
    }
}
