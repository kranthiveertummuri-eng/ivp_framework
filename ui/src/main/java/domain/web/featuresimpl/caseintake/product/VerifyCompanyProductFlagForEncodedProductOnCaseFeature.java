package domain.web.featuresimpl.caseintake.product;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;

public class VerifyCompanyProductFlagForEncodedProductOnCaseFeature implements Feature {

    private final String caseId;
    private final String productNameAsReported;
    private final String expectedCompanyProductFlag;

    public VerifyCompanyProductFlagForEncodedProductOnCaseFeature(String caseId, String productNameAsReported, String expectedCompanyProductFlag) {
        this.caseId = caseId;
        this.productNameAsReported = productNameAsReported;
        this.expectedCompanyProductFlag = expectedCompanyProductFlag;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        APIPageFactory.getAPIVerify().verifyCompanyProductFlagByCaseIdAndProductNameAsReported(caseId, productNameAsReported, expectedCompanyProductFlag);
    }
}

