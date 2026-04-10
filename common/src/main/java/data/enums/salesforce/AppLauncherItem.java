package data.enums.salesforce;

public enum AppLauncherItem {
    REPORT_SHEDULRES("Report Schedules");

    private final String value;

    AppLauncherItem(String s) {
        this.value = s;
    }

    public String getAppLauncherItem() {
        return value;
    }
}
