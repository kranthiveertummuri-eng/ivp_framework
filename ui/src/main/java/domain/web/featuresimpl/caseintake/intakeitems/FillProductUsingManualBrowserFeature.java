package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IProductOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class FillProductUsingManualBrowserFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel intakeModel;
    private final ProductComponentModel productModel;
    private IIntakeItemRecordPage page;
    private IProductOverlay productOverlay;

    private boolean useCPD;

    public FillProductUsingManualBrowserFeature(InboxComponentModel intakeModel, ProductComponentModel productModel, boolean useCPD) {
        this.intakeModel = intakeModel;
        this.productModel = productModel;
        this.useCPD = useCPD;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, intakeModel);
    }

    @Override
    public void execute() {
        productOverlay = page.getProductComponent().openProductOverlay();

        fillProduct();
        if (useCPD) {
            productOverlay.openCPDBrowser()
                    .clickSearchBtn("All")
                    .selectFirstRecord();
        } else {
            productOverlay.openWhoDrugBrowser()
                    .clickSearchBtn("All")
                    .selectFirstRecord()
                    .confirmEncoding();
        }
        productOverlay.save();
        waitForHTML();
    }

    private void fillProduct() {
        if (Objects.nonNull(productModel.getProductIndicator()))
            productOverlay.selectProductIndicator(productModel.getProductIndicator());
        if (Objects.nonNull(productModel.getProductType()))
            productOverlay.selectProductType(productModel.getProductType());
        if (Objects.nonNull(productModel.getProductNameAsReported()))
            productOverlay.fillProductNameAsReported(productModel.getProductNameAsReported());
    }
}
