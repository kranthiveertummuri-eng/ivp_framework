package domain.web.featuresimpl.caseintake.intakeitems;

import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

import static utils.JavaScriptFunction.waitForHTML;

public class OpenParentProductHistoryRelatedListFeature extends IntakeRecordBaseFeature implements Feature {
    ProductComponentModel productModel;
    private IIntakeItemRecordPage page;

    public OpenParentProductHistoryRelatedListFeature(ProductComponentModel productModel) {
        this.productModel = productModel;
    }

    @Override
    public void init() {
        page = CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public void execute() {
        waitForHTML();
        page.getParentProductHistoryComponent().openRecord(productModel.getProductNameAsReported());
    }
}