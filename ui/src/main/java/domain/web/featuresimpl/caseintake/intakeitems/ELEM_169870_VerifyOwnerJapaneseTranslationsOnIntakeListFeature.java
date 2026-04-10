package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.InboxItemBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.LocalizationUtils;

public class ELEM_169870_VerifyOwnerJapaneseTranslationsOnIntakeListFeature extends InboxItemBaseFeature implements Feature {


    private final String intakeNumber;
    private final String intakeId;

    public ELEM_169870_VerifyOwnerJapaneseTranslationsOnIntakeListFeature(String intakeNumber, String intakeId) {
        this.intakeNumber = intakeNumber;
        this.intakeId = intakeId;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedPageHeader()
                .verifyChangeOwnerButtonIsDisplayed();
        CaseIntakePageFactory.getWrappedInboxItems()
                .verifyChangeOwnerItemIsPresentInActionsMenu(intakeNumber);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .navigateToIntakeById(intakeId);
        UnifiedPageFactory.getRecordPageHeader()
                .changeOwner()
                .verifyChangeOwnerPopupTitle(LocalizationUtils.translate(UIStrings.CHANGE_OWNER));

    }
}
