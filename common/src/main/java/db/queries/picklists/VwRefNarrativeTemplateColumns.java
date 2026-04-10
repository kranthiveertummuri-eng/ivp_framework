package db.queries.picklists;

import utils.TestContext;

public enum VwRefNarrativeTemplateColumns {
    NAME_LOCALIZED("NAME_LOCALIZED"),
    RECORD_ID("RECORD_ID"),
    CODE("CODE");

    private final String columnName;

    VwRefNarrativeTemplateColumns(String columnName) {
        this.columnName = columnName;
    }

    public String getColumnName() {
        return columnName.replace("_LOCALIZED", TestContext.getLocalizationPrefix());
    }

}
