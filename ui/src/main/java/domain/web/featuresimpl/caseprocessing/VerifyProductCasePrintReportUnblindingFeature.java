package domain.web.featuresimpl.caseprocessing;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IFormPrintPreviewTab;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;

import java.time.Duration;
import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyProductCasePrintReportUnblindingFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private ProductComponentModel product;
    private IFormPrintPreviewTab previewTab;
    private boolean isActual;

    public VerifyProductCasePrintReportUnblindingFeature(InboxComponentModel model, ProductComponentModel product, boolean isActual) {
        this.model = model;
        this.product = product;
        this.isActual = isActual;
    }

    @Override
    public void init() {
        waitForHTML(Duration.ofSeconds(60));
    }

    @Override
    public void execute() {
        previewTab = CaseIntakePageFactory.getFormPrintPreviewTab().verifyPrintFormPreviewDisplayed(true);
        if (Objects.nonNull(product.getProductNameAsReportedDVC()))
            verifyProductNameAsReported();
        if (Objects.nonNull(product.getProductName()))
            verifyProductName();
        if (Objects.nonNull(product.getGenericName()))
            verifyGenericName();
    }

    private void verifyProductNameAsReported() {
        if (product.getProductNameAsReportedDVC().length() < 20) {
            previewTab.verifyProductSectionLabel("Product Name as Reported", isActual ? product.getProductNameAsReportedDVC() : product.getBlindedProductNameAsReportedDVC());
        } else {
            previewTab.verifyBlindedProductSectionLabel("Product Name as Reported", isActual ? product.getProductNameAsReportedDVC() : product.getBlindedProductNameAsReportedDVC());
        }
    }

    private void verifyProductName() {
        if (product.getProductName().length() < 20) {
            previewTab.verifyProductSectionLabel("Product Name", isActual ? product.getProductName() : product.getBlindedProductName());
        } else {
            previewTab.verifyBlindedProductSectionLabel("Product Name", isActual ? product.getProductName() : product.getBlindedProductName());
        }
    }

    private void verifyGenericName() {
        if (product.getGenericName().length() < 20) {
            previewTab.verifyProductSectionLabel("Generic Name", isActual ? product.getGenericName() : "BLINDED");
        } else {
            previewTab.verifyBlindedProductSectionLabel("Generic Name", isActual ? product.getGenericName() : "BLINDED");
        }
    }
}