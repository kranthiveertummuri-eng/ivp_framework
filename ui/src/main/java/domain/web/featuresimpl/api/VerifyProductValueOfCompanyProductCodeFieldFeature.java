package domain.web.featuresimpl.api;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;

public class VerifyProductValueOfCompanyProductCodeFieldFeature implements Feature {

    private final String caseNumber;
    private final String productNameAsReported;
    private final String expectedCompanyDrugCode;

    public VerifyProductValueOfCompanyProductCodeFieldFeature(String caseNumber, String productNameAsReported, String expectedCompanyDrugCode) {
        this.caseNumber = caseNumber;
        this.productNameAsReported = productNameAsReported;
        this.expectedCompanyDrugCode = expectedCompanyDrugCode;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        APIPageFactory.getAPIVerify()
                .verifyProductValueOfCompanyDrugCodeFieldFeature(caseNumber, productNameAsReported, expectedCompanyDrugCode);
    }

}
