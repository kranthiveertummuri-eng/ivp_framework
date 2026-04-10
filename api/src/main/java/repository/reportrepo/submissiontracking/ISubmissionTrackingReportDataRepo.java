package repository.reportrepo.submissiontracking;


import data.models.sfobjects.RecordModel;

import java.util.List;

public interface ISubmissionTrackingReportDataRepo {

    List<RecordModel> getSubmissionTrackingReports();

    List<RecordModel> getSubmissionTrackingReportsForEUUser();

    String getReportStatusIdByStatusName(String statusName);

    String getAckIdByAckCode(String ackId);

    List<RecordModel> getReportFormIdByName(String reportFormName);

    List<RecordModel> getReportWithAckDocument();

    List<RecordModel> getSubmissionTrackingReportsWithReportFormAndTime(String reportForm, String dateType, String hour);

    List<RecordModel> getRecordsWithDocumentDateAttached(String reportForm, String dateType, String hour);
}