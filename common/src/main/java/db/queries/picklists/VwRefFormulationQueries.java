package db.queries.picklists;

import db.snowflake.SnowFlakeQueries;
import data.dto.PicklistDto;

import java.util.Map;

public class VwRefFormulationQueries {

    public static PicklistDto getFormulationByCode(String productCode) {
        String query = "SELECT * " +
                "FROM REF.VW_REF_FORMULATION \n" +
                "WHERE CODE = '" + productCode + "'\n" +
                "ORDER BY CODE LIMIT 1;";

        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);

        return PicklistDto.builder()
                .code(productCode)
                .labelLocalized(resultMap.get(VwRefFormulationColumns.FORMULATION_LOCALIZED.getColumnName()).toString())
                .recordId(resultMap.get(VwRefFormulationColumns.RECORD_ID.getColumnName()).toString())
                .build();
    }

}
