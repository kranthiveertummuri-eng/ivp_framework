package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.AttachmentsTableFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SDTableFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

public class VerifyDefaultDocumentValidityStatusFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;

    private final SDDto sdDto;

    public VerifyDefaultDocumentValidityStatusFeature(InboxComponentModel model, SDDto sdDto) {
        this.model = model;
        this.sdDto = sdDto;
    }

    @Override
    public void init() {
        openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnAttachmentInGrid(sdDto.getFileName())
                .verifyDocumentValidity(true)
                .verifyMarkAsInvalidButtonPresent(true)
                .verifyMarkAsValidButtonPresent(false);
        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
    }
}
