package domain.web.featuresimpl.caseintake.inboxitems;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.LocalizationUtils;
import utils.TestContext;

public class ELEM_169870_VerifyOwnerJapaneseTranslationsOnInboxListFeature extends InboxItemBaseFeature implements Feature {


    private final String inboxNumber;
    private final String inboxId;

    public ELEM_169870_VerifyOwnerJapaneseTranslationsOnInboxListFeature(String inboxNumber, String inboxId) {
        this.inboxNumber = inboxNumber;
        this.inboxId = inboxId;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedPageHeader()
                .verifyChangeOwnerButtonIsDisplayed();
        CaseIntakePageFactory.getWrappedInboxItems()
                .verifyChangeOwnerItemIsPresentInActionsMenu(inboxNumber);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .navigateToInboxById(inboxId);
        UnifiedPageFactory.getRecordPageHeader()
                .changeOwner()
                .verifyChangeOwnerPopupTitle(LocalizationUtils.translate(UIStrings.CHANGE_OWNER));

    }
}
