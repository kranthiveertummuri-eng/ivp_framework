package db.queries.objects;

import db.models.VwRefWhodrugMpDetailsModel;
import db.snowflake.SnowFlakeQueries;
import lombok.SneakyThrows;
import utils.UiStringUtils;

import java.util.Map;

public class VwRefWhodrugMpDetailsQueries {
    @SneakyThrows
    public static VwRefWhodrugMpDetailsModel getProductByUniqueId(String uniqueId) {
        String query = "SELECT * FROM  WHODRUG_C3.VW_REF_C_WHODRUG_MP_DETAILS WHERE UNIQUE_ID = '" + uniqueId + "'";

        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        resultMap.replaceAll((key, value) -> value == null ? "" : value);

        return VwRefWhodrugMpDetailsModel.builder()
                .productName(resultMap.get(VwRefWhodrugMpDetailsColumns.PRODUCT_NAME.name()).toString())
                .genericName(resultMap.get(VwRefWhodrugMpDetailsColumns.GENERIC_NAME.name()).toString())
                .countyName(UiStringUtils.convertWhoCountryIntoCommonFormat(resultMap.get(VwRefWhodrugMpDetailsColumns.COUNTRY_NAME.name()).toString()))
                .formulation(UiStringUtils.convertWhoFormulationIntoCommonFormat(resultMap.get(VwRefWhodrugMpDetailsColumns.FORMULATION_NAME.name()).toString()))
                .ivpFormulationId(resultMap.get(VwRefWhodrugMpDetailsColumns.IVP_FORMULATION_ID.name()).toString())
                .strength(resultMap.get(VwRefWhodrugMpDetailsColumns.STRENGTH.name()).toString())
                .ivpStrength(resultMap.get(VwRefWhodrugMpDetailsColumns.IVP_STRENGTH.name()).toString())
                .ivpStrengthUnit(resultMap.get(VwRefWhodrugMpDetailsColumns.IVP_STRENGTH_UNIT.name()).toString())
                .medicinalProdId(resultMap.get(VwRefWhodrugMpDetailsColumns.MEDICINAL_PROD_ID.name()).toString())
                .mah(resultMap.get(VwRefWhodrugMpDetailsColumns.MAH.name()).toString())
                .ingredients(resultMap.get(VwRefWhodrugMpDetailsColumns.INGREDIENT_CSV.name()).toString())
                .whoDrugDateVersion(String.valueOf(resultMap.get(VwRefWhodrugMpDetailsColumns.WHODRUG_DATE_VERSION.name())))
                .atcDescription(String.valueOf(resultMap.get(VwRefWhodrugMpDetailsColumns.ATC_DESCRIPTION.name())))
                .build();
    }
}