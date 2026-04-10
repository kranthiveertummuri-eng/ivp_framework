package data.picklists;

public enum DeviceReportType {
    ADVERSE_EVENT("Adverse Event"),
    PRODUCT_PROBLEM("Product Problem"),
    ADVERSE_EVENT_AND_PRODUCT_PROBLEM("Adverse Event & Product Problem");

    public String getText() {
        return text;
    }

    private final String text;

    DeviceReportType(String text) {
        this.text = text;
    }
}
