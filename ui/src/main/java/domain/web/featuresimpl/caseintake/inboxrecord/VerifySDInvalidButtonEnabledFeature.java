package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

public class VerifySDInvalidButtonEnabledFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final SDTableFeature sdTableFeature;
    private final boolean isEnabled;
    private IInboxItemRecordPage page;

    public VerifySDInvalidButtonEnabledFeature(InboxComponentModel model, SDDto sdDto, boolean isEnabled) {
        this.model = model;
        this.sdTableFeature = new SDTableFeature(sdDto);
        this.isEnabled = isEnabled;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        sdTableFeature.verifyMarkAsInvalidButtonEnabled(isEnabled);
    }
}
