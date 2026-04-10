package domain.web.featuresimpl.whole_test.beryllium.cpd;

import data.dto.LicenseForAdditionalProductCategoriesGridDto;
import db.queries.objects.ProductQueries;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.ProductComponentModel;
import org.testng.Assert;

import java.util.ArrayList;

public class ELEM140287_Impl implements Feature {
    private final ProductComponentModel mainProduct;
    private final boolean shouldBeEncoded;
    private final ArrayList<LicenseForAdditionalProductCategoriesGridDto> additionalLicenses;

    public ELEM140287_Impl(ProductComponentModel mainProduct, boolean shouldBeEncoded,
                           ArrayList<LicenseForAdditionalProductCategoriesGridDto> additionalLicenses) {
        this.mainProduct = mainProduct;
        this.shouldBeEncoded = shouldBeEncoded;
        this.additionalLicenses = additionalLicenses;
    }

    private void testDataValidation() {
        //check that there is only 1 match for Approval Name + Country = COI in DB
        int recordCountForApprovalName = ProductQueries.getActiveProductCountForApprovalName(mainProduct.getApprovalName());
        Assert.assertEquals(recordCountForApprovalName, 1, "Expected: 1 match for ApprovalName&COI; Obtained: " + recordCountForApprovalName + " match(es)");

        // check that Test Product is equal to the single found product in DB
        ProductComponentModel obtainedProductFromDB = ProductQueries.getActiveLicenseWithEarliestActiveDateAndMinSortOrderByApprovalNameAndCountryRegion(mainProduct.getApprovalName(), mainProduct.getLicenseCountryRegion());
        Assert.assertEquals(obtainedProductFromDB, mainProduct);

    }

    @Override
    public void init() {
        testDataValidation();
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyProductEncoding(mainProduct.getApprovalName(), shouldBeEncoded)
                .clickOnProductInGrid(mainProduct.getApprovalName())
                .clickAdditionalInfoSection()
                .verifyLicenseNumber(mainProduct.getLicenseNumber())
                .verifyLicenseCountryRegion(mainProduct.getLicenseCountryRegion())
                .verifyLicenseName(mainProduct.getLicenseName())
                .verifyLicenseCodeType(mainProduct.getLicenseCodeType())
                .verifyLicenseProductType(mainProduct.getLicenseType())
                .verifyAdditionalProductCategoriesGridSize(additionalLicenses.size());
        for (LicenseForAdditionalProductCategoriesGridDto license : additionalLicenses) {
            UnifiedPageFactory.getProductFullView()
                    .verifyAdditionalProductCategoriesGridContainsItem(license.getProductName())
                    .verifyLicenseProductTypeInAdditionalProductCategoriesGrid(license.getProductName(), license.getLicenseProductType().getLabelLocalized())
                    .verifyActiveInAdditionalProductCategoriesGrid(license.getProductName(), license.getActive().getText());
        }
    }
}
