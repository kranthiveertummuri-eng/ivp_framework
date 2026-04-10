package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IProductOverlay;
import domain.web.page_objects_unified.overlays.NoticeOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;

import java.util.Objects;

public class VerifyNotAvailabilityToProductGroupFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel intakeModel;
    private final ProductComponentModel productModel;
    private IIntakeItemRecordPage page;
    private IProductOverlay productOverlay;

    public VerifyNotAvailabilityToProductGroupFeature(InboxComponentModel intakeModel, ProductComponentModel productModel) {
        this.intakeModel = intakeModel;
        this.productModel = productModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, intakeModel);
    }

    @Override
    public void execute() {
        productOverlay = page.getProductComponent().openProductOverlay();

        fillProduct();
        productOverlay.openCPDBrowser()
                .clickSearchBtn("All");

        new NoticeOverlay().verifyNoResultsFoundError();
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
