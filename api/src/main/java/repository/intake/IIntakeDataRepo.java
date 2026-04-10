package repository.intake;

import data.enums.AppUser;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.ItemStatus;
import data.models.IntakeStatusModel;

import java.util.HashMap;
import java.util.List;

public interface IIntakeDataRepo {
    HashMap<String, Object> getIntakeObjectMap();

    HashMap<String, Object> getCaseObjectMap(String intakeId, String recordType);
    HashMap<String, Object> getCSRVersionObjectModel(String caseId);

    HashMap<String, Object> getCSRVersionObjectModel(String caseId, String recordTypeId);
    HashMap<String, Object> getCSRStudyObjectMap(String caseId);

    HashMap<String, Object> getCSRLiteratureObjectMap(String caseId);

    HashMap<String, Object> getCSRDocumentObjectMap(String caseId);

    HashMap<String, Object> getBaseCSRObjectMap(String caseId);

    HashMap<String, Object> getSourceDocumentObjectMap(String intakeId);

    HashMap<String, Object> getCSREventObjectMap(String intakeId);

    HashMap<String, Object> getCaseCPMap(String recordType);

    String getUpdatedIntakeStatusApexCode(ItemStatus status, String id);

    HashMap<String, Object> getCommentsNarrativeObjectModel(String caseId, String value);

    HashMap<String, Object> getPatientFirstNameObjectModel(String caseId, String value);

    List<HashMap<String, Object>> getIntakeStatusModel(IntakeStatusModel model);

    HashMap<String, Object> getSDObjectModel(DocumentExtractionStatusCIIB value);

    HashMap<String, Object> getIntakeOwnerModel(AppUser model);

}
