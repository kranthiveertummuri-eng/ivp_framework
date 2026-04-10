package data.enums.caseintake;

public enum ItemsCategory {
    ALL("ALL"),
    GLOBAL("GLOBAL"),
    MY("My Worklist"),
    ACCEPTED("Accepted"),
    GENERAL("General Worklist"),
    TRIAGE("Triage Worklist"),
    ALL_CASES("All Cases"),
    ALL_TASKS("All Milestones/Tasks"),
    AFFILIATE("Affiliate"),
    RECENTLY_VIEWED("Recently Viewed"),
    RECENTLY_VIEWED_JP("最近参照したデータ"),
    COMPLETED("Completed"),
    ASSIGNED("Recently Viewed"),
    CUSTOM_CATEGORY("TEST_CATEGORY_AUTOMATION"),
    DATA_ENTRY_USER_GROUP("Data Entry User Group"),
    ALL_OPEN_CASES("All Open Cases"),
    FINALIZATION_USER_GROUP("Finalization User Group"),
    MEDICAL_REVIEW_USER_GROUP("Medical Review User Group"),
    MY_CASES("My Cases"),
    NOT_ASSIGNED("Not Assigned"),
    MY_OPEN_CASES("My Open Cases"),
    POLONIUM_INBOX_WORKLIST("Polonium Inbox Worklist"),
    POLONIUM_INTAKE_WORKLIST("Polonium Intake Worklist"),
    ARCHIVED("Archived"),
    AUTOMATION("Automation"),
    INVALID("Invalid"),
    DELETED_CASES("Deleted Cases"),
    DELETED_CASE_VERSIONS("Deleted Case Versions");

    private final String item;

    ItemsCategory(String item) {
        this.item = item;
    }

    public String getCategory() {
        return item;
    }
}