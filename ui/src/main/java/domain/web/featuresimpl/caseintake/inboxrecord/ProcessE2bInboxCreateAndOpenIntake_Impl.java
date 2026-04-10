package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import lombok.extern.java.Log;
import utils.TestContext;

@Log
public class ProcessE2bInboxCreateAndOpenIntake_Impl implements Feature {
    private final String inboxId;
    private boolean isAssignToSelf = true;

    public ProcessE2bInboxCreateAndOpenIntake_Impl(String inboxId) {
        this.inboxId = inboxId;
    }

    public ProcessE2bInboxCreateAndOpenIntake_Impl(String inboxId, boolean isAssignToSelf) {
        this.inboxId = inboxId;
        this.isAssignToSelf = isAssignToSelf;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        log.info("Inbox Id: " + inboxId);
        final String intakeId = UnifiedPageFactory.getWrappedInboxItemRecord()
                .processE2BInboxToGetIntake(inboxId).get(0);
        if (isAssignToSelf) {
            APIPageFactory.getAPIUpdate()
                    .changeIntakeOwner(intakeId, TestContext.getAppUser());
        }
        CaseIntakePageFactory.getWrappedGlobalHeader()
                .closeAllTabs()
                .navigateToIntakeById(intakeId);
    }
}