package db.queries.picklists;

import data.dto.PicklistDto;
import db.snowflake.SnowFlakeQueries;

import java.util.Map;

public class VwRefVersionTypeQueries {
    public static PicklistDto getBlindingTypeByCode(String code) {
        String query = "SELECT * " +
                "FROM REF.VW_PCK_VERSION_TYPE \n" +
                "WHERE CODE = '" + code + "'";
        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        return PicklistDto.builder()
                .code(code)
                .labelLocalized(resultMap.get(VwRefVersionTypeColumns.VALUE_LOCALIZED.getColumnName()).toString())
                .recordId(resultMap.get(VwRefVersionTypeColumns.RECORD_ID.getColumnName()).toString())
                .build();
    }
}
