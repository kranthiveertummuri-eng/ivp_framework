package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import java.util.List;

public class VerifySDTableColumnsMissingFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SDTableFeature sdTableFeature;
    private final List<String> columns;
    private IInboxItemRecordPage page;


    public VerifySDTableColumnsMissingFeature(InboxComponentModel model, SDDto sdDto, List<String> columns) {
        this.model = model;
        this.sdTableFeature = new SDTableFeature(sdDto);
        this.columns = columns;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        sdTableFeature.verifySDTableColumnsMissing(columns);
    }
}
