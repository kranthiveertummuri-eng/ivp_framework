package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.IPatientProductHistoryOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;

import java.util.Objects;

public class FillPatientProductHistoryFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private IPatientProductHistoryOverlay productHistoryOverlay;
    private ProductComponentModel productModel;

    public FillPatientProductHistoryFeature(InboxComponentModel model, ProductComponentModel productModel) {
        this.model = model;
        this.productModel = productModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        productHistoryOverlay = page.getPatientProductHistoryComponent()
                .clickNewButton()
                .verifyPopupOpen();
        fillProduct();
        Selenide.sleep(5000);
        productHistoryOverlay.save();
    }

    private void fillProduct() {
        if (Objects.nonNull(productModel.getStartDate()))
            productHistoryOverlay.fillStartDate(productModel.getStartDate());
        if (Objects.nonNull(productModel.getProductNameAsReported()))
            productHistoryOverlay.fillProductNameAsReported(productModel.getProductNameAsReported());
        if (Objects.nonNull(productModel.getReactionAsReported()))
            productHistoryOverlay.fillReactionAsReported(productModel.getReactionAsReported());
        if (Objects.nonNull(productModel.getIndicationAsReported()))
            productHistoryOverlay.fillIndicationAsReported(productModel.getIndicationAsReported());
        if (Objects.nonNull(productModel.getEndDate()))
            productHistoryOverlay.fillEndDate(productModel.getEndDate());
    }
}