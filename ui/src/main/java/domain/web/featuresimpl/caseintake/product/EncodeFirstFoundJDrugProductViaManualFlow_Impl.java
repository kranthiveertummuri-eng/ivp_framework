package domain.web.featuresimpl.caseintake.product;

import data.dto.JDrugSearchFieldsDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;

public class EncodeFirstFoundJDrugProductViaManualFlow_Impl implements Feature {

    private final String productNameAsReported;
    private final JDrugSearchFieldsDto jDrugSearchFieldsDto;

    public EncodeFirstFoundJDrugProductViaManualFlow_Impl(String productNameAsReported, JDrugSearchFieldsDto jDrugSearchFieldsDto) {
        this.productNameAsReported = productNameAsReported;
        this.jDrugSearchFieldsDto = jDrugSearchFieldsDto;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductNameAsReported(productNameAsReported)
                .clickJDrugBrowserIcon();
        if (jDrugSearchFieldsDto.getJDrugCode() != null) {
            UnifiedPageFactory.getJDrugBrowserOverlay()
                    .setAndSelectInputForJDrugCode(jDrugSearchFieldsDto.getJDrugCode());
        }
        if (jDrugSearchFieldsDto.getProductName() != null) {
            UnifiedPageFactory.getJDrugBrowserOverlay()
                    .setProductName(jDrugSearchFieldsDto.getProductName());
        }

        UnifiedPageFactory.getJDrugBrowserOverlay()
                .clickSearch()
                .selectFirstFoundDrug()
                .clickSkipWHODDEncoding()
                .clickSubmit()
                .confirmProductEncoding()
                .clickSave();
    }
}

