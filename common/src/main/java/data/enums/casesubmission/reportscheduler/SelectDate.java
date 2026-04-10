package data.enums.casesubmission.reportscheduler;

public enum SelectDate {
    ALL("All"),
    CUSTOM("Custom"),
    LAST_30("Last 30 Days"),
    LAST_90("Last 90 Days"),
    LAST_180("Last 180 Days"),
    LAST_365("Last 365 Days");

    private final String selectDate;

    SelectDate(String selectDate){
        this.selectDate = selectDate;
    }

    public String getSelectDate(){
        return selectDate;
    }
}
