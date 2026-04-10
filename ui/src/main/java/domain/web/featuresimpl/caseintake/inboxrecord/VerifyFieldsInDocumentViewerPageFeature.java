package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDocumentViewerPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.ArrayList;
import java.util.List;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyFieldsInDocumentViewerPageFeature extends InboxRecordBaseFeature implements Feature {
    private String docName;
    private final List<String> columns;


    public VerifyFieldsInDocumentViewerPageFeature(String docName, List<String> columns) {
        this.docName = docName;
        this.columns = columns;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IDocumentViewerPage iDocumentViewerPage = UnifiedPageFactory.getWrappedInboxItemRecord()
                .getSourceDocumentsComponent().openDocument(docName);
        waitForHTML();
        int size = columns.size();
        List<String> first = new ArrayList<>(columns.subList(0, (size) / 3));
        List<String> second = new ArrayList<>(columns.subList((size) / 3, 2 *(size) / 3));
        List<String> third = new ArrayList<>(columns.subList((2 *(size) / 3), size));

        iDocumentViewerPage.verifyFields(first);
        iDocumentViewerPage.verifyFields(second);
        iDocumentViewerPage.verifyFields(third);
        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
    }
}
