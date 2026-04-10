package web.Technetium.CP.BulkPrint.V_8_1;


import data.dto.PrintDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseprocessing.VerifyCaseBulkPrintBellNotificationMessage;
import domain.web.featuresimpl.caseprocessing.VerifyDataOnPrintReportFeature;
import domain.web.featuresimpl.caseprocessing.VerifyGenerateCaseBulkPrintFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage.existingIntakes;

public class ELEM_166436_CP_BulkPrint_VerifyGenderIdentificationInBulkPrint extends NoLoginWebTest {


    private final String caseNumberPrefix = "166436";

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166436() {
        // Verify that Cases are present
        TestData.csvMap.get("ELEM-166436-CASE1").getCSR_NUMBER().get(0);
        TestData.csvMap.get("ELEM-166436-CASE2").getCSR_NUMBER().get(0);
        TestData.csvMap.get("ELEM-166436-CASE3").getCSR_NUMBER().get(0);
    }

    @TmsLinks({@TmsLink("ELEM-166436")})
    @Description("Bulk Case Print | Gender Identification | PII_ON")
    @Test(groups = {"ELEM-166436", "Regression", "V8", "Technetium"})
    public void ELEM_166436_CP_BulkPrint_VerifyGenderIdentificationInBulkPrint() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new VerifyGenerateCaseBulkPrintFeature(caseNumberPrefix, 3, true)).trigger();
        add(new VerifyCaseBulkPrintBellNotificationMessage(existingIntakes, true)).trigger();
        add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel())).trigger();

        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-166436", pdfFile.getName());
        }
    }

    private List<PrintDto> getVerifyPrintModel() {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Patient > Patient Details", "First Name", "PROTECTED"));
        model.add(new PrintDto("Patient > Patient Details", "Last Name", "PROTECTED"));
        model.add(new PrintDto("Patient > Patient Details", "Gender Identification", "PROTECTED"));
        return model;
    }

}
