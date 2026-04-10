package utils.wsc.api_query;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.sobjectfields.ProductFields;
import utils.wsc.WSC;
import utils.TestContext;

import java.util.Objects;

import static data.sobjectfields.ProductFields.*;


public class ProductQuery implements IProductQuery {

    @Override
    public String getProductIdByCaseIdAndStudyProductName(String caseId, String studyProductName) {
        String query = "SELECT " + ProductFields.ID + " FROM " + ProductFields.PRODUCT_SOBJECT_NAME
                + " WHERE " + ProductFields.CASE_ID.getName() + " ='" + caseId + "'"
                + " AND " + ProductFields.STUDY_PRODUCT_NAME.getName() + " ='" + studyProductName + "'";
        return WSC.queryAsUser(query, TestContext.getAppUser())[0].getId();
    }

    @Override
    public String getProductIdByCaseId(String caseId, AppUser user) {
        String query = "Select "+ProductFields.ID.getName()+" from "+ProductFields.PRODUCT_SOBJECT_NAME+" where " +
                ProductFields.CASE_ID.getName()+"='"+caseId+"'";
        return WSC.queryAsUser(query, user)[0].getId();
    }

    @Override
    public String getCompanyProductFlagByIntakeIdAndProductNameAsReported(String intakeId, String productNameAsReported) {
        String query = "Select " + COMPANY_PRODUCT_FLAG.getName() + " from " + ProductFields.PRODUCT_SOBJECT_NAME + " where " +
                INTAKE_ID.getName() + "='" + intakeId + "' and " + ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getName() + "='" + productNameAsReported + "'";
        return Objects.nonNull(WSC.queryAsUser(query, TestContext.getAppUser())[0].getSObjectField(COMPANY_PRODUCT_FLAG.getName())) ? WSC.queryAsUser(query, TestContext.getAppUser())[0].getSObjectField(COMPANY_PRODUCT_FLAG.getName()).toString() : UIStrings.EMPTY_STRING;
    }
    @Override
    public String getCompanyProductFlagByCaseIdAndProductNameAsReported(String caseId, String productNameAsReported) {
        String query = "Select " + COMPANY_PRODUCT_FLAG.getName() + " from " + ProductFields.PRODUCT_SOBJECT_NAME + " where " +
                CASE_ID.getName() + "='" + caseId + "' and " + ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getName() + "='" + productNameAsReported + "'";
        return Objects.nonNull(WSC.queryAsUser(query, TestContext.getAppUser())[0].getSObjectField(COMPANY_PRODUCT_FLAG.getName())) ? WSC.queryAsUser(query, TestContext.getAppUser())[0].getSObjectField(COMPANY_PRODUCT_FLAG.getName()).toString() : UIStrings.EMPTY_STRING;
    }
    @Override
    public String getCompanyDrugCodeByCaseNumberAndProductNameAsReported(String caseNumber, String productNameAsReported) {
        String query = "Select " + COMPANY_DRUG_CODE.getName() + " from " + ProductFields.PRODUCT_SOBJECT_NAME + " where " +
                CASE_NUMBER.getName() + "='" + caseNumber + "' and " + ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getName() + "='" + productNameAsReported + "'";
        return WSC.queryAsUser(query, AppUser.SYSTEM_ADMIN_USER)[0].getSObjectField(COMPANY_DRUG_CODE.getName()).toString();
    }

}
