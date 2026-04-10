package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.AppUser;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;

public class ChangeInboxOwnerFeature implements Feature {

    private final String inboxId;
    private final AppUser appUser;

    public ChangeInboxOwnerFeature(String inboxId, AppUser appUser) {
        this.inboxId = inboxId;
        this.appUser = appUser;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        APIPageFactory.getAPIUpdate()
                .changeInboxOwner(inboxId, appUser);
    }
}