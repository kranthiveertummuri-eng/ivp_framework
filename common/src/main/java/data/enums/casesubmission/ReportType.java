package data.enums.casesubmission;

public enum ReportType {
    EXPEDITED("Expedited"),
    NON_EXPEDITED("Non-Expedited"),
    NON__EXPEDITED("Non_Expedited");
    private final String reportType;

    ReportType(String reportType){
        this.reportType = reportType;
    }

    public String getReportType(){
        return reportType;
    }
}