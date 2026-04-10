package db.queries.picklists;

import data.dto.PicklistDto;
import db.snowflake.SnowFlakeQueries;
import lombok.SneakyThrows;
import utils.TestContext;

import java.util.List;
import java.util.Map;

public class VwRefPicklistValueQueries {
    @SneakyThrows
    public static PicklistDto getValueByCode(String code) {
        String query = "SELECT * FROM REF.VW_REF_PICKLIST_VALUE WHERE CODE = '" + code + "'";
        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        return PicklistDto.builder()
                .code(code)
                .labelLocalized(resultMap.get(VwRefPicklistValueColumns.VALUE_LOCALIZED.getColumnName()).toString())
                .recordId(resultMap.get(VwRefPicklistValueColumns.RECORD_ID.getColumnName()).toString())
                .valueKey(resultMap.get(VwRefPicklistValueColumns.VALUE_KEY.getColumnName()).toString())
                .build();
    }
    @SneakyThrows
    public static String getCodeByLabelAndCodePrefix(String label, String codePrefix) {
        String query = "SELECT " + VwRefPicklistValueColumns.CODE.getColumnName() + " FROM REF.VW_REF_PICKLIST_VALUE WHERE "
                + VwRefPicklistValueColumns.VALUE_LOCALIZED.getColumnName() + " = '" + label
                + "' AND " + VwRefPicklistValueColumns.CODE.getColumnName() + " LIKE '%" + codePrefix + "%'" ;
        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        return resultMap.get(VwRefPicklistValueColumns.CODE.getColumnName()).toString();
    }

    @SneakyThrows
    public static List<String> getAllLabelsByCodePrefix(String codePrefix) {
        String query = "SELECT " + VwRefPicklistValueColumns.VALUE_LOCALIZED.getColumnName() + " FROM REF.VW_REF_PICKLIST_VALUE WHERE "
                + VwRefPicklistValueColumns.CODE.getColumnName() + " LIKE '" + codePrefix + "%'" ;
         return SnowFlakeQueries.executeQueryList(query);
    }

    private enum VwRefPicklistValueColumns {
        VALUE_LOCALIZED("VALUE_LOCALIZED"),
        VALUE_KEY("VALUE_KEY"),
        RECORD_ID("RECORD_ID"),
        CODE("CODE");

        private final String columnName;

        VwRefPicklistValueColumns(String columnName) {
            this.columnName = columnName;
        }

        public String getColumnName() {
            return columnName.replace("_LOCALIZED", TestContext.getLocalizationPrefix());
        }
    }
}
