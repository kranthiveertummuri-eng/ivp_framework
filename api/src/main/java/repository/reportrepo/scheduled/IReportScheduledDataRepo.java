package repository.reportrepo.scheduled;


import data.models.sfobjects.RecordModel;
import io.qameta.allure.Step;

import java.util.List;


public interface IReportScheduledDataRepo {

    List<RecordModel> getReports();

    List<RecordModel> getSchedulerReports();

    List<RecordModel> getReportsWithDestination(String destination);

    List<RecordModel> getSchedulerReportsByStatus(String status);

    List<RecordModel> getDataEntryReportsByStatus(String status);

    List<RecordModel> getDataEntryReportsByCaseNumber(String caseNumber);

    List<RecordModel> getReportsWithGenerationErrorStatus();

    List<RecordModel> getReportsWithScheduledStatus();

    List<RecordModel> getSchedulerReportsByCaseId(String caseId);

    List<RecordModel> getReportByCaseId(String caseId);

    List<RecordModel> getSchedulerReportsByCaseMrdAndVersion(String initialOrFu, String hour);

    @Step("")
    List<RecordModel> getDocsForInclusionInFinalReport(String caseId);

    @Step("get Docs Report")
    List<RecordModel> getDocsForReport(String caseId);

    List<RecordModel> getLicenseNamesByCode(String licenseCode);
}