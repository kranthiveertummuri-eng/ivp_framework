package domain.web.featuresimpl.whole_test.beryllium.cpd;

import data.models.caseintake.ProductComponentModel;
import data.picklists.CountrySnowflake;
import db.queries.objects.ProductQueries;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import synapsert.TestExecutionStatus;
import utils.AssertionUtils;

import java.util.List;

public class ELEM_128735_129672_Impl implements Feature {
    private final List<String> constituentItems;

    private final String approvalName;
    private final String productName;
    private final String genericName ;
    private final String licenseNumber;
    private final String manufacturer ;
    private final String country ;

    public ELEM_128735_129672_Impl() {
        ProductComponentModel productObject= ProductQueries.getProductWithConstituentsByCountry(CountrySnowflake.US.getLabelLocalized());
        this.constituentItems = productObject.getConstituents();
        this.approvalName = productObject.getApprovalName();
        this.productName = productObject.getProductName();
        this.genericName = productObject.getGenericName();
        this.licenseNumber = productObject.getLicenseNumber();
        this.country = productObject.getLicenseCountry();
        this.manufacturer = productObject.getManufacturer();
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductNameAsReported(approvalName)
                .clickCPDBrowserIcon()
                .executeBrowserSearch()
                .selectItemOne()
                .clickSelectBtn();
        UnifiedPageFactory.getProductFullViewEdit()
                .verifyEncodedSuccessfullyMessage()
                .clickSave()
                .clickOnProductInGrid(approvalName)
                .verifyProductName(productName)
                .verifyProductNameAsReported(approvalName)
                .verifyGenericName(genericName)
                .verifyCountryWhereDrugobtained(country)
                .expandAdditionalInformationSection()
                .verifyLicenseCountryRegion(country)
                .verifyManufacturer(manufacturer)
                .verifyLicenseNumber(licenseNumber);
        AssertionUtils.addingResults("ELEM-129672", TestExecutionStatus.Passed);

        for (String item : constituentItems) {
            UnifiedPageFactory.getProductFullView()
                    .verifyThatConstituentInformationGridContainsItem(item);
        }
        AssertionUtils.addingResults("ELEM-128735", TestExecutionStatus.Passed);
    }

}

