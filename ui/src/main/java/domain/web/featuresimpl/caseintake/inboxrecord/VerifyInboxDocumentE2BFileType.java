package domain.web.featuresimpl.caseintake.inboxrecord;

import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyInboxDocumentE2BFileType implements Feature {
    private final String e2bFileType;
    private final String fileName;

    public VerifyInboxDocumentE2BFileType(final String fileName, final String e2bFileType) {
        this.e2bFileType = e2bFileType;
        this.fileName = fileName;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedInboxItemRecord().getSourceDocumentsComponent()
                .openDocumentWithStatus(fileName, DocumentExtractionStatusCIIB.EXTRACTED.getName())
                .verifyE2BFileType(e2bFileType);
    }
}
