package domain.web.featuresimpl.whole_test.promethium_sm;

import data.dto.SubmissionsSearchParametersDto;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import utils.DateUtil;
import utils.TestContext;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Map;

import static data.enums.casesubmission.SignificantForIcsrReporting.NON_SIGNIFICANT;
import static data.enums.casesubmission.SignificantForIcsrReporting.SIGNIFICANT;
import static data.enums.casesubmission.reportscheduler.Destination.CLIENT_REVIEW;
import static data.enums.casesubmission.reportscheduler.Destination.SM_TEST_4;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;

public class ELEM_151576_VerifySignificantFilterOnSM_Impl implements Feature {

    private CaseComponentModel caseModel_significant;
    private CaseComponentModel caseModel_Insignificant;

    public ELEM_151576_VerifySignificantFilterOnSM_Impl(CaseComponentModel caseModel_significant, CaseComponentModel caseModel_Insignificant){
        this.caseModel_significant = caseModel_significant;
        this.caseModel_Insignificant = caseModel_Insignificant;
    }
    @Override
    public void init() {
    }

    @Override
    public void execute() {
        //Add Client Review Destination Report in Case 1
        SubmissionsPageFactory
                .getSubmissionsPage()
                .expandSearchParameters()
                .fillSearchFields(SubmissionsSearchParametersDto
                        .builder()
                        .caseNumber(caseModel_significant.getCaseNumber())
                        .build())
                .clickSearchButton();

        SubmissionsPageFactory
                .getReportSchedulerCaseList()
                .reportSchedulerTableCases()
                .getCaseGrid(caseModel_significant.getCaseNumber())
                .clickAddNew()
                .fillReportDetails(reportModel_ClientReview())
                .save();

        //Add SM Test 4 PDF Destination Report in Case 2
        SubmissionsPageFactory
                .getSubmissionsPage()
                .expandSearchParameters()
                .fillSearchFields(SubmissionsSearchParametersDto
                        .builder()
                        .caseNumber(caseModel_Insignificant.getCaseNumber())
                        .build())
                .clickSearchButton();

        SubmissionsPageFactory
                .getReportSchedulerCaseList()
                .reportSchedulerTableCases()
                .getCaseGrid(caseModel_Insignificant.getCaseNumber())
                .clickAddNew()
                .fillReportDetails(reportModel_SMTest4())
                .save();


        //Generate Random date to update it as MRD
        Calendar mrd = DateUtil.randomCalendarDate();
        SimpleDateFormat format1 = new SimpleDateFormat("MMM d, yyyy");
        String formatted = format1.format(mrd.getTime());
        System.out.println(formatted);

        //Update case MRD to make it unique to put a filter on SM screen
        APIPageFactory
                .getAPIUpdate()
                .changeMRDDateForCase(caseModel_significant.getCaseId(), mrd, TestContext.getAppUser())
                .changeMRDDateForCase(caseModel_Insignificant.getCaseId(), mrd, TestContext.getAppUser());

        //Step -7
//        Select Significant for ICSR Reporting as Significant
//        Result set should have Case 1 - caseModel_significant
        SubmissionsPageFactory
                .getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(SubmissionsSearchParametersDto
                        .builder()
                        .manufacturerReceiptStartDate(formatted)
                        .manufacturerReceiptEndDate(formatted)
                        .significantForISCRReporting(Map.of(SIGNIFICANT.getSignificant(),true, NON_SIGNIFICANT.getSignificant(), false))
                        .build())
                .clickSearchButton();

        SubmissionsPageFactory
                .getReportSchedulerCaseList()
                .reportSchedulerTableCases()
                .verifyCaseNumber(caseModel_significant.getCaseNumber())
                .verifyRowsCount(1);

        //Step-8
//        Select Significant for ICSR Reporting as Non-Significant
//        Result set should have Case 2 - CaseModel_insignificant
        SubmissionsPageFactory
                .getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(SubmissionsSearchParametersDto
                        .builder()
                        .manufacturerReceiptStartDate(formatted)
                        .manufacturerReceiptEndDate(formatted)
                        .significantForISCRReporting(Map.of(SIGNIFICANT.getSignificant(),false,
                                NON_SIGNIFICANT.getSignificant(), true))
                        .build())
                .clickSearchButton();

        SubmissionsPageFactory
                .getReportSchedulerCaseList()
                .reportSchedulerTableCases()
                .verifyCaseNumber(caseModel_Insignificant.getCaseNumber())
                .verifyRowsCount(1);

        //Step-9
//        Select Significant for ICSR Reporting as Significant & select Destination as Client Review
//        Result set should have Case 1 - caseModel_significant
        SubmissionsPageFactory
                .getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(SubmissionsSearchParametersDto
                        .builder()
                        .manufacturerReceiptStartDate(formatted)
                        .manufacturerReceiptEndDate(formatted)
                        .significantForISCRReporting(Map.of(SIGNIFICANT.getSignificant(),true,
                                NON_SIGNIFICANT.getSignificant(), false))
                        .destination(Map.of(CLIENT_REVIEW.getDestination(),true))
                        .build())
                .clickSearchButton();

        SubmissionsPageFactory
                .getReportSchedulerCaseList()
                .reportSchedulerTableCases()
                .verifyCaseNumber(caseModel_significant.getCaseNumber())
                .verifyRowsCount(1);

        //Step-10
//        Select Significant for ICSR Reporting as Significant & select Destination as SM - Test 4 PDF
//        No result should be present
        SubmissionsPageFactory
                .getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(SubmissionsSearchParametersDto
                        .builder()
                        .manufacturerReceiptStartDate(formatted)
                        .manufacturerReceiptEndDate(formatted)
                        .significantForISCRReporting(Map.of(SIGNIFICANT.getSignificant(),true,
                                NON_SIGNIFICANT.getSignificant(), false))
                        .destination(Map.of(SM_TEST_4.getDestination(),true, CLIENT_REVIEW.getDestination(), false))
                        .build())
                .clickSearchButton();

        SubmissionsPageFactory
                .getReportSchedulerCaseList()
                .reportSchedulerTableCases()
                .verifyRowsCount(0);

        //Step-11
//        Select Significant for ICSR Reporting as Non-Significant & select Destination as Client Review
//        No result should be present
        SubmissionsPageFactory
                .getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(SubmissionsSearchParametersDto
                        .builder()
                        .manufacturerReceiptStartDate(formatted)
                        .manufacturerReceiptEndDate(formatted)
                        .significantForISCRReporting(Map.of(SIGNIFICANT.getSignificant(),false,
                                NON_SIGNIFICANT.getSignificant(), true))
                        .destination(Map.of(SM_TEST_4.getDestination(),false, CLIENT_REVIEW.getDestination(), true))
                        .build())
                .clickSearchButton();

        SubmissionsPageFactory
                .getReportSchedulerCaseList()
                .reportSchedulerTableCases()
                .verifyRowsCount(0);

        //Step-12
//        Select Significant for ICSR Reporting as Non-Significant & select Destination as SM - Test 4 PDF
//        Result set should have Case 2
        SubmissionsPageFactory
                .getSubmissionsPage()
                .expandSearchParameters()
                .clickClearButton()
                .fillSearchFields(SubmissionsSearchParametersDto
                        .builder()
                        .manufacturerReceiptStartDate(formatted)
                        .manufacturerReceiptEndDate(formatted)
                        .significantForISCRReporting(Map.of(SIGNIFICANT.getSignificant(),false,
                                NON_SIGNIFICANT.getSignificant(), true))
                        .destination(Map.of(SM_TEST_4.getDestination(),true, CLIENT_REVIEW.getDestination(), false))
                        .build())
                .clickSearchButton();

        SubmissionsPageFactory
                .getReportSchedulerCaseList()
                .reportSchedulerTableCases()
                .verifyCaseNumber(caseModel_Insignificant.getCaseNumber())
                .verifyRowsCount(1);
    }

    public ReportModel reportModel_SMTest4(){
        return new ReportModelBuilder()
                .destination(SM_TEST_4.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .build();
    }

    public ReportModel reportModel_ClientReview(){
        return new ReportModelBuilder()
                .destination(CLIENT_REVIEW.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .build();
    }
}
