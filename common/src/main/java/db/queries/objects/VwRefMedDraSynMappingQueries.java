package db.queries.objects;

import db.models.RefMedDraSynMappingModel;
import db.snowflake.SnowFlakeQueries;
import lombok.SneakyThrows;

import java.util.Map;

import static db.queries.objects.VwRefMedDraSynMappingColumns.*;

public class VwRefMedDraSynMappingQueries {
    @SneakyThrows
    public static RefMedDraSynMappingModel getEventBySynonymId(String synonymID) {
        String query = "SELECT JSON_DATA:ivp_meddra_id:soc_name:text_ja," +
                "JSON_DATA:ivp_meddra_id:hlgt_name:text_ja," +
                "JSON_DATA:ivp_meddra_id:hlt_name:text_ja," +
                "JSON_DATA:ivp_meddra_id:llt_name:text_ja," +
                "JSON_DATA:ivp_meddra_id:pt_name:text_ja," +
                "JSON_DATA:ivp_meddra_id:soc_name:text_en," +
                "JSON_DATA:ivp_meddra_id:hlgt_name:text_en," +
                "JSON_DATA:ivp_meddra_id:hlt_name:text_en," +
                "JSON_DATA:ivp_meddra_id:llt_name:text_en," +
                "JSON_DATA:ivp_meddra_id:pt_name:text_en, * " +
                "FROM MEDDRA.VW_REF_MEDDRA_SYN_MAPPING WHERE SYNONYM_ID = '" + synonymID + "'";

        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        resultMap.replaceAll((key, value) -> value == null ? "" : value);

        RefMedDraSynMappingModel event = RefMedDraSynMappingModel.builder()
                .synonymId(resultMap.get(SYNONYM_ID.getColumn()).toString())
                .synonymDescription(resultMap.get(SYNONYM_DESCRIPTION.getColumn()).toString())
                .jsonDataSocNameLocalized(resultMap.get(JSONDATA_SOCNAME_LOCALIZED.getColumn()).toString().replaceAll("\"", ""))
                .jsonDataHlgtNameLocalized(resultMap.get(JSONDATA_HLGTNAME_LOCALIZED.getColumn()).toString().replaceAll("\"", ""))
                .jsonDataHltNameLocalized(resultMap.get(JSONDATA_HLTNAME_LOCALIZED.getColumn()).toString().replaceAll("\"", ""))
                .jsonDataLltNameLocalized(resultMap.get(JSONDATA_LLTNAME_LOCALIZED.getColumn()).toString().replaceAll("\"", ""))
                .jsonDataPtNameLocalized(resultMap.get(JSONDATA_PTNAME_LOCALIZED.getColumn()).toString().replaceAll("\"", ""))
                .build();
        return event;
    }
}
