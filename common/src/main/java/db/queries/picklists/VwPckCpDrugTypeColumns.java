package db.queries.picklists;

import utils.TestContext;

public enum VwPckCpDrugTypeColumns {
    VALUE_LOCALIZED("VALUE_LOCALIZED"),
    RECORD_ID("RECORD_ID"),
    CODE("CODE");

    private final String columnName;

    VwPckCpDrugTypeColumns(String columnName) {
        this.columnName = columnName;
    }

    public String getColumnName() {
        return columnName.replace("_LOCALIZED", TestContext.getLocalizationPrefix());
    }

}
