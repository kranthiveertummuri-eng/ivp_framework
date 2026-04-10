package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.enums.caseintake.ProductEncodingTerms;
import data.models.caseintake.CaseComponentModel;
import data.picklists.ProductIndicatorSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;

import static data.enums.caseprocessing.CaseStage.FINALIZATION;
import static data.enums.caseprocessing.CaseStage.REVIEW;
import static data.enums.caseprocessing.TaskEnum.*;

public class ELEM_161227_Impl implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnGlobalFormUnderCsrNavigationWidget()
                .selectOptionToProceed(ProductIndicatorSnowflake.DEVICE)
                .clickProceed();

        UnifiedPageFactory.getCaseProcessingComponents().clickGridLink(UIStrings.PRODUCT_NAME, ProductEncodingTerms.ALCOHOL_PAD);
        UnifiedPageFactory.getProductFullViewEdit()
                .clickOnEditButton()
                .clickSave();
        UnifiedPageFactory.getProductFullViewEdit()
                .verifyDATEErrorMessage("The Report Type is blank.")
                .closeErrorMessage()
                .selectDeviceReportType("Update")
                .clickSave();
    }
}
