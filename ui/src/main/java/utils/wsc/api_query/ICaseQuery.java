package utils.wsc.api_query;

import data.picklists.CaseStatus;
import data.enums.AppUser;

public interface ICaseQuery {

    String getCaseIdByCaseNumber(String caseNumber, AppUser user);

    String getCSRNumberByCaseId(String caseId, AppUser user);

    String getCaseNumberByCSRId(String csrId, AppUser user);

    String getCaseNumberByIntakeId(String intakeId);

    public String getFirstDueDateByCaseId(String caseId);

    String getIdByIntakeId(String intakeId);

    String getIdByIntakeId(String intakeId, AppUser owner);

    String getIdByStatus(CaseStatus status);

    String getCaseOwnerIdById(String id, AppUser user);

    String getMRDByCaseId(String caseId, AppUser user);
    String getMrdJustificationOtherByIntakeName(String intakeName, AppUser user);

    boolean isUserPIICheckboxSelected(String userName, AppUser userModel);
    String getCopiedCaseIdFromCSRNumber(String caseNumber, AppUser user);
}
