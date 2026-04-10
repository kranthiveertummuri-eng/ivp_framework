package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.IPatientProductHistoryOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import org.openqa.selenium.Keys;

import java.util.Objects;

import static com.codeborne.selenide.Selenide.actions;

public class FillPatientProductHistoryUsingSystemCodingFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private IPatientProductHistoryOverlay productHistoryOverlay;
    private ProductComponentModel productModel;

    public FillPatientProductHistoryUsingSystemCodingFeature(InboxComponentModel model, ProductComponentModel productModel) {
        this.model = model;
        this.productModel = productModel;
    }

    public FillPatientProductHistoryUsingSystemCodingFeature(ProductComponentModel productModel) {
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
        IIntakeItemRecordPage page = UnifiedPageFactory.getWrappedIntakeItemRecord();
        productHistoryOverlay = page.getPatientProductHistoryComponent()
                .clickNewButton()
                .verifyPopupOpen();
        productHistoryOverlay.fillProductNameAsReported(productModel.getProductNameAsReported());
        actions().sendKeys(Keys.ENTER).build().perform();
        page.verifyToasterMessage("The Product has been encoded successfully");
        productHistoryOverlay.save();
    }
}