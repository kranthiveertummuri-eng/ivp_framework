package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICPDBrowserOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IProductOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;

import java.util.Objects;

import static data.picklists.ProductTypeSnowflake.CONCOMITANT;
import static data.picklists.ProductTypeSnowflake.COMPANY_SUSPECT;

public class VerifyProductBrowserOverlayFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel intakeModel;
    private final ProductComponentModel productModel, verifiedBrowserModel;
    private IIntakeItemRecordPage page;
    private IProductOverlay productOverlay;
    private ICPDBrowserOverlay cpdBrowserOverlay;
    private IWhoDrugBrowserOverlay whoDrugBrowserOverlay;

    public VerifyProductBrowserOverlayFieldsFeature(InboxComponentModel intakeModel, ProductComponentModel productModel, ProductComponentModel verifiedBrowserModel) {
        this.intakeModel = intakeModel;
        this.productModel = productModel;
        this.verifiedBrowserModel = verifiedBrowserModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, intakeModel);
    }

    @Override
    public void execute() {
        productOverlay = page.getProductComponent().openProductOverlay();
        fillProduct();

        if (productModel.getProductType().equals(COMPANY_SUSPECT)) {
            cpdBrowserOverlay = productOverlay.openCPDBrowser();
            verifyCPDFields();
            cpdBrowserOverlay.closeBrowser();
        }

        if (productModel.getProductType().equals(CONCOMITANT)) {
            whoDrugBrowserOverlay = productOverlay.openWhoDrugBrowser();
            verifyWhoDrugFields();
            whoDrugBrowserOverlay.closeBrowser();
        }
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

    private void verifyCPDFields() {
        if (Objects.nonNull(verifiedBrowserModel.getCountry()))
            cpdBrowserOverlay.verifyCountryFilled(verifiedBrowserModel.getCountry());
    }

    private void verifyWhoDrugFields() {
        if (Objects.nonNull(verifiedBrowserModel.getCountry()))
            whoDrugBrowserOverlay.verifyCountryFilled(verifiedBrowserModel.getCountry());
    }
}
