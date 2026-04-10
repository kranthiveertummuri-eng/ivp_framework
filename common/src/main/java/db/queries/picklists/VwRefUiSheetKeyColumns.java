package db.queries.picklists;


import utils.TestContext;

public enum VwRefUiSheetKeyColumns {
    RECORD_ID("RECORD_ID");

    private final String column;

    VwRefUiSheetKeyColumns(String column) {
        this.column = column;
    }

    public String getColumn() {
        return column.replace("_LOCALIZED", TestContext.getLocalizationPrefix());
    }
}