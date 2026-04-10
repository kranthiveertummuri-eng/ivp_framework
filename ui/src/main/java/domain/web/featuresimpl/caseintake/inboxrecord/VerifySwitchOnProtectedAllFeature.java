package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

public class VerifySwitchOnProtectedAllFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private boolean isNotProtected;
    private boolean isEnabled;

    public VerifySwitchOnProtectedAllFeature(InboxComponentModel model, boolean isEnabled, boolean isNotProtected) {
        this.model = model;
        this.isNotProtected = isNotProtected;
        this.isEnabled = isEnabled;
    }

    @Override
    public void init() {
        openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        SDTableFeature sdTableFeature = new SDTableFeature(SDDto.builder().build());
        sdTableFeature.verifyProtectedAllToggleSwitchedOn(isNotProtected);
        sdTableFeature.verifyProtectedAllToggleEnabled(isEnabled);
    }
}
