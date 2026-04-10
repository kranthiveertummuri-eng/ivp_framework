package data.enums.caseintake;

import lombok.AllArgsConstructor;
import lombok.Getter;
import utils.LocalizationUtils;

@Getter
@AllArgsConstructor
public enum ItemStatus {
    ACCEPTED("ACCEPTED", "Accepted", null),
    AFFILIATE_NEW("AFF_NEW", "Affiliate New", null),
    AFFILIATE_INTAKE("AFF_INTAKE", "Affiliate Intake", null),
    AFFILIATE_COMPLETE("AFF_COMPLETE", "Affiliate Complete", null),
    DUPLICATE("DUPLICATE", "Duplicate", null),
    NEW("NEW", "New", null),
    IN_PROGRESS("IN_PROGRESS", "In Progress", null),
    PENDING("PENDING", "Pending", null),
    PENDING_AS_FOLLOWUP("PENDING_AS_FUP", "Pending As Follow-Up", null),
    MARKED_AS_DUPLICATE("MARKED_AS_DUPLICATE", "Marked As Duplicate", null),
    MARKED_AS_FOLLOWUP("MARKED_AS_FUP", "Marked As Follow-Up", null),
    MARKED_AS_INITIAL("MARKED_AS_INIT", "Marked As Initial", null),
    FOLLOWUP_CREATED("FUP_CREATED", "Follow-Up Created", null),
    NEW_CASE_CREATED("NEW_CASE_CREATED", "New Case Created", "StatusIcons/icons/NewCaseCreated.png"),
    ERROR_CASE_NOT_CREATED("ERROR_CASE_NOT_CREATED", "External Error Case not Created", null),
    PENDING_AS_INITIAL("PENDING_AS_INITIAL", "Pending as Initial", "StatusIcons/icons/pendingasinitial.png"),
    TRIAGE_INPROGRESS("TRIAGE INPROGRESS", "Triage Inprogress", "null"),
    TRIAGE_PENDING("TRIAGE PENDING", "Triage Pending", "null"),
    TRIAGE_ACCEPTED("TRIAGE ACCEPTED", "Triage Accepted", "null"),
    TRIAGE_REJECTED("TRIAGE REJECTED", "Triage Rejected", "null"),
    TRIAGE_COMPLETED("TRIAGE COMPLETED", "Triage Completed", "null"),
    INVALID("INVALID", "Invalid", null),
    ARCHIVED("ARCHIVED", "Archived", "null"),
    EXT_ERROR_CASE_NOT_CREATED("EXT_ERROR_CASE_NOT_CREATED", "External Error Case not Created", null),
    INT_ERROR_CASE_NOT_CREATED("ERROR_CASE_NOT_CREATED", "Internal Error Case not Created", null),
    INT_ERROR_FOLLOWUP_NOT_CREATED("FUP_NOT_CREATED", "Internal Error Followup not Created", null);

    private final String apiName, label, icon;

    public String getLabel(){
        return LocalizationUtils.translate(label);
    }
}
