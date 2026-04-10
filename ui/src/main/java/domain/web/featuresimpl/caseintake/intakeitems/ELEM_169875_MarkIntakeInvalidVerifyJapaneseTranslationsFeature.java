package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.LocalizationUtils;

import static utils.JavaScriptFunction.waitForHTML;

public class ELEM_169875_MarkIntakeInvalidVerifyJapaneseTranslationsFeature extends IntakeRecordBaseFeature implements Feature {


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndVerifyIfMenuItemExists(LocalizationUtils.translate(UIStrings.MARK_AS_INVALID), true);

        UnifiedPageFactory.getRecordPageHeader()
                .markRecordAsInvalid()
                .verifyThatJustificationWarningOverlayIsDisplayed()
                .clickYesButton();
        CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay()
                .verifyInvalidReasonDisplayed();
        Selenide.refresh();
        waitForHTML();


    }

}
