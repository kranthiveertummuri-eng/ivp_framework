package domain.web.featuresimpl.whole_test.beryllium.cpd;

import data.dto.LicenseForAdditionalProductCategoriesGridDto;
import db.queries.objects.ProductQueries;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.ProductComponentModel;
import org.testng.Assert;

import java.util.ArrayList;

public class ELEM140286_Impl implements Feature {
    private final String intakeCOI;
    private final ProductComponentModel mainProduct;
    private final boolean shouldBeEncoded;
    private final ArrayList<LicenseForAdditionalProductCategoriesGridDto> additionalLicenses;

    public ELEM140286_Impl(String intakeCOI, ProductComponentModel mainProduct, boolean shouldBeEncoded,
                           ArrayList<LicenseForAdditionalProductCategoriesGridDto> additionalLicenses) {
        this.intakeCOI = intakeCOI;
        this.mainProduct = mainProduct;
        this.shouldBeEncoded = shouldBeEncoded;
        this.additionalLicenses = additionalLicenses;
    }

    private void testDataValidation() {
        //check that there is at least 2 matches for Approval Name + Country = COI in DB
        int recordCountForApprovalNameAndCOI = ProductQueries.getActiveProductCountForApprovalNameAndCountry(mainProduct.getApprovalName(), intakeCOI);
        Assert.assertTrue(recordCountForApprovalNameAndCOI >= 2, "Expected: >= 2 matches for ApprovalName&COI; Obtained: " + recordCountForApprovalNameAndCOI + " match(es)");

        // check that Test Product is equal to the product with the minimum license_active_date and license_sort_order from DB
        ProductComponentModel obtainedProductFromDB = ProductQueries.getActiveLicenseWithEarliestActiveDateAndMinSortOrderByApprovalNameAndCountryRegion(mainProduct.getApprovalName(), intakeCOI);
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
