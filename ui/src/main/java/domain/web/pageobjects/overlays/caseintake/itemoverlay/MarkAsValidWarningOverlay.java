package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.JavaScriptFunction;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$$;
import static data.enums.caseintake.Button.NO;
import static data.enums.caseintake.Button.YES;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class MarkAsValidWarningOverlay extends AbstractOverlay implements IMarkAsValidWarningOverlay {

    private final SelenideElement parent = $$("h2").find(Condition.or("parent", Condition.exactText("Warning"), Condition.exactText("Mark as Valid")))
            .$x(".//ancestor::div[contains(@class, 'slds-modal__container')]"),
            okBtn = parent.$$("button").find(exactText("OK")),
            crossBtn = parent.$$("button").find(exactText("Close"));
    private final SelenideElement warningMessage = parent.$x(".//div");

    @Override
    public IMarkAsValidWarningOverlay clickNoButton() {
        getButtonByName(parent, NO).execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedMarkAsValidWarningOverlay();
    }
    @Override
    public IMarkAsValidWarningOverlay clickYesButton() {
        getButtonByName(parent, YES).execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedMarkAsValidWarningOverlay();
    }
    @Override
    public IMarkAsValidWarningOverlay verifyPopupOpen(boolean isDisplayed) {
        waitForHTML();
        verifyElementDisplayed(parent, isDisplayed);
        return CaseIntakePageFactory.getWrappedMarkAsValidWarningOverlay();
    }

    @Override
    public IMarkAsValidWarningOverlay verifyWarningMessage(String expectedText) {
        warningMessage.shouldHave(Condition.text(expectedText));
        return CaseIntakePageFactory.getWrappedMarkAsValidWarningOverlay();
    }

    @Override
    public IMarkAsValidWarningOverlay crossButton() {
        crossBtn.execute(jsClick());
        return CaseIntakePageFactory.getWrappedMarkAsValidWarningOverlay();
    }
    @Override
    public IMarkAsValidWarningOverlay okButton() {
        if(okBtn.isDisplayed()){
            okBtn.execute(jsClick());
        }
        return CaseIntakePageFactory.getWrappedMarkAsValidWarningOverlay();
    }
}