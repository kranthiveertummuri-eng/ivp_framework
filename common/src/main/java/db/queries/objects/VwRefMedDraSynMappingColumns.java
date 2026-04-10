package db.queries.objects;

import utils.TestContext;

public enum VwRefMedDraSynMappingColumns {
    SYNONYM_ID("SYNONYM_ID"),
    SYNONYM_DESCRIPTION("SYNONYM_DESCRIPTION"),
    JSONDATA_SOCNAME_LOCALIZED("JSON_DATA:IVP_MEDDRA_ID:SOC_NAME:TEXT_LOCALIZED"),
    JSONDATA_HLGTNAME_LOCALIZED("JSON_DATA:IVP_MEDDRA_ID:HLGT_NAME:TEXT_LOCALIZED"),
    JSONDATA_HLTNAME_LOCALIZED("JSON_DATA:IVP_MEDDRA_ID:HLT_NAME:TEXT_LOCALIZED"),
    JSONDATA_LLTNAME_LOCALIZED("JSON_DATA:IVP_MEDDRA_ID:LLT_NAME:TEXT_LOCALIZED"),
    JSONDATA_PTNAME_LOCALIZED("JSON_DATA:IVP_MEDDRA_ID:PT_NAME:TEXT_LOCALIZED");

    private final String column;

    VwRefMedDraSynMappingColumns(String column) {
        this.column = column;
    }

    public String getColumn() {
        return column.replace("_LOCALIZED", TestContext.getLocalizationPrefix());
    }
}