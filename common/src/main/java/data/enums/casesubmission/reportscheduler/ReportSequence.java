package data.enums.casesubmission.reportscheduler;

public enum ReportSequence {

    NULLIFICATION("Nullification"),
    AMENDMENT("Amendment"),
    DOWNGRADE("Downgrade");


    private final String reportSequence;

    ReportSequence(String reportSequence){
        this.reportSequence = reportSequence;
    }

    public String getReportSequence(){
        return reportSequence;
    }
}
