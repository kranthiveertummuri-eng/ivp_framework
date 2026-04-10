package repository.reportrepo.readyforsubmission;

import data.models.sfobjects.RecordModel;
import io.qameta.allure.Step;

import java.util.List;


public interface ISubmissionReportDataRepo {

    List<RecordModel> getReports();

    List<RecordModel> getReportByCaseId(String caseId);

    List<RecordModel> getReportByCaseCsrNumber(String csrNumber);

    List<RecordModel> getReportForInitialCaseByCaseCsrNumber(String csrNumber);

    List<RecordModel> getReportForFollowUpCaseByCaseCsrNumber(String csrNumber, String caseVersionNumber);

    @Step("Get report by csrNumber: {csrNumber}")
    List<RecordModel> getReportByCaseCsrNumberForAnyTab(String csrNumber);

    List<RecordModel> getReadyForSubmissionReports();

    List<RecordModel> getAllReadyForSubmissionReports();

    List<RecordModel> getReadyForSubmissionE2BReports();

    List<RecordModel> getReadyForSubmissionAllDetailsReports();

    List<RecordModel> getReportFormIdByReportFormName(String reportForm);
}