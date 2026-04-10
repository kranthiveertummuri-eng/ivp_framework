package db.queries.picklists;

import utils.TestContext;

public enum VwRefFormulationColumns {
    FORMULATION_LOCALIZED("FORMULATION_LOCALIZED"),
    RECORD_ID("RECORD_ID"),
    CODE("CODE");

    private final String columnName;

    VwRefFormulationColumns(String columnName) {
        this.columnName = columnName;
    }

    public String getColumnName() {
        return columnName.replace("_LOCALIZED", TestContext.getLocalizationPrefix());
    }

}