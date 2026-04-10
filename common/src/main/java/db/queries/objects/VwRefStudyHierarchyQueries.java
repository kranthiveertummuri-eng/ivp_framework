package db.queries.objects;

import db.models.RefStudyHierarchyModel;
import db.snowflake.SnowFlakeQueries;
import utils.UiStringUtils;

import java.util.List;
import java.util.Map;

public class VwRefStudyHierarchyQueries {


    public static RefStudyHierarchyModel getStudyByStudyArmCode(String uniCode) {
        String query = "SELECT * FROM REF.REF_STUDY_HIERARCHY WHERE STUDY_ARM_PROD_VAR_CODE = '" + uniCode + "'";
        return executeQueryAndReturnRefStudyHierarchyModel(query);
    }

    public static RefStudyHierarchyModel getStudyByStudyArmCodeWithLowestStudyArmSeqId(List<String> codes) {
        String query = "SELECT * FROM REF.REF_STUDY_HIERARCHY WHERE STUDY_ARM_PROD_VAR_CODE in " + UiStringUtils.convertStringListToSqlInParameter(codes) + " order by STUDY_ARM_SEQ_ID ASC LIMIT 1";
        return executeQueryAndReturnRefStudyHierarchyModel(query);
    }

    public static RefStudyHierarchyModel executeQueryAndReturnRefStudyHierarchyModel(String query) {

        Map<String, Object> resultMap = SnowFlakeQueries.executeQueryCached(query);
        resultMap.replaceAll((key, value) -> value == null ? "" : value);

        return RefStudyHierarchyModel.builder()
                .blindedProductNameLocalized(resultMap.get(VwRefStudyHierarchyColumns.BLINDED_PRODUCT_NAME.getColumn()).toString())
                .protocolNum(resultMap.get(VwRefStudyHierarchyColumns.PROTOCOL_NUM.getColumn()).toString())
                .studyTitle(resultMap.get(VwRefStudyHierarchyColumns.STUDY_TITLE.getColumn()).toString())
                .studyCode(resultMap.get(VwRefStudyHierarchyColumns.STUDY_CODE.getColumn()).toString())
                .licenseTypeLocalized(resultMap.get(VwRefStudyHierarchyColumns.LICENSE_TYPE.getColumn()).toString())
                .licenseName(resultMap.get(VwRefStudyHierarchyColumns.LICENSE_NAME.getColumn()).toString())
                .studyArmProdVarCode(resultMap.get(VwRefStudyHierarchyColumns.STUDY_ARM_PROD_VAR_CODE.getColumn()).toString())
                .studyArmNameLocalized(resultMap.get(VwRefStudyHierarchyColumns.STUDY_ARM_NAME.getColumn()).toString())
                .clinicalNameLocalized(resultMap.get(VwRefStudyHierarchyColumns.CLINICAL_NAME.getColumn()).toString())
                .approvalNameLocalized(resultMap.get(VwRefStudyHierarchyColumns.APPROVAL_NAME.getColumn()).toString())
                .genericNameLocalized(resultMap.get(VwRefStudyHierarchyColumns.GENERIC_NAME.getColumn()).toString())
                .productNameLocalized(resultMap.get(VwRefStudyHierarchyColumns.PRODUCT_NAME.getColumn()).toString())
                .studyProductNameLocalized(resultMap.get(VwRefStudyHierarchyColumns.STUDY_PRODUCT_NAME.getColumn()).toString())
                .isPrimary(resultMap.get(VwRefStudyHierarchyColumns.IS_PRIMARY.getColumn()).toString())
                .formulationLocalized(resultMap.get(VwRefStudyHierarchyColumns.FORMULATION.getColumn()).toString())
                .country(resultMap.get(VwRefStudyHierarchyColumns.COUNTRY.getColumn()).toString())
                .licenseName(resultMap.get(VwRefStudyHierarchyColumns.LICENSE_NAME.getColumn()).toString())
                .licenseProductType(resultMap.get(VwRefStudyHierarchyColumns.LICENSE_PRODUCT_TYPE.getColumn()).toString())
                .build();
    }

}
