package domain.web.featuresimpl.caseintake.attachment;

import data.dto.AttachmentFieldsBooleanDto;
import data.picklists.DeleteJustificationSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Arrays;

public class VerifyFieldsArePresentInAttachmentPageFromCasePageFeature implements Feature {

    private AttachmentFieldsBooleanDto attachmentFieldsBooleanDto;
    private String attachmentName;

    public VerifyFieldsArePresentInAttachmentPageFromCasePageFeature(String attachmentName, AttachmentFieldsBooleanDto attachmentFieldsBooleanDto) {
        this.attachmentName = attachmentName;
        this.attachmentFieldsBooleanDto = attachmentFieldsBooleanDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewAttachment()
                .verifyEnabledAllFields(attachmentFieldsBooleanDto)
                .clickOnCancelButton();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnAttachmentInGrid(attachmentName)
                .verifyVisibleAllFields()
                .verifyAttachmentHyperLinkPresent(attachmentName)
                .verifyMarkAsInvalidButtonPresent(true)
                .verifyEditButtonPresent(true)
                .clickOnEditAttachment()
                .verifyEnabledAllFields(attachmentFieldsBooleanDto)
                .verifySaveButton(true)
                .clickOnCancelButton();
        UnifiedPageFactory.getCaseDetailsPage()
                .closeTab()
                .clickAttachmentDeleteButton(attachmentName)
                .verifyInvalidReasons(Arrays.asList(DeleteJustificationSnowflake.values()))
                .clickCancel();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickAttachmentDeleteButton(attachmentName)
                .selectJustification(DeleteJustificationSnowflake.OTHER.getLabelLocalized())
                .fillDeleteOtherComment(DeleteJustificationSnowflake.ADDED_ACCIDENTALLY.getLabelLocalized())
                .clickSave()
                .waitUntilLoaded()
                .verifyAttachmentsGridContainsItem(attachmentName, false);;
    }
}

