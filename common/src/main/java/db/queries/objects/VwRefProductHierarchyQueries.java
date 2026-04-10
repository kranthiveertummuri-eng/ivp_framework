package db.queries.objects;

import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import db.snowflake.SnowFlakeQueries;
import lombok.SneakyThrows;
import utils.TestContext;
import utils.UiStringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static db.queries.objects.VwRefProductHierarchyColumns.*;

public class VwRefProductHierarchyQueries {
    private final static String listDelimiter = ",";

    public static RefProductHierarchyModel getProductByProductCode(String uniCode) {
        String query = "SELECT *," +
                "  (SELECT LISTAGG(f.VALUE:part_name" + TestContext.getLocalizationPrefix().toLowerCase() + ", '" + listDelimiter + "')" +
                "   FROM REF.REF_PRODUCT_HIERARCHY,LATERAL FLATTEN(INPUT => " + CONSTITUENTS.getColumn() + ") f" +
                "   WHERE " + UNI_CODE.getColumn() + " = '" + uniCode + "') AS " + CONSTITUENTS_PART_NAME_LOCALIZED.getColumn() + "" +
                " FROM REF.REF_PRODUCT_HIERARCHY" +
                " WHERE " + UNI_CODE.getColumn() + " = '" + uniCode + "'";
        return executeQueryAndReturnRefProductHierarchyModel(query);
    }

    public static RefProductHierarchyModel getProductByProductCodeWithLowestLicenseSeqId(List<String> uniCodes) {
        String uniCode = selectProductCodeWithLowestLicenseSeqId(uniCodes);
        return getProductByProductCode(uniCode);
    }

