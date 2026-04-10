package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyPreviewAccessFeature extends InboxRecordBaseFeature implements Feature {
    String fileName;
    private IInboxItemRecordPage page;
    boolean isPreviewAvailable;

    public VerifyPreviewAccessFeature(String fileName, boolean isPreviewAvailable) {
        this.fileName = fileName;
        this.isPreviewAvailable = isPreviewAvailable;
    }

    @Override
    public void init() {
        page = CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public void execute() {
        waitForHTML();
        page.getSourceDocumentsComponent()
                .openDocument(fileName);
        UnifiedPageFactory.getDocumentViewerPage()
                          .verifyPreviewAccessRestricted(isPreviewAvailable);
        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
    }
}
