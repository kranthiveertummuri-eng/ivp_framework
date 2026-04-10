package domain.web.featuresimpl.whole_test.promethium_sm;

import data.constans.UIStrings;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseprocessing.PassSubmissionStageFeature;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.SubmissionsBaseFeature;
import domain.web.pageobjects.pages.submissions.submissionsworklist.ISubmissionsWorklistPage;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyAddReportPermissionsByCaseStatus_ELEM152500Impl extends SubmissionsBaseFeature implements Feature {

    private CaseComponentModel caseModel;
    private ISubmissionsWorklistPage worklistPage;

    public VerifyAddReportPermissionsByCaseStatus_ELEM152500Impl(CaseComponentModel caseModel) {
        this.caseModel = caseModel;
    }

    @Override
    public void init() {
        IGlobalHeader globalHeader = new GlobalHeader();
        if (!globalHeader.isCSOpen()) {
            waitForHTML();
            globalHeader
                    .openAppLauncher()
                    .openApplication(SfAppName.SUBMISSIONS.getValue());
        }
        globalHeader.verifyAppName(SfAppName.SUBMISSIONS.getValue());
        openReportSchedulerPage();
    }

    @Override
    public void execute() {
        //Search for Case with SM Stage on Submissions app
        SubmissionsPageFactory
                .getSubmissionsPage()
                .expandSearchParameters()
                .fillSearchFields(SubmissionsSearchParametersDto
                        .builder()
                        .caseNumber(caseModel.getCaseNumber())
                        .build())
                .clickSearchButton();

        //Verify Add New button is enabled
        SubmissionsPageFactory
                .getReportSchedulerCaseList()
                .reportSchedulerTableCases()
                .getCaseGrid(caseModel.getCaseNumber())
                .verifyAddNewButtonEnabled();

        //Open Case in CP App
        new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId()).execute();
        //Move case to closed stage
        PassSubmissionStageFeature passSubmissionStageFeature = new PassSubmissionStageFeature(UIStrings.CORRECTED_DATA);
        passSubmissionStageFeature.init();
        passSubmissionStageFeature.execute();

        //Open SM Page
        IGlobalHeader globalHeader = new GlobalHeader();
        globalHeader
                .openAppLauncher()
                .openApplication(SfAppName.SUBMISSIONS.getValue());
        globalHeader.verifyAppName(SfAppName.SUBMISSIONS.getValue());
        openReportSchedulerPage();

        //Verify Add Button is disabled in closed stage
        SubmissionsPageFactory
                .getSubmissionsPage()
                .expandSearchParameters()
                .fillSearchFields(SubmissionsSearchParametersDto
                        .builder()
                        .caseNumber(caseModel.getCaseNumber())
                        .build())
                .clickSearchButton();

        SubmissionsPageFactory
                .getReportSchedulerCaseList()
                .reportSchedulerTableCases()
                .verifyIsTableEmpty();

    }
}
