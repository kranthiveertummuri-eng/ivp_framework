package db.queries.picklists;

import data.dto.PicklistDto;
import db.snowflake.SnowFlakeQueries;
import utils.TestContext;

import java.util.Map;

public class VwRefDocumentTypeQueries {
    public static PicklistDto getDocumentTypeByCode(String code) {
        String query = "SELECT * " +
                "FROM REF.VW_REF_DOCUMENT_TYPE \n" +
                "WHERE CODE = '" + code + "'";
        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        return PicklistDto.builder()
                .code(code)
                .labelLocalized(resultMap.get(VwRefDocumentTypeColumns.DOCUMENT_TYPE_LOCALIZED.getColumnName()).toString())
                .recordId(resultMap.get(VwRefDocumentTypeColumns.RECORD_ID.getColumnName()).toString())
                .build();
    }

    public enum VwRefDocumentTypeColumns {
        DOCUMENT_TYPE_LOCALIZED("DOCUMENT_TYPE_LOCALIZED"),
        RECORD_ID("RECORD_ID"),
        CODE("CODE");

        private final String columnName;

        VwRefDocumentTypeColumns(String columnName) {
            this.columnName = columnName;
        }

        public String getColumnName() {
            return columnName.replace("_LOCALIZED", TestContext.getLocalizationPrefix());
        }
    }

}
