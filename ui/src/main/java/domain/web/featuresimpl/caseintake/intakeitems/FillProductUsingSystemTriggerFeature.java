package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IProductOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.openqa.selenium.Keys;

import java.util.Objects;

import static com.codeborne.selenide.Selenide.actions;

public class FillProductUsingSystemTriggerFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel intakeModel;
    private final ProductComponentModel productModel;
    private IIntakeItemRecordPage page;
    private IProductOverlay productOverlay;

    public FillProductUsingSystemTriggerFeature(InboxComponentModel intakeModel, ProductComponentModel productModel) {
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
        actions().sendKeys(Keys.ENTER).build().perform();
        CaseIntakePageFactory.getCPDBrowserOverlay().selectFirstRecord();
        page.verifyToasterMessage("The Product has been encoded successfully");
        productOverlay.save();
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
