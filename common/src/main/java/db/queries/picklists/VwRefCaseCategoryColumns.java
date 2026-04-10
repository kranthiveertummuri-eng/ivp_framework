package db.queries.picklists;

import utils.TestContext;

public enum VwRefCaseCategoryColumns {
    CASE_CATEGORY_LOCALIZED("CASE_CATEGORY_LOCALIZED"),
    RECORD_ID("RECORD_ID"),
    CODE("CODE");

    private final String columnName;

    VwRefCaseCategoryColumns(String columnName) {
        this.columnName = columnName;
    }

    public String getColumnName() {
        return columnName.replace("_LOCALIZED", TestContext.getLocalizationPrefix());
    }

}
