package db.queries.picklists;

import utils.TestContext;

public enum VwRefCountryColumns {
    COUNTRY_NAME_LOCALIZED("COUNTRY_NAME_LOCALIZED"),
    RECORD_ID("RECORD_ID"),
    CODE("CODE");

    private final String columnName;

    VwRefCountryColumns(String columnName) {
        this.columnName = columnName;
    }

    public String getColumnName() {
        return columnName.replace("_LOCALIZED", TestContext.getLocalizationPrefix());
    }
}
