package db.queries.picklists;

import db.snowflake.SnowFlakeQueries;
import data.dto.PicklistDto;

import java.util.Map;

public class VwRefCountryQueries {
    public static PicklistDto getCountryByCode(String code) {
        String query = "SELECT * " +
                "FROM REF.VW_REF_COUNTRY \n" +
                "WHERE CODE = '" + code + "'";
        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        return PicklistDto.builder()
                .code(code)
                .labelLocalized(resultMap.get(VwRefCountryColumns.COUNTRY_NAME_LOCALIZED.getColumnName()).toString())
                .recordId(resultMap.get(VwRefCountryColumns.RECORD_ID.getColumnName()).toString())
                .build();
    }
}
