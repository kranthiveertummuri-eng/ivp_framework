package data.picklists;

import lombok.AllArgsConstructor;
import lombok.Getter;
import utils.LocalizationUtils;

@Getter
@AllArgsConstructor
public enum Status {
    NEW("New"),
    IN_PROGRESS("In Progress"),
    ACCEPTED("Accepted"),
    ARCHIVED("Archived"),
    INVALID("Invalid"),
    INVALID_CASE("Invalid Case"),
    VALID_CASE("Valid Case"),
    AFFILIATE_NEW("Affiliate New"),
    AFFILIATE_INTAKE("Affiliate Intake"),
    AFFILIATE_COMPLETE("Affiliate Complete"),
    NEW_CASE_CREATED("New Case Created"),
    DUPLICATE("Duplicate"),
    MARKED_AS_FOLLOW_UP("Marked As Follow-Up"),
    MARKED_AS_DUPLICATE("Marked As Duplicate"),
    FOLLOW_UP_CREATED("Follow-Up Created"),
    INACTIVE("Inactive"),
    ACTIVE("Active"),
    DATA_ENTRY("Data Entry"),
    SUBMISSION("Submission"),
    ERROR_FOLLOW_UP_NOT_CREATED("Error: Follow-Up Not Created"),
    FU1("FU (1)"),
    FU2("FU (2)"),
    PENDING_AS_FOLLOW_UP("Pending As Follow-Up"),
    PENDING_AS_INITIAL("Pending As Initial"),

    DELETED("Deleted"),
    INTERNAL_ERROR_FOLLOW_UP_NOT_CREATED("Internal Error Follow up not Created"),
    EXTERNAL_ERROR_CASE_NOT_CREATED("External Error Case not Created"),
    INTERNAL_ERROR_CASE_NOT_CREATED("Internal Error Case not Created");


    private String name;
    public String getName() {

        return LocalizationUtils.translate(name);
    }
}
