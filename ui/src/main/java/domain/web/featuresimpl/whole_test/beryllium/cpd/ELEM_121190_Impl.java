package domain.web.featuresimpl.whole_test.beryllium.cpd;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import utils.TestContext;

public class ELEM_121190_Impl implements Feature {
    private final String inboxId;
    private final String productNameAsReported;
    private final String productType;
    private final String productName;
    private final boolean shouldBeEncoded;


    public ELEM_121190_Impl(
            String inboxId, String productNameAsReported, String productType, String productName,
            boolean shouldBeEncoded) {
        this.inboxId = inboxId;
        this.productNameAsReported = productNameAsReported;
        this.productType = productType;
        this.productName = productName;
        this.shouldBeEncoded = shouldBeEncoded;
    }

    @Override
    public void init() {
        String intakeId = CaseIntakePageFactory.getWrappedInboxItemRecord()
                .processE2BInboxToGetIntake(inboxId).get(0);

        APIPageFactory.getAPIUpdate()
                .changeIntakeOwner(intakeId, TestContext.getAppUser());

        UnifiedPageFactory.getWrappedGlobalHeader()
                .navigateToIntakeById(intakeId);
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyProductEncoding(productNameAsReported, shouldBeEncoded)
                .verifyProductTypeInProductsGrid(productNameAsReported, productType)
                .clickOnProductInGrid(productNameAsReported)
                .verifyProductName(productName);
    }
}

