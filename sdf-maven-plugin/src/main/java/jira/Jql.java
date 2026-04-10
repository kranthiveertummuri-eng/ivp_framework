package jira;

public enum Jql {
    AUTOMATED_TEST_CASES("project = Element AND type = \"Test Case\" AND component in (\"Case Intake\") AND labels in (Regression) AND \"Automated Test\" = Yes");

    private String jql;

    Jql(String jql) {
        this.jql = jql;
    }

    public String getJql() {
        return jql;
    }
}