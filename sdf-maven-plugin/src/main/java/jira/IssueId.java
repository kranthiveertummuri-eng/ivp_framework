package jira;

enum IssueId {
    TEST_PLAN(10103);

    private final long id;

    IssueId(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }
}
