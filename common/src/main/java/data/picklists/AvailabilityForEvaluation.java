package data.picklists;

public enum AvailabilityForEvaluation {
    DESTROYED("Destroyed"),
    RETURNED_TO_MANUFACTURER("Returned to Manufacturer"),
    RETURNED_TO_IMPORTER("Returned to Importer"),
    OTHER("Other");

    public String getText() {
        return text;
    }

    private final String text;

    AvailabilityForEvaluation(String text) {
        this.text = text;
    }
}
