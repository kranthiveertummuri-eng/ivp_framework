package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.IPatientProductHistoryOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;

public class FillPatientProductHistoryUsingManualCodingFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private IPatientProductHistoryOverlay productHistoryOverlay;
    private ProductComponentModel productModel;

    public FillPatientProductHistoryUsingManualCodingFeature(InboxComponentModel model, ProductComponentModel productModel) {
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
        productHistoryOverlay.fillProductNameAsReported(productModel.getProductNameAsReported())
                .openWhoDrugBrowser().clickSearchBtn("All")
                .selectFirstRecord()
                .confirmEncoding();
        productHistoryOverlay.save();
    }
}