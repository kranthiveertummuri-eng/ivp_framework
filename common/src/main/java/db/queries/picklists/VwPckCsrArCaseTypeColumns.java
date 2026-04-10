package db.queries.picklists;

import utils.TestContext;

public enum VwPckCsrArCaseTypeColumns {
    VALUE_LOCALIZED("VALUE_LOCALIZED"),
    RECORD_ID("RECORD_ID"),
    CODE("CODE");

    private final String columnName;

    VwPckCsrArCaseTypeColumns(String columnName) {
        this.columnName = columnName;
    }

    public String getColumnName() {
        return columnName.replace("_LOCALIZED", TestContext.getLocalizationPrefix());
    }

}
