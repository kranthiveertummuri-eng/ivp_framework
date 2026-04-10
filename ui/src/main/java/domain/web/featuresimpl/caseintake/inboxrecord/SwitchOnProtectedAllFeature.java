package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

public class SwitchOnProtectedAllFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private boolean isNotProtected;

    public SwitchOnProtectedAllFeature(InboxComponentModel model, boolean isNotProtected) {
        this.model = model;
        this.isNotProtected = isNotProtected;
    }

    @Override
    public void init() {
        openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        SDTableFeature sdTableFeature = new SDTableFeature(SDDto.builder().build());
        sdTableFeature.clickOnProtectedAllToggle();
        sdTableFeature.verifyProtectedAllToggleSwitchedOn(isNotProtected);
    }
}
