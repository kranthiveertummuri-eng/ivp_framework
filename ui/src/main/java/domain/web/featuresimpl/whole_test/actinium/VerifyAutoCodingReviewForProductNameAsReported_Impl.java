package domain.web.featuresimpl.whole_test.actinium;
import data.constans.UIStrings;
import data.picklists.GenderIdentificationPicklist;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

import static data.constans.UIStrings.AUTO_CODING_REVIEW;

public class VerifyAutoCodingReviewForProductNameAsReported_Impl implements Feature {

    public VerifyAutoCodingReviewForProductNameAsReported_Impl(String productName) {
        this.productName = productName;
    }

    String productName;


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(productName)
                .verifyDVCMessageForProductNameAsReported(AUTO_CODING_REVIEW,true);
        UnifiedPageFactory.getCaseProcessingComponents()
                .closeAllCaseTabs();
        UnifiedPageFactory.getCaseErrorWarnings()
                .verifyCaseErrorWarningMessage(AUTO_CODING_REVIEW);
    }
}
