package domain.web.featuresimpl.globalheader;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import lombok.extern.java.Log;
import utils.LocalizationUtils;

@Log
public class VerifyIfSendQueryLetterIsPresentInMultifunctionalMenu_Impl implements Feature {
    private final boolean shouldBePresent;

    public VerifyIfSendQueryLetterIsPresentInMultifunctionalMenu_Impl(boolean shouldBePresent) {
        this.shouldBePresent = shouldBePresent;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndVerifyIfMenuItemExists(LocalizationUtils.translate(UIStrings.SEND_QUERY_LETTER), shouldBePresent);
    }

}