package data.enums.casesubmission.reportscheduler;

public enum DateType {
    APPROVED_DATE("Approved Date"),
    AWARE_DATE("Aware Date"),
    MRD_DATE("MRD"),
    DUE_DATE("Due Date"),
    GENERATED_DATE("Generated Date"),
    SCHEDULED_DATE("Scheduled Date"),
    DATE_SUBMITTED("Date Submitted"),
    DATE_TRANSMITTED("Date Transmitted");

    private final String dateType;

    DateType(String dateType){
        this.dateType = dateType;
    }

    public String getDateType(){
        return dateType;
    }
}
