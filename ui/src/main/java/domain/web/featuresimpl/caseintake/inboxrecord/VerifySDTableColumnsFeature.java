package domain.web.featuresimpl.caseintake.inboxrecord;

import data.dto.SDDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;
import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifySDTableColumnsFeature extends InboxRecordBaseFeature implements Feature {
    private InboxComponentModel model;
    private final List<String> columns;

    public VerifySDTableColumnsFeature(InboxComponentModel model, SDDto sdDto, List<String> columns) {
        this.model = model;
        this.columns = columns;
    }

    public VerifySDTableColumnsFeature(List<String> columns) {
        this.columns = columns;
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            openInboxItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        waitForHTML();
        UnifiedPageFactory.getSelectSourceDocumentOverlay().verifyTableColumns(columns);
    }
}
