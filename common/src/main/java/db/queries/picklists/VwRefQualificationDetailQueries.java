package db.queries.picklists;

import db.snowflake.SnowFlakeQueries;
import data.dto.PicklistDto;

import java.util.Map;

public class VwRefQualificationDetailQueries {

    public static PicklistDto getQualificationDetailByCode(String productCode) {
        String query = "SELECT * " +
                "FROM REF.VW_REF_QUALIFICATION_DETAIL \n" +
                "WHERE CODE = '" + productCode + "'\n" +
                "ORDER BY CODE LIMIT 1;";

        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);

        return PicklistDto.builder()
                .code(productCode)
                .labelLocalized(resultMap.get(VwRefQualificationDetailColumns.QUALIFICATION_NAME_LOCALIZED.getColumnName()).toString())
                .recordId(resultMap.get(VwRefQualificationDetailColumns.RECORD_ID.getColumnName()).toString())
                .build();
    }

}
