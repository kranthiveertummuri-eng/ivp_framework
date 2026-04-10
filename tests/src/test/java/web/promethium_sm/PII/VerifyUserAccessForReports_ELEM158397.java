package web.promethium_sm.PII;

import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDEtoSubmission;
import domain.web.featuresimpl.caseprocessing.experditedReports.AddNewReportCP;
import domain.web.featuresimpl.caseprocessing.experditedReports.GenerateDraftReportAndVerifyRestrictionMessage;
import domain.web.featuresimpl.caseprocessing.experditedReports.GenerateDraftReportAndVerifyXMLAndDecodedViewerDocument;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndVerifyRestrictionMessage;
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

public class VerifyUserAccessForReports_ELEM158397 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-158397")})
    @Description("SM | PII | E2B | To verify report access when report PII=False and User PII = True")
    @Test(groups = {"ELEM-158397", "Formal", "V8", "Promethium_SM"})
    public void verifyUserAccessForReports_ELEM158397Test() {
        //Pre-Condition
        //Users PII Checkbox should be Unchecked
        //Report Protect Confidentiality checkbox should be unchecked.
        Assert.assertFalse(APIPageFactory.getCaseQuery().isUserPIICheckboxSelected(AppUser.CASE_PROCESSING_SUPERVISOR.getUsername(),
                        AppUser.SYSTEM_ADMIN_USER)
                , "User access is not set as per the test case requirement.");

        AppUser cpSupervisorUser = AppUser.CASE_PROCESSING_SUPERVISOR;

        CaseComponentModel model = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158397").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158397").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(cpSupervisorUser, SfAppName.CASE_PROCESSING))
                //Generate draft report and verify report is visible to user with all the data
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getCaseId()))
                .add(new AddNewReportCP(getReportModel()))
                .add(new GenerateDraftReportAndVerifyXMLAndDecodedViewerDocument(model.getCaseNumber(),
                        getReportModel(), getXmlExpectedValues(), getPdfExpectedValues()))

                //Login with US CP Supervisor User and move case to SM Stage
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getCaseId()))
                .add(new RouteCaseFromDEtoSubmission(model))

                //Generate final report and verify report is visible to user with all the data
                .add(new ScheduleSubmissionsReportFeature(getSearchParameters(model.getCaseNumber())))
                .add(new GenerateFinalReportAndVerifyXMLAndDecodedViewerDocument(model.getCaseNumber(), getReportModel(),
                        getXmlExpectedValues(), getPdfExpectedValues(), "ELEM-158397"))
                .trigger();
    }

    private ReportModel getReportModel() {
        return new ReportModelBuilder()
                .destination(SM_FDA_R2.getDestination())
                .reportForm(E2B_R2_FDA.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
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
        arrList.add("<patientinitial>MS</patientinitial>");
        return arrList;
    }

    public HashMap<String, String> getPdfExpectedValues() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Patient", "MS");
        return map;
    }
}
