package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;

public class NavigateToInboxAndAssignToSelfFeature implements Feature {
    private final String inboxId;

    public NavigateToInboxAndAssignToSelfFeature(String inboxId) {
        this.inboxId = inboxId;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        APIPageFactory.getAPIUpdate()
                .changeInboxOwner(inboxId, TestContext.getAppUser());
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeAllTabs();
        UnifiedPageFactory.getWrappedGlobalHeader()
                .navigateToInboxById(inboxId);

    }
}