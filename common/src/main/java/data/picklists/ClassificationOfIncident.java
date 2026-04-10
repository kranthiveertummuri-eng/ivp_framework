package data.picklists;

public enum ClassificationOfIncident {
    INVESTIGATIONAL_TESTING("Investigational Testing"),
    SPECIAL_ACCESS_PROGRAM("Special Access Program"),
    RADIATION_EMITTING_DEVICE("Radiation Emitting Device");

    public String getText() {
        return text;
    }

    private final String text;

    ClassificationOfIncident(String text) {
        this.text = text;
    }
}
