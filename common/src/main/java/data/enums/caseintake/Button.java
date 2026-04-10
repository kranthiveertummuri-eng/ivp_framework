package data.enums.caseintake;

import lombok.AllArgsConstructor;
import lombok.Getter;
import utils.LocalizationUtils;

@Getter
@AllArgsConstructor
public enum Button {
    SAVE("Save"),
    SAVE_AND_NEW("Save & New"),
    CANCEL("Cancel"),
    UPLOAD("Upload"),
    EDIT("Edit"),
    NEW("New"),
    DUPLICATE_SEARCH("Duplicate Search"),
    REDACT("Redact"),
    AFFILIATE_COMPLETE("Affiliate Complete"),
    DOCUMENT_PROCESSING("Document processing"),
    DELETE("Delete"),
    UNDELETE("Undelete"),
    YES("Yes"),
    NO("No"),
    CONTINUE("Continue"),
    PROCEED_ANYWAY("Proceed anyway"),
    PROCEED("Proceed"),
    GO_BACK("Go back"),
    BACK("Back"),
    ARCHIVE("Archive"),
    PRINT("Print"),
    BULK_PRINT("Bulk print"),
    UNARCHIVE("Unarchive"),
    COMMENT("Comment"),
    CREATE_NEW_CASE("Create New Case"),
    ON_HOLD("On Hold"),
    RELEASE_HOLD("Release Hold"),
    MARK_AS_INVALID("Mark as Invalid"),
    MARK_AS_VALID("Mark as Valid"),
    NEW_TASK("New Task"),
    RECALCULATE("Recalculate"),
    COMPARE("Compare"),
    SEARCH("Search"),
    CLEAR("Clear"),
    SEARCH_PARAMETERS("Search parameters"),
    OPEN_IN_NEW_WINDOW("Open In New Window"),
    CLOSE("Close"),
    ACCEPT("Accept"),
    ADD("Add"),
    DELETE_GROUP("Delete Group"),
    REPLACE("Replace"),
    CREATE_NEW("Create New"),
    SUBMIT("Submit"),
    OK("OK"),
    SEND_QUERY_LETTER("Send Query Letter"),
    SEND_FOR_PROCESS("Send for Processing"),
    REPROCESS("Reprocess"),
    ASSIGN_TO_SELF("Assign To Self"),
    REFRESH("Refresh"),
    CHANGE_OWNER("Change Owner"),
    APPLY("Apply"),
    AUTO_CALCULATE_TARGET_BU("Auto-Calculate Target BU"),
    DISMISS("Dismiss"),
    DISMISS_AND_CLOSE("Dismiss and Close"),
    ASSIGN_BACK_TO_THE_CURRENT_BUSINESS_UNIT("Assign back to the current Business Unit"),
    ASSIGN_BACK_TO_THE_QUEUE("Assign back to the Queue");

    private final String name;

    public String getName() {
        return LocalizationUtils.translate(name);
    }
}
