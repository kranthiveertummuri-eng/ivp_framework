package db.queries.picklists;

import data.dto.PicklistDto;
import db.snowflake.SnowFlakeQueries;

import java.util.Map;

public class VwRefReferenceTypeQueries {
    public static PicklistDto getReferenceIdByCode(String code) {
        String query = "SELECT * " +
                "FROM REF.VW_REF_REFERENCE_TYPE \n" +
                "WHERE CODE = '" + code + "'";
        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        return PicklistDto.builder()
                .code(code)
                .labelLocalized(resultMap.get(VwRefReferenceTypeColumns.REFERENCE_TYPE_LOCALIZED.getColumnName()).toString())
                .recordId(resultMap.get(VwRefReferenceTypeColumns.RECORD_ID.getColumnName()).toString())
                .build();
    }
}
