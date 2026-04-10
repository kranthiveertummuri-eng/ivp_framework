package db.queries.picklists;

import db.snowflake.SnowFlakeQueries;
import lombok.SneakyThrows;
import data.dto.PicklistDto;

import java.util.Map;

public class VwPckCsrArCaseTypeQueries {
    @SneakyThrows
    public static PicklistDto getPeriodicReportingCaseTypeByCode(String code) {
        String query = "SELECT * " +
                "FROM REF.VW_PCK_CSR_AR_CASE_TYPE " +
                "WHERE CODE = '" + code + "'";
        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        return PicklistDto.builder()
                .code(code)
                .labelLocalized(resultMap.get(VwPckCsrArCaseTypeColumns.VALUE_LOCALIZED.getColumnName()).toString())
                .recordId(resultMap.get(VwPckCsrArCaseTypeColumns.RECORD_ID.getColumnName()).toString())
                .build();
    }
}
