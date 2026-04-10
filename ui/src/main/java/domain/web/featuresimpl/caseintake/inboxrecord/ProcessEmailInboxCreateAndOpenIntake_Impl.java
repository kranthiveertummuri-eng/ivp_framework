package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.TestContext;

public class ProcessEmailInboxCreateAndOpenIntake_Impl implements Feature {
    private final String inboxId;
    private final String emailAttachmentFileName;
    private boolean isAssignToSelf = true;
    private boolean isFilterIntakeWithCaseTypeNonEmpty = false;
    public ProcessEmailInboxCreateAndOpenIntake_Impl(String inboxId, String emailAttachmentFileName) {
        this.inboxId = inboxId;
        this.emailAttachmentFileName = emailAttachmentFileName;
    }

    public ProcessEmailInboxCreateAndOpenIntake_Impl(String inboxId, String emailAttachmentFileName, boolean isAssignToSelf) {
        this.isAssignToSelf = isAssignToSelf;
        this.inboxId = inboxId;
        this.emailAttachmentFileName = emailAttachmentFileName;
    }
    public ProcessEmailInboxCreateAndOpenIntake_Impl(String inboxId, String emailAttachmentFileName, boolean isAssignToSelf, boolean isFilterIntakeWithCaseTypeNonEmpty) {
        this.isAssignToSelf = isAssignToSelf;
        this.inboxId = inboxId;
        this.emailAttachmentFileName = emailAttachmentFileName;
        this.isFilterIntakeWithCaseTypeNonEmpty = isFilterIntakeWithCaseTypeNonEmpty;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        APIPageFactory.getAPIUpdate()
                .changeInboxOwner(inboxId, TestContext.getAppUser());

        UnifiedPageFactory.getWrappedGlobalHeader()
                .navigateToInboxById(inboxId);

        UnifiedPageFactory.getWrappedInboxItemRecord()
                .processDocumentsAndAcceptAllGroups(emailAttachmentFileName, isFilterIntakeWithCaseTypeNonEmpty);

        if (isAssignToSelf) {
            APIPageFactory.getAPIUpdate()
                    .changeIntakeOwner(TestContext.getIntakeId(), TestContext.getAppUser());
        }
        CaseIntakePageFactory.getWrappedGlobalHeader()
                .closeAllTabs()
                .navigateToIntakeById(TestContext.getIntakeId());
    }
}