package domain.web.featuresimpl.caseintake.attachment;

import data.models.caseintake.AttachmentComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IReporterFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class EditAttachmentFromCasePageFeature implements Feature {

    private AttachmentComponentModel attachmentComponentModel;

    public EditAttachmentFromCasePageFeature(AttachmentComponentModel attachmentComponentModel) {
        this.attachmentComponentModel = attachmentComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickAttachmentEditButton(attachmentComponentModel.getAttachmentName())
                .fillAllFields(attachmentComponentModel)
                .clickOnSaveButtonFullView();
    }
}

