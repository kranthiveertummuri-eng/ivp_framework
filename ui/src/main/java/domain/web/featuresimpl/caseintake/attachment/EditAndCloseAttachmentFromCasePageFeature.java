package domain.web.featuresimpl.caseintake.attachment;

import data.models.caseintake.AttachmentComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class EditAndCloseAttachmentFromCasePageFeature implements Feature {

    private AttachmentComponentModel attachmentComponentModel;
    private boolean isCloseSubTabRequired;

    public EditAndCloseAttachmentFromCasePageFeature(AttachmentComponentModel attachmentComponentModel, boolean isCloseSubTabRequired) {
        this.attachmentComponentModel = attachmentComponentModel;
        this.isCloseSubTabRequired = isCloseSubTabRequired;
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
        if(isCloseSubTabRequired){
            UnifiedPageFactory.getWrappedGlobalHeader()
                    .closeActiveSubtabForCI();
        }
    }
}

