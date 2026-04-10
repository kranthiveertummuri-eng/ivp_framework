package domain.web.featuresimpl.caseintake.product;

import data.dto.CPDSearchFieldsForDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class EncodeCPDProductViaManualFlow_Impl implements Feature {

    private final String productNameAsReported;
    private final CPDSearchFieldsForDto cpdSearchFieldsForDto;

    public EncodeCPDProductViaManualFlow_Impl(String productNameAsReported, CPDSearchFieldsForDto cpdSearchFieldsForDto) {
        this.productNameAsReported = productNameAsReported;
        this.cpdSearchFieldsForDto = cpdSearchFieldsForDto;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductNameAsReported(productNameAsReported)
                .clickCPDBrowserIcon();
        if (UnifiedPageFactory.getWrappedGlobalHeader().verifyIfNoticeIsDisplayed(true)) {
            UnifiedPageFactory.getWrappedGlobalHeader()
                    .clickCloseOnNoticePopUp();
        }

        UnifiedPageFactory.getCPDBrowserOverlay()
                .fillAllFields(cpdSearchFieldsForDto)
                .executeBrowserSearch()
                .selectItemByApprovalname(productNameAsReported)
                .clickSelectBtn();
        UnifiedPageFactory.getProductFullViewEdit()
                .waitUntilDisplayed()
                .clickSave();
    }
}

