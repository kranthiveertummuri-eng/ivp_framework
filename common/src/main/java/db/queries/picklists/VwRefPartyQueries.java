package db.queries.picklists;

import data.dto.PicklistDto;
import db.snowflake.SnowFlakeQueries;

import java.util.Map;

public class VwRefPartyQueries {
    public static PicklistDto getPartyByCode(String code) {
        String query = "SELECT * FROM REF.VW_REF_PARTY WHERE CODE = '" + code + "'";
        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        return PicklistDto.builder()
                .code(code)
                .labelLocalized(resultMap.get(VwRefPartyColumns.NAME_LOCALIZED.getColumnName()).toString())
                .recordId(resultMap.get(VwRefPartyColumns.RECORD_ID.getColumnName()).toString())
                .build();
    }
}
