package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.enums.caseintake.ProductEncodingTerms;
import data.picklists.ProductIndicatorSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import static data.constans.UIStrings.AUTO_CODING_REVIEW;

public class E2B_R3_Verify_DVC_triggered_when_product_encoded_with_Partial_First_Word_Ignore_match_Impl implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseErrorWarnings()
                .clickCaseErrorandWarning(AUTO_CODING_REVIEW);

        UnifiedPageFactory.getProductFullViewEdit()
                .setProductNameAsReported(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH)
                .clickSave()
                .clickOnProductInGrid(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH)
                .verifyDVCMessageForProductNameAsReported(AUTO_CODING_REVIEW, false);

        UnifiedPageFactory.getCaseProcessingComponents()
                .closeAllCaseTabs();

        UnifiedPageFactory.getCaseErrorWarnings()
                .verifyCaseErrorWarningMessageNotAvailableInFullView(AUTO_CODING_REVIEW);

    }
}
