package db.queries.picklists;

import utils.TestContext;

public enum VwRefQualificationDetailColumns {
    QUALIFICATION_NAME_LOCALIZED("QUALIFICATION_NAME_LOCALIZED"),
    RECORD_ID("RECORD_ID"),
    CODE("CODE");

    private final String columnName;

    VwRefQualificationDetailColumns(String columnName) {
        this.columnName = columnName;
    }

    public String getColumnName() {
        return columnName.replace("_LOCALIZED", TestContext.getLocalizationPrefix());
    }

}