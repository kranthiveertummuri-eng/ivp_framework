package utils.wsc.api_query;

import data.enums.AppUser;

import java.util.List;

public interface ICSRReportQuery {

    List<String> getCaseReportsIdsByCaseId(String caseId, AppUser user);

    String getReportIdByCaseNumber(String caseNumber, String destination, String reportform, AppUser user);
}