package db.queries.picklists;

import db.snowflake.SnowFlakeQueries;
import data.dto.PicklistDto;

import java.util.Map;

public class VwRefActionTakenQueries {

    public static PicklistDto getActionTakenByCode(String code) {
        String query = "SELECT * " +
                "FROM REF.VW_REF_ACTION_TAKEN \n" +
                "WHERE CODE = '" + code + "'\n" +
                "ORDER BY CODE LIMIT 1;";

        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);

        return PicklistDto.builder()
                .code(code)
                .labelLocalized(resultMap.get(VwRefActionTakenColumns.ACTION_TAKEN_LOCALIZED.getColumnName()).toString())
                .recordId(resultMap.get(VwRefActionTakenColumns.RECORD_ID.getColumnName()).toString())
                .build();
    }

}
