package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.IPatientMedicalHistoryOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;

import java.util.Objects;

public class FillPatientMedicalHistoryFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private IPatientMedicalHistoryOverlay medicalHistoryOverlay;
    private ProductComponentModel productModel;
    public FillPatientMedicalHistoryFeature(InboxComponentModel model, ProductComponentModel productModel) {
        this.model = model;
        this.productModel = productModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        medicalHistoryOverlay = page.getPatientMedicalHistoryComponent().clickNewButton();
        medicalHistoryOverlay.verifyPopupOpen();
        fillProduct();
        Selenide.sleep(5000);
        medicalHistoryOverlay.save();
    }

    private void fillProduct() {
        if (Objects.nonNull(productModel.getStartDate()))
            medicalHistoryOverlay.fillStartDate(productModel.getStartDate());
        if (Objects.nonNull(productModel.getEndDate()))
            medicalHistoryOverlay.fillEndDate(productModel.getEndDate());
        if (Objects.nonNull(productModel.getConditionAsReported()))
            medicalHistoryOverlay.fillConditionAsReported(productModel.getConditionAsReported());
    }
}