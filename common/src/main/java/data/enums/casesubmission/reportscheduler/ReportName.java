package data.enums.casesubmission.reportscheduler;

public enum ReportName {
    CLIENT_REVIEW_CIOMS_SERIOUS_RELATED_LISTED("INI OTH Client Review 7d CIOMS-I S L R"),
    CLIENT_REVIEW_CIOMS_NOT_SERIOUS_NOT_RELATED_UNLISTED("INI OTH Client Review 90d CIOMS-I NS U NR"),
    CLIENT_REVIEW_CIOMS_NOT_SERIOUS_NOT_RELATED_UNLISTED_7D("INI OTH Client Review 7d CIOMS-I NS U NR"),
    CLIENT_REVIEW_CIOMS_NOT_SERIOUS_NOT_RELATED_LISTED("INI OTH Client Review 7d CIOMS-I NS L NR"),
    CLIENT_REVIEW_CIOMS_SERIOUS_NOT_RELATED_LISTED("INI OTH Client Review 7d CIOMS-I S L NR"),
    CLIENT_REVIEW_CIOMS_NOT_SERIOUS_RELATED_LISTED("INI OTH Client Review 7d CIOMS-I NS L R"),
    CLIENT_REVIEW_CIOMS("INI OTH Client Review 7d CIOMS-I"),
    CASE("Case"),
    VERSION("Version");

    private final String reportName;

    ReportName(String reportName){
        this.reportName = reportName;
    }

    public String getReportName(){
        return reportName;
    }
}
