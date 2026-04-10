package db.queries.picklists;

import utils.TestContext;

public enum VwRefPartyColumns {
    NAME_LOCALIZED("NAME_LOCALIZED"),
    RECORD_ID("RECORD_ID"),
    CODE("CODE");

    private final String columnName;

    VwRefPartyColumns(String columnName) {
        this.columnName = columnName;
    }

    public String getColumnName() {
        return columnName.replace("_LOCALIZED", TestContext.getLocalizationPrefix());
    }
}
