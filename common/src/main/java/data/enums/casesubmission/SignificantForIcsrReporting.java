package data.enums.casesubmission;

public enum SignificantForIcsrReporting {
    SIGNIFICANT("Significant"),
    NON_SIGNIFICANT("Non-Significant");
    private final String isSignificant;

    SignificantForIcsrReporting(String isSignificant){
        this.isSignificant = isSignificant;
    }

    public String getSignificant(){
        return isSignificant;
    }
}