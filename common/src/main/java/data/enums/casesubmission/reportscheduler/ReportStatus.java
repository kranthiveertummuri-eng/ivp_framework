package data.enums.casesubmission.reportscheduler;

public enum ReportStatus {
    TRANSMISSION_ERROR("TRANSMISSION_ERROR");
    private final String reportStatus;

    ReportStatus(String reportStatus){
        this.reportStatus = reportStatus;
    }

    public String getReportStaus(){
        return reportStatus;
    }
}