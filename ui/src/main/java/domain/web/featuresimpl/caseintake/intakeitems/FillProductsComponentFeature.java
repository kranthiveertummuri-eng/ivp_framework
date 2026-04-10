package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IProductOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;

import java.util.Objects;
import java.util.stream.Stream;

import static utils.JavaScriptFunction.waitForHTML;

public class FillProductsComponentFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final ProductComponentModel[] productModels;
    private IIntakeItemRecordPage page;

    public FillProductsComponentFeature(InboxComponentModel model, ProductComponentModel... productModels) {
        this.model = model;
        this.productModels = productModels;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        Stream.of(productModels).forEach(productComponentModel -> {
            IProductOverlay productOverlay = page.getProductComponent().openProductOverlay();
            if (Objects.nonNull(productComponentModel.getProductIndicator()))
                productOverlay.selectProductIndicator(productComponentModel.getProductIndicator());
            if (Objects.nonNull(productComponentModel.getProductType()))
                productOverlay.selectProductType(productComponentModel.getProductType());
            if (Objects.nonNull(productComponentModel.getProductNameAsReported()))
                productOverlay.fillProductNameAsReported(productComponentModel.getProductNameAsReported());
            if (Objects.nonNull(productComponentModel.getResponsiblePhysician()))
                productOverlay.fillResponsiblePhysician(productComponentModel.getResponsiblePhysician());
            productOverlay.save();
            waitForHTML();
        });
    }
}
