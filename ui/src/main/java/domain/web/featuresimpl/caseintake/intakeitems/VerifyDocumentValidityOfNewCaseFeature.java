package domain.web.featuresimpl.caseintake.intakeitems;

import data.dto.SDDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.SDTableFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import helpers.SOQLHelpers;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class VerifyDocumentValidityOfNewCaseFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SDTableFeature sdTableFeature;
    private final boolean isDocumentUploaded;
    private final boolean isCaseCreated;
    private final SDDto sdDto;


    public VerifyDocumentValidityOfNewCaseFeature(InboxComponentModel model, SDDto sdDto, boolean isDocumentUploaded, boolean isCaseCreated) {
        this.model = model;
        this.sdDto = sdDto;
        this.sdTableFeature = new SDTableFeature(sdDto);
        this.isDocumentUploaded = isDocumentUploaded;
        this.isCaseCreated = isCaseCreated;
    }

    @Override
    public void init() {
        openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnAttachmentInGrid(sdDto.getFileName())
                .verifyMarkAsInvalidButtonPresent(false);
        sdTableFeature.verifyMarkAsValidButtonEnabled(false);
        sdTableFeature.verifyMarkAsInvalidButtonEnabled(false);
        if (isCaseCreated) {
            boolean isDocExist = SOQLHelpers.isDocumentExistFromCaseByIntakeId(getIntakeByInbox(model).getId(), sdDto.getFileName());
            if (isDocumentUploaded) {
                assertTrue(isDocExist, "Document is not loaded to Case section");
            } else {
                assertFalse(isDocExist, "Document is loaded to Case section");
            }
        }
    }
}
