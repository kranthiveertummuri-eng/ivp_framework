package domain.web.featuresimpl.caseintake.product;

import db.models.RefProductHierarchyModel;
import domain.web.featuresimpl.Feature;
import org.testng.Assert;

public class VerifyHideLicenseInCpdValue_Impl implements Feature {
    private RefProductHierarchyModel product;
    private boolean hideLicenseInCpdExpectedValue;

    public VerifyHideLicenseInCpdValue_Impl(RefProductHierarchyModel product,
                                            boolean hideLicenseInCpdExpectedValue) {
        this.product = product;
        this.hideLicenseInCpdExpectedValue = hideLicenseInCpdExpectedValue;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        Assert.assertEquals(product.isHideLicenseInCpd(), hideLicenseInCpdExpectedValue, "HIDE_LICENSE_IN_CPD");
    }
}