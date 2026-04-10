package repository.caserepo;



import data.models.sfobjects.RecordModel;

import java.util.List;


public interface ICaseDataRepo {

    List<RecordModel> getScheduledCases();

    List<RecordModel> getSuspectRecordsForDataEntryCases();

    List<RecordModel> getSuspectRecordsForSubmissionCases();

    List<RecordModel> getSubmissionCases();

    List<RecordModel> getClosedCases();

    List<RecordModel> getArchivedCases();

    List<RecordModel> getReadyForSubmissionCases();

    List<RecordModel> getCasesWithId(String id);

    List<RecordModel> getCaseCsrNumberById(String id);

    List<RecordModel> getCaseIdByCsrNumber(String csrNumber);

    List<RecordModel> getCSRCases();
}