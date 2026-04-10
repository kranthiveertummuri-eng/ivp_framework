package data.picklists;

public enum TypeofReportableEvent {


    REPORTABLE_SIDE_EFFECT("Reportable side-effect"),
    DETERIORATION_IN_THE_CHARACTERISTICS_OR_PERFORMANCE_OF_A_DEVICE("Deterioration in the characteristics or performance of a device"),
    USE_ERROR_DUE_TO_ERGONOMIC_FEATURES("Use-error due to ergonomic features"),
    INADEQUACY_IN_THE_INFORMATION_SUPPLIED_BY_THE_MANUFACTURER("Inadequacy in the information supplied by the manufacturer");

    public String getText() {
        return text;
    }

    private final String text;

    TypeofReportableEvent(String text) {
        this.text = text;
    }
}
