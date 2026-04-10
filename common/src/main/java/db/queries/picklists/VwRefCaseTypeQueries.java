package db.queries.picklists;

import db.snowflake.SnowFlakeQueries;
import data.dto.PicklistDto;

import java.util.Map;

public class VwRefCaseTypeQueries {
    public static PicklistDto getCaseTypeByCode(String code) {
        String query = "SELECT * " +
                "FROM REF.VW_PCK_CASE_TYPE \n" +
                "WHERE CODE = '" + code + "'";
        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        return PicklistDto.builder()
                .code(code)
                .labelLocalized(resultMap.get(VwRefCaseTypeColumns.CASE_TYPE_LOCALIZED.getColumnName()).toString())
                .recordId(resultMap.get(VwRefCaseTypeColumns.RECORD_ID.getColumnName()).toString())
                .build();
    }
}
