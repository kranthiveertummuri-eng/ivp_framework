package domain.web.featuresimpl.caseintake.intakeitems;

import data.models.caseintake.InitialFollowUpComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class EditAndSaveInitialFollowUpFeature implements Feature {
    InitialFollowUpComponentModel initialFollowUpModel;


    public EditAndSaveInitialFollowUpFeature(InitialFollowUpComponentModel initialFollowUpModel) {
        this.initialFollowUpModel = initialFollowUpModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage().clickInitialFollowUpEditIcon(initialFollowUpModel.getInitialFollowUp().getText());
        if (Objects.nonNull(initialFollowUpModel.getLocalReceiptDate()))
            UnifiedPageFactory.getInitialFollowUpFullViewEdit().setLRD(initialFollowUpModel.getLocalReceiptDate());
        if (Objects.nonNull(initialFollowUpModel.getCentralReceiptDate()))
            UnifiedPageFactory.getInitialFollowUpFullViewEdit().setCRD(initialFollowUpModel.getCentralReceiptDate());

        UnifiedPageFactory.getInitialFollowUpFullViewEdit().clickSave();
    }
}