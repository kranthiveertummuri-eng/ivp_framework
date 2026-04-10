package data.picklists;

public enum CauseOfDeathAutopsyResult {
    CAUSE_OF_DEATH("Cause of Death", "1"),
    AUTOPSY_RESULT("Autopsy Result", "2"),
    ;

    public String getLabel() {
        return label;
    }
    public String getEvaluationTypeCode() {
        return evaluationTypeCode;
    }

    private final String label;
    private final String evaluationTypeCode;

    CauseOfDeathAutopsyResult(String label, String evaluationTypeCode) {
        this.label = label;
        this.evaluationTypeCode = evaluationTypeCode;
    }
}
