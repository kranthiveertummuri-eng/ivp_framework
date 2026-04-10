package domain.web.featuresimpl.caseintake.product;

import db.models.RefProductHierarchyModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.SnowFlakePageFactory;


public class VerifyNonCompanyProductFlagForRefProductHierarchyFeature implements Feature {

    private final RefProductHierarchyModel productHierarchyModel;
    private final boolean expectedNonCompanyProductFlag;

    public VerifyNonCompanyProductFlagForRefProductHierarchyFeature(RefProductHierarchyModel productHierarchyModel, boolean expectedNonCompanyProductFlag) {
        this.productHierarchyModel = productHierarchyModel;
        this.expectedNonCompanyProductFlag = expectedNonCompanyProductFlag;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        SnowFlakePageFactory.getSnowFlakeVerify().verifyNonCompanyProductFlag(productHierarchyModel, expectedNonCompanyProductFlag);
    }

}