    public static String selectProductCodeWithLowestLicenseSeqId(List<String> codes) {
        String query = "SELECT " + UNI_CODE.getColumn() + " , " + LICENSE_SEQ_ID.getColumn() + " FROM REF.REF_PRODUCT_HIERARCHY" +
                " WHERE " + UNI_CODE.getColumn() + " IN " + UiStringUtils.convertStringListToSqlInParameter(codes) + " ORDER BY " + LICENSE_SEQ_ID.getColumn() + " ASC LIMIT 1";
        return SnowFlakeQueries.executeQueryCached(query).get(UNI_CODE.getColumn()).toString();
    }
    public static RefProductHierarchyModel executeQueryAndReturnRefProductHierarchyModel(String query) {

        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        resultMap.replaceAll((key, value) -> value == null ? "" : value);

        RefProductHierarchyModel product = RefProductHierarchyModel.builder()
                .productNameLocalized(resultMap.get(PRODUCT_NAME_LOCALIZED.getColumn()).toString())
                .genericNameLocalized(resultMap.get(GENERIC_NAME_LOCALIZED.getColumn()).toString())
                .clinicalNameLocalized(resultMap.get(CLINICAL_NAME_LOCALIZED.getColumn()).toString())
                .companyNameLocalized(resultMap.get(COMPANY_NAME_LOCALIZED.getColumn()).toString())
                .manufacturerCode(resultMap.get(MANUFACTURER_CODE.getColumn()).toString())
                .manufacturerLocalized(resultMap.get(MANUFACTURER_LOCALIZED.getColumn()).toString())
                .manufacturerId(resultMap.get(MANUFACTURER_ID.getColumn()).toString())
                .productId(resultMap.get(PRODUCT_ID.getColumn()).toString())
                .productCode(resultMap.get(PRODUCT_CODE.getColumn()).toString())
                .brandNameLocalized(resultMap.get(BRAND_NAME_LOCALIZED.getColumn()).toString())
                .deviceTypeLocalized(resultMap.get(DEVICE_TYPE_LOCALIZED.getColumn()).toString())
                .deviceTypeCode(resultMap.get(DEVICE_TYPE_CODE.getColumn()).toString())
                .deviceTypeId(resultMap.get(DEVICE_TYPE_ID.getColumn()).toString())
                .deviceModelNumber(resultMap.get(DEVICE_MODEL_NUMBER.getColumn()).toString())
                .deviceCatalogNumber(resultMap.get(DEVICE_CATALOG_NUMBER.getColumn()).toString())
                .vaccineTypeCode(resultMap.get(VACCINE_TYPE_CODE.getColumn()).toString())
                .vaccineTypeLocalized(resultMap.get(VACCINE_TYPE_LOCALIZED.getColumn()).toString())
                .vaccineTypeId(resultMap.get(VACCINE_TYPE_ID.getColumn()).toString())
                .cpcProduct(resultMap.get(CPC_PRODUCT.getColumn()).toString())
                .productGroupId(resultMap.get(PRODUCT_GROUP_ID.getColumn()).toString())
                .productVariationCode(resultMap.get(PRODUCT_VARIATION_CODE.getColumn()).toString())
                .productVariationId(resultMap.get(PRODUCT_VARIATION_ID.getColumn()).toString())
                .formulationLocalized(resultMap.get(FORMULATION_LOCALIZED.getColumn()).toString())
                .formulationCode(resultMap.get(FORMULATION_CODE.getColumn()).toString())
                .otcProduct(resultMap.get(OTC_PRODUCT.getColumn()).toString())
                .compoundedProduct(resultMap.get(COMPOUNDED_PRODUCT.getColumn()).toString())
                .strength(resultMap.get(STRENGTH.getColumn()).toString())
                .strengthUnitCode(resultMap.get(STRENGTH_UNIT_CODE.getColumn()).toString())
                .strengthUnitId(resultMap.get(STRENGTH_UNIT_ID.getColumn()).toString())
                .strengthUnitLocalized(resultMap.get(STRENGTH_UNIT_LOCALIZED.getColumn()).toString())
                .companyProductCode(resultMap.get(COMPANY_PRODUCT_CODE.getColumn()).toString())
                .biosimilarProduct(resultMap.get(BIOSIMILAR_PRODUCT.getColumn()).toString())
                .genericProduct(resultMap.get(GENERIC_PRODUCT.getColumn()).toString())
                .productIndicatorLocalized(resultMap.get(PRODUCT_INDICATOR_LOCALIZED.getColumn()).toString())
                .productIndicatorCode(resultMap.get(PRODUCT_INDICATOR_CODE.getColumn()).toString())
                .deviceUniqueIdentifier(resultMap.get(DEVICE_UNIQUE_IDENTIFIER.getColumn()).toString())
                .approvalName(resultMap.get(APPROVAL_NAME.getColumn()).toString())
                .variationLicenseCode(resultMap.get(VARIATION_LICENSE_CODE.getColumn()).toString())
                .licenseTypeLocalized(resultMap.get(LICENSE_TYPE_LOCALIZED.getColumn()).toString())
                .licenseTypeId(resultMap.get(LICENSE_TYPE_ID.getColumn()).toString())
                .licenseTypeCode(resultMap.get(LICENSE_TYPE_CODE.getColumn()).toString())
                .countryLocalized(resultMap.get(COUNTRY_LOCALIZED.getColumn()).toString())
                .countryCode(resultMap.get(COUNTRY_CODE.getColumn()).toString())
                .countryId(resultMap.get(COUNTRY_ID.getColumn()).toString())
                .regionLocalized(resultMap.get(REGION_LOCALIZED.getColumn()).toString())
                .regionCode(resultMap.get(REGION_CODE.getColumn()).toString())
                .regionId(resultMap.get(REGION_ID.getColumn()).toString())
                .licenseId(resultMap.get(LICENSE_ID.getColumn()).toString())
                .licenseCode(resultMap.get(LICENSE_CODE.getColumn()).toString())
                .mahCode(resultMap.get(MAH_CODE.getColumn()).toString())
                .mahId(resultMap.get(MAH_ID.getColumn()).toString())
                .licenseName(resultMap.get(LICENSE_NAME.getColumn()).toString())
                .licenseSortOrder(resultMap.get(LICENSE_SORT_ORDER.getColumn()).toString())
                .licenseActiveDate(resultMap.get(LICENSE_ACTIVE_DATE.getColumn()).toString())
                .licenseInactiveDate(resultMap.get(LICENSE_INACTIVE_DATE.getColumn()).toString())
                .withdrawnLicense(resultMap.get(WITHDRAWN_LICENSE.getColumn()).toString())
                .japanDrugCode(resultMap.get(JAPAN_DRUG_CODE.getColumn()).toString())
                .japanDrugCodeTypeCode(resultMap.get(JAPAN_DRUG_CODE_TYPE_CODE.getColumn()).toString())
                .japanDrugCodeTypeNameLocalized(resultMap.get(JAPAN_DRUG_CODE_TYPE_NAME_LOCALIZED.getColumn()).toString())
                .licenseNumber(resultMap.get(LICENSE_NUMBER.getColumn()).toString())
                .licenseNumberCode(resultMap.get(LICENSE_NUMBER_CODE.getColumn()).toString())
                .licenseNumberId(resultMap.get(LICENSE_NUMBER_ID.getColumn()).toString())
                .licenseCodeTypeLocalized(resultMap.get(LICENSE_CODE_TYPE_LOCALIZED.getColumn()).toString())
                .licenseCodeTypeCode(resultMap.get(LICENSE_CODE_TYPE_CODE.getColumn()).toString())
                .licenseCodeTypeId(resultMap.get(LICENSE_CODE_TYPE_ID.getColumn()).toString())
                .ingredientNameLocalized(resultMap.get(INGREDIENT_NAME_LOCALIZED.getColumn()).toString())
                .approvalNameResultsLocalized(resultMap.get(APPROVAL_NAME_RESULTS_LOCALIZED.getColumn()).toString())
                .licenseNumberResultsLocalized(resultMap.get(LICENSE_NUMBER_RESULTS_LOCALIZED.getColumn()).toString())
                .variationResultsLocalized(resultMap.get(VARIATION_RESULTS_LOCALIZED.getColumn()).toString())
                .licenseCodeResultsLocalized(resultMap.get(LICENSE_CODE_RESULTS_LOCALIZED.getColumn()).toString())
                .countryRegionResultsLocalized(resultMap.get(COUNTRY_REGION_RESULTS_LOCALIZED.getColumn()).toString())
                .uniCode(resultMap.get(UNI_CODE.getColumn()).toString())
                .licenseProductTypeLocalized(resultMap.get(LICENSE_PRODUCT_TYPE_LOCALIZED.getColumn()).toString())
                .nonCompanyProductFlag(Boolean.valueOf(resultMap.get(NON_COMPANY_PRODUCT_FLAG.getColumn()).toString()))
                .medicinalProdId(resultMap.get(MEDICINAL_PROD_ID.getColumn()).toString())
                .deviceSetCode(resultMap.get(DEVICE_SET_CODE.getColumn()).toString())
                .deviceSetId(resultMap.get(DEVICE_SET_ID.getColumn()).toString())
                .productCategoryCode(resultMap.get(PRODUCT_CATEGORY_CODE.getColumn()).toString())
                .constituents(resultMap.get(CONSTITUENTS.getColumn()).toString())
                .licenseProductTypeId(resultMap.get(LICENSE_PRODUCT_TYPE_ID.getColumn()).toString())
                .createdBy(resultMap.get(CREATED_BY.getColumn()).toString())
                .createdDate(resultMap.get(CREATED_DATE.getColumn()).toString())
                .updatedBy(resultMap.get(UPDATED_BY.getColumn()).toString())
                .updatedDate(resultMap.get(UPDATED_DATE.getColumn()).toString())
                .mahNameLocalized(resultMap.get(MAH_NAME_LOCALIZED.getColumn()).toString())
                .hideLicenseInCpd(Boolean.valueOf(resultMap.get(HIDE_LICENSE_IN_CPD.getColumn()).toString()))
                .licenseTypeCodePrimaryMode(resultMap.get(LICENSE_TYPE_CODE_PRIMARY_MODE.getColumn()).toString())
                .constituentsPartNamesLocalized(Arrays.asList(resultMap.get(CONSTITUENTS_PART_NAME_LOCALIZED.getColumn()).toString().split(listDelimiter)))
                .fdaProductCode(resultMap.get(FDA_PRODUCT_CODE.getColumn()).toString())
                .build();
        return product;
    }
}
