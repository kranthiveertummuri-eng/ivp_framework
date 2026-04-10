package domain.web.featuresimpl.whole_test.actinium;

import com.codeborne.selenide.Selenide;
import data.constans.UIStrings;
import data.picklists.ProductTypeSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import helpers.DateHelper;
import utils.JavaScriptFunction;

import java.time.LocalDateTime;
import java.util.jar.JarEntry;

import static data.constans.UIWarnings.INVALID_PRODUCT_TYPE_SELECTED;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.TimeUtils.waitABit;

public class Verify_DVC_trigger_for_different_Product_Typ_CPD_dictionary_coding_Impl implements Feature {


    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseErrorWarnings()
                .clickWarningIcon(INVALID_PRODUCT_TYPE_SELECTED);
        UnifiedPageFactory.getProductFullViewEdit()
                .setProductType(ProductTypeSnowflake.NON_COMPANY_SUSPECT.getLabelLocalized())
                .clickSave();

        UnifiedPageFactory.getProductFullView()
                .verifyDVCMessageForProductType(INVALID_PRODUCT_TYPE_SELECTED,false);
        UnifiedPageFactory.getCaseProcessingComponents()
                .closeAllCaseTabs();
        JavaScriptFunction.waitForHTML(); waitABit();
        UnifiedPageFactory.getCaseErrorWarnings()
                .verifyCaseErrorWarningMessage(INVALID_PRODUCT_TYPE_SELECTED,false,1);

        UnifiedPageFactory.getCaseErrorWarnings()
                .clickWarningIcon(INVALID_PRODUCT_TYPE_SELECTED);
        UnifiedPageFactory.getProductFullViewEdit()
                .setProductNameAsReported("")
                .clickWhoDrugBrowserIcon()
                .clickOnCrossRemoveIcon()
                .executeSearch()
                .selectFirstRecord()
                .clickSelectBtn()
                .clickConfirmSelectionBtn()
                .clickOnSaveButton()
                .verifyDVCMessageForProductType(INVALID_PRODUCT_TYPE_SELECTED,false);
        UnifiedPageFactory.getCaseProcessingComponents()
                .closeAllCaseTabs();
        waitForHTML(); waitABit();
        UnifiedPageFactory.getCaseErrorWarnings()
                .verifyCaseErrorWarningMessage(INVALID_PRODUCT_TYPE_SELECTED,false,0);

    }
}
