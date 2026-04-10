package domain.web.featuresimpl.caseprocessing.experditedReports;

import data.enums.AppUser;
import data.models.caseSubmission.ReportModel;
import data.picklists.ReportStatusPicklist;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.pages.APIPageFactory;
import repository.reportrepo.CommonReportRepository;

public class ChangeReportStatusToTransmissionError implements Feature {

    private final ReportModel reportModel;
    private final String caseNumber;
    private ICaseGrid caseGrid;

    public ChangeReportStatusToTransmissionError(String caseNumber, ReportModel reportModel) {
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

       CommonReportRepository.getReportRepository().changeReportStatusToTransmissionError(reportId);
    }
}
