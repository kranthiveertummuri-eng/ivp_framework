package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.JavaScriptFunction;

import java.util.List;

import static utils.TimeUtils.waitABit;

public class ELEM158349_Impl implements Feature {
    private String section = UIStrings.VACCINATION_DETAILS;
    private List<String> labelShouldPresent = List.of(UIStrings.VACCINE_TYPE);
    private List<String> labelShouldNotPresent = List.of(UIStrings.FIRST_DOSE
            , UIStrings.ROUTE_OF_ADMINISTRATION, UIStrings.VACCINATION_SITE, UIStrings.NUMBER_OF_DOSES
            , UIStrings.BATCH_LOT_NUMBER, UIStrings.MANUFACTURER_NUMBER, UIStrings.VACCINE_PURCHASED_BY);
    String product;
    public ELEM158349_Impl(String product) {
        this.product = product;
    }
    @Override
    public void init() {
    }
    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductNameAsReportedPressEnterAndVerifyEncodingMessage(product)
                .verifySectionIsVisible(section)
                .verifyLabelsUnderSection(section, labelShouldPresent)
                .verifyLabelsNotPresentUnderSection(section, labelShouldNotPresent)
                .clickSave()
                .clickOnProductInGrid(product)
                .verifySectionIsVisible(section)
                .verifyLabelsUnderSection(section, labelShouldPresent)
                .verifyLabelsNotPresentUnderSection(section, labelShouldNotPresent)
                .clickOnEditButtonFullView()
                .verifySectionIsVisible(section)
                .verifyLabelsUnderSection(section, labelShouldPresent)
                .verifyLabelsNotPresentUnderSection(section, labelShouldNotPresent)
                .clickSave();
        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .selectProductIndicator("Vaccine").waitUntilDisplayed()
                .verifySectionIsVisible(section);
        JavaScriptFunction.waitForHTML(); waitABit();
        UnifiedPageFactory.getProductFullViewEdit()
                .verifySectionIsVisible(section)
                .verifyLabelsUnderSection(section, labelShouldPresent)
                .verifyLabelsNotPresentUnderSection(section, labelShouldNotPresent)
                .clickSave()
                .clickOnProductInGrid(UIStrings.CLICK_TO_VIEW)
                .verifySectionIsVisible(section)
                .verifyLabelsUnderSection(section, labelShouldPresent)
                .verifyLabelsNotPresentUnderSection(section, labelShouldNotPresent)
                .clickOnEditButtonFullView()
                .verifySectionIsVisible(section)
                .verifyLabelsUnderSection(section, labelShouldPresent)
                .verifyLabelsNotPresentUnderSection(section, labelShouldNotPresent);
    }
}
