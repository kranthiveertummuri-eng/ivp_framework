package data.picklists;

public enum RelationshipStatus {
    PROCEED_TO_MERGE("Proceed to merge"),
    DUPLICATE("Duplicate"),
    SUSPECTED_FOLLOW_UP("Suspected Follow Up"),
    NO_RELATIONSHIP("No Relationship");

    private final String item;

    RelationshipStatus(String item) {
        this.item = item;
    }

    public String getStatus() {
        return item;
    }
}
