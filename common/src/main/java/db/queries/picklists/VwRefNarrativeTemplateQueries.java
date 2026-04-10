package db.queries.picklists;

import db.snowflake.SnowFlakeQueries;
import lombok.SneakyThrows;
import data.dto.PicklistDto;

import java.util.Map;

public class VwRefNarrativeTemplateQueries {
    @SneakyThrows
    public static PicklistDto getNarrativeTemplateByCode(String code) {
        String query = "SELECT * FROM REF.VW_REF_NARRATIVE_TEMPLATE WHERE CODE = '" + code + "'";
        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        return PicklistDto.builder()
                .code(code)
                .labelLocalized(resultMap.get(VwRefNarrativeTemplateColumns.NAME_LOCALIZED.getColumnName()).toString())
                .recordId(resultMap.get(VwRefNarrativeTemplateColumns.RECORD_ID.getColumnName()).toString())
                .build();
    }
}
