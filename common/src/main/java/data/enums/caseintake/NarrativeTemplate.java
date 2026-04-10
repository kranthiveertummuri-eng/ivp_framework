package data.enums.caseintake;

public enum NarrativeTemplate {
    SPONTANEOUS_NARRATIVE("Spontaneous Narrative"),
    STUDY_NARRATIVE("Study Narrative"),
    LICENSE_PARTNER_REGULATORY_AUTHORITY_NARRATIVE("License Partner/Regulatory Authority Narrative");

    public String getText() {
        return text;
    }

    private final String text;

    NarrativeTemplate(String text) {
        this.text = text;
    }
}
