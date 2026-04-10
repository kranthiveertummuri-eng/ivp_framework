package domain.web.featuresimpl.submissions;

import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import utils.TestContext;

import java.util.List;

import static data.enums.casesubmission.Status.COMPLETE;

public class DeleteAllReportsForCaseFeature implements Feature {
    private final CaseComponentModel caseComponentModel;
    private List<String> reportsRecordID;

    public DeleteAllReportsForCaseFeature(CaseComponentModel caseComponentModel) {
        this.caseComponentModel = caseComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        SubmissionsPageFactory
                .getNavigationPanel()
                .openRegulatoryReports()
                .verifyScheduleStatusChanged(COMPLETE.getStatus());

        reportsRecordID = APIPageFactory.getCSRReportQuery()
                .getCaseReportsIdsByCaseId(caseComponentModel.getCaseId(), TestContext.getAppUser());
        APIPageFactory.getRestAPIUpdateQuery().deleteCaseReports(reportsRecordID, TestContext.getAppUser());
    }
}
