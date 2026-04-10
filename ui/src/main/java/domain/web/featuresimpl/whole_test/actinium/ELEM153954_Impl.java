package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.SubstanceInformationTooltips;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.JavaScriptFunction;

import static utils.TimeUtils.waitABit;

public class ELEM153954_Impl implements Feature {
    private String productName;
    public ELEM153954_Impl(String productName) {
        this.productName = productName;
    }
    @Override
    public void init() {
    }
    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setValueAndPressEnterProductNameAsReported(productName)
                .waitUntilDisplayed()
                .clickSave()
                .clickOnProductInGrid(productName)
                .expandSubstanceInformation();
        JavaScriptFunction.waitForHTML();
        UnifiedPageFactory.getCaseProcessingComponents()
                .clickGridLink(UIStrings.SUBSTANCE_NAME, ProductEncodingTerms.PARACETAMOL);
        UnifiedPageFactory.getSubstanceInformationFullView()
                .verifySubstanceTermIDVersionLabel()
                .verifySubstanceTermIDLabel()
                .clickOnSubstanceEditBtn()
                .verifyToolTip(SubstanceInformationTooltips.SUBSTANCE_TERMID_VERSION.getLabel(), SubstanceInformationTooltips.SUBSTANCE_TERMID_VERSION.getTootTip())
                .verifyToolTip(SubstanceInformationTooltips.SUBSTANCE_TERMID.getLabel(), SubstanceInformationTooltips.SUBSTANCE_TERMID.getTootTip());
        UnifiedPageFactory.getSubstanceInformationEdit()
                .verifySubstanceTermIdVersionMaxLength("10")
                .verifySubstanceTermIdMaxLength("100")
                .enterSubstanceTermId("TEST")
                .enterSubstanceTermIdVersion("test")
                .clickOnSustanceSaveButton();
        JavaScriptFunction.waitForHTML();
        waitABit();
        UnifiedPageFactory.getSubstanceInformationFullView()
                .verifySubstanceTermIDVersionLabel()
                .verifySubstanceTermIDLabel()
                .verifySubstanceTermIDValue("TEST")
                .verifySubstanceTermIDVersionValue("test");


    }
}