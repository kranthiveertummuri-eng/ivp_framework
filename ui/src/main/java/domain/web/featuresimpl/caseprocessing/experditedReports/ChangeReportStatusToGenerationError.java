package domain.web.featuresimpl.caseprocessing.experditedReports;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.models.caseSubmission.ReportModel;
import data.models.sfobjects.ReportStatus;
import data.picklists.ReportStatusPicklist;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import repository.reportrepo.CommonReportRepository;
import utils.TestContext;
import utils.wsc.api_query.CSRReportQuery;

import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelWithoutStatusNew;

public class ChangeReportStatusToGenerationError implements Feature {

    private final ReportModel reportModel;
    private final String caseNumber;
    private ICaseGrid caseGrid;

    public ChangeReportStatusToGenerationError(String caseNumber, ReportModel reportModel) {
        this.reportModel = reportModel;
        this.caseNumber = caseNumber;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        String reportId = APIPageFactory
                .getCSRReportQuery()
                .getReportIdByCaseNumber(caseNumber, reportModel.getDestination(),
                        reportModel.getReportForm(), AppUser.CASE_PROCESSING_SUPERVISOR);

        CommonReportRepository.getReportRepository().changeReportStatusToGenerationError(reportId);
    }
}
