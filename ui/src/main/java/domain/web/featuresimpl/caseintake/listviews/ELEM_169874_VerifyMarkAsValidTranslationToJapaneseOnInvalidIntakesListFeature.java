package domain.web.featuresimpl.caseintake.listviews;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.LocalizationUtils;

public class ELEM_169874_VerifyMarkAsValidTranslationToJapaneseOnInvalidIntakesListFeature implements Feature {

    @Override
    public void init() {

    }

    @Override
    public void execute() {

        CaseIntakePageFactory.getWrappedInboxItems()
                .clickMultipleIntakeItem(1).pageHeader()
                .verifyIfMarkAsValidButtonIsDisplayed(true)
                .clickMarkAsValid();
        UnifiedPageFactory.getJustificationWarningOverlay(LocalizationUtils.translate(UIStrings.MARK_AS_VALID))
                .verifyThatJustificationWarningOverlayIsDisplayed();

    }

}
