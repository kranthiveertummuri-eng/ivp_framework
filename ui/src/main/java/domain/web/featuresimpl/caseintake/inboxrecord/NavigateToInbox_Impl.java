package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import lombok.extern.java.Log;

@Log
public class NavigateToInbox_Impl implements Feature {
    private final String inboxId;

    public NavigateToInbox_Impl(String inboxId) {
        this.inboxId = inboxId;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        log.info("Inbox Id: " + inboxId);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .navigateToInboxById(inboxId)
                .waitUntilLoaded();
    }
}