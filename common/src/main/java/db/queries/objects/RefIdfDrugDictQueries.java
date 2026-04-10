package db.queries.objects;

import db.models.RefIdfDrugDictModel;
import db.snowflake.SnowFlakeQueries;
import lombok.SneakyThrows;

import java.util.Map;

public class RefIdfDrugDictQueries {
    @SneakyThrows
    public static RefIdfDrugDictModel getProductByIdfCode(String idfCode) {
        String query = "SELECT * FROM WHODRUG_C3.VW_REF_IDF_DRUG_DICT WHERE IDF_CODE = '" + idfCode + "'";

        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        resultMap.replaceAll((key, value) -> value == null ? "" : value);

        return RefIdfDrugDictModel.builder()
                .generalName(resultMap.get(RefIdfDrugDictColumns.GENERAL_NAME.name()).toString())
                .drugNameBasic(resultMap.get(RefIdfDrugDictColumns.DRUG_NAME_BASIC.name()).toString())
                .idfCode(resultMap.get(RefIdfDrugDictColumns.IDF_CODE.name()).toString())
                .build();
    }
}