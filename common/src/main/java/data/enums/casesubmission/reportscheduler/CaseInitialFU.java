package data.enums.casesubmission.reportscheduler;

public enum CaseInitialFU {
    NA("N/A"),
    INITIAL("Initial"),
    FU1("FU1"),
    FU1_NEW("FU (1)"),
    FU2("FU2"),
    FU3("FU3");

    private final String caseInitialFU;

    CaseInitialFU(String caseInitialFU){
        this.caseInitialFU = caseInitialFU;
    }

    public String getCaseVersion(){
        return caseInitialFU;
    }
}
