package db.queries.picklists;

import utils.TestContext;

public enum VwRefReferenceTypeColumns {
    REFERENCE_TYPE_LOCALIZED("REFERENCE_TYPE_LOCALIZED"),
    RECORD_ID("RECORD_ID"),
    CODE("CODE");

    private final String columnName;

    VwRefReferenceTypeColumns(String columnName) {
        this.columnName = columnName;
    }

    public String getColumnName() {
        return columnName.replace("_LOCALIZED", TestContext.getLocalizationPrefix());
    }
}
