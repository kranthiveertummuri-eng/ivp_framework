package data.enums.casesubmission.reportscheduler;

public enum CaseVersion {
    V0("0"),
    V1("1"),
    V2("2"),
    V3("3"),
    EMPTY_CASE_VERSION("");

    private final String caseVersion;

    CaseVersion(String caseVersion){
        this.caseVersion = caseVersion;
    }

    public String getCaseVersion(){
        return caseVersion;
    }
}