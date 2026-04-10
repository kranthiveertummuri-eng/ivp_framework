package repository.reportrepo.approvalrequired;


import data.models.sfobjects.RecordModel;

import java.util.List;


public interface IApprovalRequiredReportDataRepo {

    List<RecordModel> getApprovalRequiredReports();

    List<RecordModel> getApprovalRequiredE2BReports();

    List<RecordModel> getReportByCaseId(String caseId);

    List<RecordModel> getReportByCaseNumber(String caseNumber);
}