package domain.web.featuresimpl.caseintake.e2b;

import data.enums.AppUser;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import lombok.extern.java.Log;

import java.util.Objects;

@Log
public class ProcessE2bInboxFeature implements Feature {
    private final String inboxId;
    private AppUser intakeBuUser;

    public ProcessE2bInboxFeature(String inboxId) {
        this.inboxId = inboxId;
    }

    public ProcessE2bInboxFeature(String inboxId, AppUser intakeBuUser) {
        this.inboxId = inboxId;
        this.intakeBuUser = intakeBuUser;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (Objects.nonNull(intakeBuUser)) {
            UnifiedPageFactory.getWrappedInboxItemRecord()
                    .processE2BInboxToGetIntake(inboxId, intakeBuUser).get(0);
        } else {
            UnifiedPageFactory.getWrappedInboxItemRecord()
                    .processE2BInboxToGetIntake(inboxId).get(0);
        }
    }
}