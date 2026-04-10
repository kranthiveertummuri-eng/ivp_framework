package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.IPatientProductHistoryOverlay;

import java.util.Objects;

public class FillParentProductHistoryFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private ProductComponentModel productModel;
    private IPatientProductHistoryOverlay productHistoryOverlay;

    public FillParentProductHistoryFeature(InboxComponentModel model, ProductComponentModel productModel) {
        this.model = model;
        this.productModel = productModel;
    }

    public FillParentProductHistoryFeature(ProductComponentModel productModel) {
        this.productModel = productModel;
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        productHistoryOverlay = UnifiedPageFactory.getWrappedIntakeItemRecord().getParentProductHistoryComponent().clickNewButton().verifyPopupOpen();
        fillProduct();
        Selenide.sleep(5000);
        productHistoryOverlay.save();
    }

    private void fillProduct() {
        if (Objects.nonNull(productModel.getStartDate()))
            productHistoryOverlay.fillStartDate(productModel.getStartDate());
        if (Objects.nonNull(productModel.getEndDate()))
            productHistoryOverlay.fillEndDate(productModel.getEndDate());
        if (Objects.nonNull(productModel.getProductNameAsReported()))
            productHistoryOverlay.fillProductNameAsReported(productModel.getProductNameAsReported());
        if (Objects.nonNull(productModel.getReactionAsReported()))
            productHistoryOverlay.fillReactionAsReported(productModel.getReactionAsReported());
        if (Objects.nonNull(productModel.getIndicationAsReported()))
            productHistoryOverlay.fillIndicationAsReported(productModel.getIndicationAsReported());
    }

}