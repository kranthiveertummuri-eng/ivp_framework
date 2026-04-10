package db.queries;


import utils.TestContext;

public enum VwRefUiSheetColumns {
    LABEL_LOCALIZED("LABEL_LOCALIZED"),
    LABEL_EN("LABEL_EN"),
    LABEL_JA("LABEL_JA"),
    CODE("CODE"),
    SECTION_EN("SECTION_EN"),
    SUB_SECTION_EN("SUB_SECTION_EN"),
    SHEET_KEY("SHEET_KEY");

    private final String column;

    VwRefUiSheetColumns(String column) {
        this.column = column;
    }

    public String getColumn() {
        return column.replace("_LOCALIZED", TestContext.getLocalizationPrefix());
    }
}