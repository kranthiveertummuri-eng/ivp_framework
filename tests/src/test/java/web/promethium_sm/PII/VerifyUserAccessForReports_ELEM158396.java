package web.promethium_sm.PII;

import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDEtoSubmission;
import domain.web.featuresimpl.caseprocessing.experditedReports.AddNewReportCP;
import domain.web.featuresimpl.caseprocessing.experditedReports.GenerateDraftReportAndVerifyXMLAndDecodedViewerDocument;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndVerifyXMLAndDecodedViewerDocument;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static data.enums.casesubmission.reportscheduler.Destination.SM_FDA_R2;
import static data.enums.casesubmission.reportscheduler.ReportForm.E2B_R2_FDA;

public class VerifyUserAccessForReports_ELEM158396 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-158396")})
    @Description("SM | PII | E2B | To verify report access when report PII=True and Running User PII = False")
    @Test(groups = {"ELEM-158396", "Formal", "V8", "Promethium_SM"})
    public void verifyUserAccessForReports_ELEM158396Test() {
        //Pre-conditions
        //Users PII Checkbox should be Checked in vigilance admin
        //      - DATA ENTRY USER 2 for DRAFT report
        //      - US SUBMISSION USER 2 for FINAL report
        //Report Protect Confidentiality checkbox should be Checked
        Assert.assertTrue((APIPageFactory.getCaseQuery().isUserPIICheckboxSelected(AppUser.DATA_ENTRY_USER_2.getUsername(),
                        AppUser.SYSTEM_ADMIN_USER))
                ,"User access is not set as per the test case requirement.");

        Assert.assertTrue(APIPageFactory.getCaseQuery().isUserPIICheckboxSelected(AppUser.SUBMISSION_USER_2.getUsername(),
                        AppUser.SYSTEM_ADMIN_USER)
                ,"User access is not set as per the test case requirement.");

        AppUser cpSupervisorUser = AppUser.CASE_PROCESSING_SUPERVISOR;
        AppUser dataEntryUser2 = AppUser.DATA_ENTRY_USER_2;
        AppUser submissionUser2 = AppUser.SUBMISSION_USER_2;

        CaseComponentModel caseModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158396").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158396").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(dataEntryUser2, SfAppName.CASE_PROCESSING))
                //Add report with Data Entry user 2 and verify PII fields are masked in xml and decoded viewer
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId()))
                .add(new AddNewReportCP(getReportModel()))
                .add(new GenerateDraftReportAndVerifyXMLAndDecodedViewerDocument(caseModel.getCaseNumber(), getReportModel(),
                        getXmlExpectedValues(), getPdfExpectedValues()))

                //Login with US CP Supervisor User and move case to SM Stage
                .add(new LoginAndSwitchApp_Impl(cpSupervisorUser, SfAppName.CASE_PROCESSING))
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId()))
                .add(new RouteCaseFromDEtoSubmission(caseModel))

                //Generate Final Report with SM User 2 and verify PII fields are masked in xml and decoded viewer
                .add(new LoginAndSwitchApp_Impl(submissionUser2, SfAppName.SUBMISSIONS))
                .add(new ScheduleSubmissionsReportFeature(getSearchParameters(caseModel.getCaseNumber())))
                .add(new GenerateFinalReportAndVerifyXMLAndDecodedViewerDocument(caseModel.getCaseNumber(), getReportModel(),
                        getXmlExpectedValues(), getPdfExpectedValues(), "ELEM-158396"))
                .trigger();
    }

    private ReportModel getReportModel() {
        return new ReportModelBuilder()
                .destination(SM_FDA_R2.getDestination())
                .reportForm(E2B_R2_FDA.getReportForm())
                .timeline("5")
                .protectConfidentiality(true)
                .build();
    }

    public SubmissionsSearchParametersDto getSearchParameters(String caseNumber) {
        return SubmissionsSearchParametersDto
                .builder()
                .caseNumber(caseNumber)
                .build();
    }

    public List<String> getXmlExpectedValues() {
        List<String> arrList = new ArrayList<>();
        arrList.add("<patientinitial>PRIVACY</patientinitial>");
        return arrList;
    }

    public HashMap<String, String> getPdfExpectedValues() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Patient", "PRIVACY");
        return map;
    }
}
