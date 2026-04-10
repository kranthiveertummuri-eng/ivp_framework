package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.InboxRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyCCScreenTableColumnsFeature extends InboxRecordBaseFeature implements Feature {
    private final List<String> columns;


    public VerifyCCScreenTableColumnsFeature(List<String> columns) {
        this.columns = columns;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        waitForHTML();
        UnifiedPageFactory.getDuplicateSearchPage()
                        .verifyCompareButtonIsEnabled()
                        .verifyTableColumns(columns);
    }
}