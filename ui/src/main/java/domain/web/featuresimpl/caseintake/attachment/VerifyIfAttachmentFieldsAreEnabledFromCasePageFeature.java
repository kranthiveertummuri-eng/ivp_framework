package domain.web.featuresimpl.caseintake.attachment;

import data.dto.AttachmentFieldsBooleanDto;
import data.models.caseintake.AttachmentComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IReporterFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyIfAttachmentFieldsAreEnabledFromCasePageFeature implements Feature {

    private AttachmentFieldsBooleanDto attachmentFieldsBooleanDto;
    private String attachmentName;

    public VerifyIfAttachmentFieldsAreEnabledFromCasePageFeature(String attachmentName, AttachmentFieldsBooleanDto attachmentFieldsBooleanDto) {
        this.attachmentName = attachmentName;
        this.attachmentFieldsBooleanDto = attachmentFieldsBooleanDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickAttachmentEditButton(attachmentName)
                .verifyEnabledAllFields(attachmentFieldsBooleanDto)
                .clickOnCancelButton();
    }
}

