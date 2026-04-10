package web.promethium_sm.filters;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseprocessing.experditedReports.AddNewReportCP;
import domain.web.featuresimpl.caseprocessing.experditedReports.NavigateToRegulatoryReportsPage;
import domain.web.featuresimpl.caseprocessing.experditedReports.VerifyReportTypeFilter_ELEM152366Impl;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import static data.enums.casesubmission.ReportType.EXPEDITED;
import static data.enums.casesubmission.ReportType.NON_EXPEDITED;
import static data.enums.casesubmission.reportscheduler.Destination.CLIENT_REVIEW;
import static data.enums.casesubmission.reportscheduler.Destination.SM_TEST_4;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;

public class VerifyReportTypeFilter_ELEM152366 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-152366")})
    @Description("Report Type Filter- Verify in Regulatory reports page")
    @Test(groups = {"ELEM-152366", "SmokeV8", "V8", "Promethium_SM_Smoke"})
    public void verifyReportTypeFilter_ELEM152366() {
        InboxComponentModel model = InboxComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-152366").getCSR_NUMBER().get(0)))
                .id(String.valueOf(TestData.csvMap.get("ELEM-152366").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getId())).trigger();
        add(new AddNewReportCP(getReportModel_Expedited())).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getId())).trigger();
        add(new AddNewReportCP(getReportModel_NonExpedited())).trigger();
        add(new NavigateToRegulatoryReportsPage()).trigger();
        add(new VerifyReportTypeFilter_ELEM152366Impl(getReportModel_Expedited(), getReportModel_NonExpedited())).trigger();
    }

    private ReportModel getReportModel_Expedited() {
        return new ReportModelBuilder()
                .destination(SM_TEST_4.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .reportType(EXPEDITED.getReportType())
                .build();
    }

    private ReportModel getReportModel_NonExpedited() {
        return new ReportModelBuilder()
                .destination(CLIENT_REVIEW.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .reportType(NON_EXPEDITED.getReportType())
                .build();
    }
}