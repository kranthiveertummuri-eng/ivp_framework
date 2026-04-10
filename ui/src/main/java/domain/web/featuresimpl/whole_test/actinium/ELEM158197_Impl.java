package domain.web.featuresimpl.whole_test.actinium;

import data.enums.caseintake.ProductEncodingTerms;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM158197_Impl implements Feature {



    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductNameAsReportedPressEnterAndVerifyEncodingMessage(ProductEncodingTerms.ALCOHOL_PAD)
                .verifyLabelContactName()
                .verifyContactFieldMaxLength("255")
                .clickSave()
                .clickOnProductInGrid(ProductEncodingTerms.ALCOHOL_PAD)
                .verifyContactNameValue("George Daws");
    }
}
