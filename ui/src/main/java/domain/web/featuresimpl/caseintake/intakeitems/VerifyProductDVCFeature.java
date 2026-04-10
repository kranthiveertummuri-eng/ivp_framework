package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IProductOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyProductDVCFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final ProductComponentModel productModel;
    private IIntakeItemRecordPage page;
    private boolean isDisplayed;

    public VerifyProductDVCFeature(InboxComponentModel model, ProductComponentModel productModel, boolean isDisplayed) {
        this.model = model;
        this.productModel = productModel;
        this.isDisplayed = isDisplayed;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        IProductOverlay productOverlay =
                page.getProductComponent().editRow();
        waitForHTML();
        if (Objects.nonNull(productModel.getProductNameAsReportedDVC()))
            productOverlay.verifyWarningMessage("Product Name As Reported", productModel.getProductNameAsReportedDVC(), isDisplayed);
        if (Objects.nonNull(productModel.getProductIndicatorDVC()))
            productOverlay.verifyWarningMessage("Product Indicator", productModel.getProductIndicatorDVC(), isDisplayed);
        productOverlay.cancel();
    }
}
