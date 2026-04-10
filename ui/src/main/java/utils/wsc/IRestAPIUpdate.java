package utils.wsc;

import data.enums.AppUser;

import java.util.List;

public interface IRestAPIUpdate {

    IRestAPIUpdate deleteCaseReports(List<String> reportsRecordID, AppUser user);

    IRestAPIUpdate deleteReport(String caseReportsID, String sessionID);

    IRestAPIUpdate updateEventStartEndDate(String eventId, String startDate, String endDate);

    IRestAPIUpdate updateEventHospitalizationStartEndDate(String eventHospitalizationId, String startDate, String endDate);
}