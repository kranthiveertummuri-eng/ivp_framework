package db.queries.picklists;

import data.dto.PicklistDto;
import db.snowflake.SnowFlakeQueries;

import java.util.Map;

public class VwRefBlindingTypeQueries {
    public static PicklistDto getBlindingTypeByCode(String code) {
        String query = "SELECT * " +
                "FROM REF.VW_PCK_BLINDING_TYPE \n" +
                "WHERE CODE = '" + code + "'";
        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        return PicklistDto.builder()
                .code(code)
                .labelLocalized(resultMap.get(VwRefBlindingTypeColumns.VALUE_LOCALIZED.getColumnName()).toString())
                .recordId(resultMap.get(VwRefBlindingTypeColumns.RECORD_ID.getColumnName()).toString())
                .build();
    }
}
