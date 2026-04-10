package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.InitialFollowUpOverlay;
import data.models.caseintake.InitialFollowUpComponentModel;

import java.util.Objects;

public class FillInitialFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private final InitialFollowUpComponentModel initialFollowUpModel;

    public FillInitialFieldsFeature(InitialFollowUpComponentModel initialFollowUpModel) {
        this.initialFollowUpModel = initialFollowUpModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        InitialFollowUpOverlay initialOverlay = new InitialFollowUpOverlay();
        if (Objects.nonNull(initialFollowUpModel.getLocalReceiptDate()))
            initialOverlay.fillLocalReceiptDate(initialFollowUpModel.getLocalReceiptDate());
        if (Objects.nonNull(initialFollowUpModel.getCentralReceiptDate()))
            initialOverlay.fillCentralReceiptDate(initialFollowUpModel.getCentralReceiptDate());
        if (Objects.nonNull(initialFollowUpModel.getManufacturerReceiptDate()))
            initialOverlay.fillManufacturerReceiptDate(initialFollowUpModel.getManufacturerReceiptDate());
        if (initialFollowUpModel.isOverrideCaseSeriousness() == true)
            initialOverlay.clickOverrideCaseSeriousnessCheckbox();
        if (Objects.nonNull(initialFollowUpModel.getCaseValidity()))
            initialOverlay.selectCaseValidity(initialFollowUpModel.getCaseValidity());
        if (Objects.nonNull(initialFollowUpModel.getCaseCategory()))
            initialOverlay.fillCaseCategory(initialFollowUpModel.getCaseCategory());
        if (Objects.nonNull(initialFollowUpModel.getCountryOfIncidence()))
            initialOverlay.fillCountryOfIncidence(initialFollowUpModel.getCountryOfIncidence());
    }
}