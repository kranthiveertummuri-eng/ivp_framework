package web.promethium_sm.actionSecurity;

import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyAddReportPermissionsByCaseStatus_ELEM152500Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import static data.enums.casesubmission.reportscheduler.Destination.SM_TEST_4;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;

public class VerifyAddReportPermissionsByCaseStatusSM_ELEM152500 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-152500")})
    @Description("Action Security- CSR_REPORT_CREATE_CS- Verify for different case statuses in Submission app")
    @Test(groups = {"ELEM-152500", "FormalV8", "V8", "Promethium_SM_Formal"})
    public void verifyAddReportPermissionsByCaseStatusSM_ELEM152500Test() {
        CaseComponentModel caseModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-152500").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-152500").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new VerifyAddReportPermissionsByCaseStatus_ELEM152500Impl(caseModel)).trigger();

    }

    private ReportModel getReportModel() {
        return new ReportModelBuilder()
                .destination(SM_TEST_4.getDestination())
                .reportForm(CIOMS_I.getReportForm())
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
}