package db.queries.picklists;

import db.snowflake.SnowFlakeQueries;
import data.dto.PicklistDto;

import java.util.Map;

public class VwPckCpDrugTypeQueries {
    public static PicklistDto getProductTypeByCode(String code) {
        String query = "SELECT * FROM REF.VW_PCK_CP_DRUG_TYPE WHERE CODE = '" + code + "'";
        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        return PicklistDto.builder()
                .code(code)
                .labelLocalized(resultMap.get(VwPckCpDrugTypeColumns.VALUE_LOCALIZED.getColumnName()).toString())
                .recordId(resultMap.get(VwPckCpDrugTypeColumns.RECORD_ID.getColumnName()).toString())
                .build();
    }
}
