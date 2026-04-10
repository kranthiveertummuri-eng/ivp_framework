package data.enums.casesubmission.reportscheduler;

public enum ReportSpelialistGroup {
    MANAGER("Manager"),
    MEDICAL_REVIEWER("Medical Reviewer"),
    QUALITY_REVIEWER("Quality Reviewer");

    private final String reportSpelialistGroup;

    ReportSpelialistGroup(String reportSpelialistGroup){
        this.reportSpelialistGroup = reportSpelialistGroup;
    }

    public String getReportSpelialistGroup(){
        return reportSpelialistGroup;
    }
}