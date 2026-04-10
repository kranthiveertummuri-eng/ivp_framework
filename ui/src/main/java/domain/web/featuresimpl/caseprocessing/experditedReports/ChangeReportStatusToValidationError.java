package domain.web.featuresimpl.caseprocessing.experditedReports;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.pages.APIPageFactory;
import repository.reportrepo.CommonReportRepository;

public class ChangeReportStatusToValidationError implements Feature {

    private final ReportModel reportModel;
    private final String caseNumber;
    private ICaseGrid caseGrid;

    public ChangeReportStatusToValidationError(String caseNumber, ReportModel reportModel) {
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

        CommonReportRepository.getReportRepository().changeReportStatusToValidationError(reportId);
    }
}
