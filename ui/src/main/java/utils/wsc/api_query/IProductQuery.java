package utils.wsc.api_query;

import data.enums.AppUser;

public interface IProductQuery {
    String getProductIdByCaseIdAndStudyProductName(String caseId, String studyProductName);
    String getProductIdByCaseId(String caseNumber, AppUser user);

    String getCompanyProductFlagByIntakeIdAndProductNameAsReported(String caseId, String productNameAsReported);

    String getCompanyProductFlagByCaseIdAndProductNameAsReported(String caseId, String productNameAsReported);

    String getCompanyDrugCodeByCaseNumberAndProductNameAsReported(String caseNumber, String productNameAsReported);
}
