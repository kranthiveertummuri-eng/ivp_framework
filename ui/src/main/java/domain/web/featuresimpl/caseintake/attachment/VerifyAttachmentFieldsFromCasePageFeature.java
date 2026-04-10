package domain.web.featuresimpl.caseintake.attachment;

import data.models.caseintake.AttachmentComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyAttachmentFieldsFromCasePageFeature implements Feature {

    private AttachmentComponentModel attachmentComponentModel;

    public VerifyAttachmentFieldsFromCasePageFeature(AttachmentComponentModel attachmentComponentModel) {
        this.attachmentComponentModel = attachmentComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnAttachmentInGrid(attachmentComponentModel.getAttachmentName())
                .verifyAllFields(attachmentComponentModel);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }
}

