package domain.web.featuresimpl.caseintake.product;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;

public class VerifyCompanyProductFlagForEncodedProductOnIntakeFeature implements Feature {

    private final String intakeId;
    private final String productNameAsReported;
    private final String expectedCompanyProductFlag;

    public VerifyCompanyProductFlagForEncodedProductOnIntakeFeature(String intakeId, String productNameAsReported, String expectedCompanyProductFlag) {
        this.intakeId = intakeId;
        this.productNameAsReported = productNameAsReported;
        this.expectedCompanyProductFlag = expectedCompanyProductFlag;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        APIPageFactory.getAPIVerify().verifyCompanyProductFlagByIntakeIdAndProductNameAsReported(intakeId, productNameAsReported, expectedCompanyProductFlag);
    }
}

