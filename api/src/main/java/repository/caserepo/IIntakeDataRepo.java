package repository.caserepo;

import java.util.HashMap;


public interface IIntakeDataRepo {

    HashMap<String, Object> getIntakeObjectMap();

    HashMap<String, Object> getCaseObjectMap(String intakeId, String recordType);

    HashMap<String, Object> getCSRVersionObjectModel(String caseId);
}