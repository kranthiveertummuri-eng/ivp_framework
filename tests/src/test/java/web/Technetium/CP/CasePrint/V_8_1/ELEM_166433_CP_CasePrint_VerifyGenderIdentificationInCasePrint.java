package web.Technetium.CP.CasePrint.V_8_1;

import data.dto.PrintDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.picklists.*;
import domain.web.FeatureContext;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBulkPrintBellNotificationTime;
import domain.web.featuresimpl.caseintake.intakeitems.verifyGenerateIntakeBulkPrintFeature;
import domain.web.featuresimpl.caseprocessing.GenerateCasePrintFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintReportNotificationFeature;
import domain.web.featuresimpl.caseprocessing.VerifyDataOnPrintReportFeature;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ELEM_166433_CP_CasePrint_VerifyGenderIdentificationInCasePrint extends NoLoginWebTest {


    private CaseComponentModel caseModel;

    private PatientComponentModel patientModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166433_CP() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.UNSOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        patientModel = PatientComponentModel.builder()
                .firstName("Test")
                .lastName("Automation")
                .genderIdentification("Cisgender woman/girl (gender corresponds with birth sex)")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-166433")})
    @Description("Case Print | Gender Identification | PII_ON")
    @Test(groups = {"ELEM-166433", "Formal", "V8", "Regression"})

    public void ELEM_166433_CP_CasePrint_VerifyGenderIdentificationInCasePrint() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new FillPatientComponentFeature(patientModel)).trigger();
        add(new GenerateCasePrintFeature(caseModel.getCaseNumber(), true, true)).trigger();
        add(new VerifyCasePrintReportNotificationFeature()).trigger();
        add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel())).trigger();

        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-166433", pdfFile.getName());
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
