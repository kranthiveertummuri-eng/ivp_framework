package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.*;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class TranslationOverlay extends AbstractOverlay implements ITranslationOverlay {

    SelenideElement parent = $x("//h2[text() = 'Document Translation Request']").closest(".slds-modal__container"),
            sourceLanguageInput = parent.$x(".//input");


    @Override
    public ITranslationOverlay selectLanguage(String language) {
        sourceLanguageInput.sendKeys(language);
        Selenide.sleep(10000);
        waitForSpinnerToDisappear();
        SelenideElement listBoxOption = parent.$x(".//div[@data-name = '" + language + "']/..");
        listBoxOption.shouldBe(visible).click();
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getTranslationOverlay();
    }

    @Override
    public ITranslationOverlay verifyPopupOpen() {
        parent.shouldBe(visible);
        waitForHTML();
        return CaseIntakePageFactory.getTranslationOverlay();
    }

    @Override
    public IInboxItemRecordPage clickProceedBtn() {
        getButtonByName(parent, PROCEED).shouldBe(enabled).execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

}
