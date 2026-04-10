package repository.reportrepo.regulatoryreports;


import data.models.sfobjects.RecordModel;

import java.util.List;


public interface RegulatoryReportDataRepo {

    List<RecordModel> getCasesIdWithNotSuspectedProducts();

    List<RecordModel> getCasesIdWithSuspectedProducts();

    List<RecordModel> getReportsByStatusAndOutputType(String status, String outputType);

    List<RecordModel> getReportsIdWithDocumentByReportStatus(String status);

    List<RecordModel> getReports();

    List<RecordModel> getCases();

    List<RecordModel> getProductLicenseByCaseId(String caseId);

    List<RecordModel> getProductByCaseId(String caseId);

}