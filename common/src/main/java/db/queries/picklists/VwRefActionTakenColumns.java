package db.queries.picklists;

import utils.TestContext;

public enum VwRefActionTakenColumns {
    ACTION_TAKEN_LOCALIZED("ACTION_TAKEN_LOCALIZED"),
    RECORD_ID("RECORD_ID"),
    CODE("CODE");

    private final String columnName;

    VwRefActionTakenColumns(String columnName) {
        this.columnName = columnName;
    }

    public String getColumnName() {
        return columnName.replace("_LOCALIZED", TestContext.getLocalizationPrefix());
    }

}