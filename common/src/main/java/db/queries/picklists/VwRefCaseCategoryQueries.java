package db.queries.picklists;

import db.snowflake.SnowFlakeQueries;
import lombok.SneakyThrows;
import data.dto.PicklistDto;

import java.util.Map;

public class VwRefCaseCategoryQueries {
    @SneakyThrows
    public static PicklistDto getCaseCategoryByCode(String code) {
        String query = "SELECT * " +
                "FROM REF.VW_REF_CASE_CATEGORY " +
                "WHERE CODE = '" + code + "'";
        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        return PicklistDto.builder()
                .code(code)
                .labelLocalized(resultMap.get(VwRefCaseCategoryColumns.CASE_CATEGORY_LOCALIZED.getColumnName()).toString())
                .recordId(resultMap.get(VwRefCaseCategoryColumns.RECORD_ID.getColumnName()).toString())
                .build();
    }
}
