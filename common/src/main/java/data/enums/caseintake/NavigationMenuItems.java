package data.enums.caseintake;

public enum NavigationMenuItems {

    HOME("HOME", "ホーム"),
    INBOX_ITEMS("Inbox Items", "インボックスアイテム"),
    CASES("Cases", "ケース"),
    CSR_LOCAL("CSR Local", ""),
    //CSR_LOCAL("Local Management", ""),
    TASKS("Tasks", "タスク"),
    SUBMISSIONS("Submissions", ""),
    INTAKE_ITEMS("Intake Items", "インテイクアイテム"),
    INTAKE_ITEM("Intake Item", "インテイクアイテム"),
    INTAKE_DASHBOARD("Intake Dashboard","インテイクダッシュボード"),
    AUDIT_TRAIL("Audit Trail", "");

    private final String item;
    private final String jpItem;

    NavigationMenuItems(String item, String jpItem) {
        this.jpItem = jpItem;
        this.item = item;
    }

    public String getMenuItem() {
        return item;
    }

    public String getJpMenuItem() {
        return jpItem;
    }
}
