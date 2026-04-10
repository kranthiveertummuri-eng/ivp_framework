package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.JavaScriptFunction;
import utils.SeleniumUtils;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.NO;
import static data.enums.caseintake.Button.YES;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class AddToAllGroupsOverlay extends AbstractOverlay implements IAddToAllGroupsOverlay {

    private final SelenideElement parent = $x("//section[@role='dialog']"),
            yesButton = parent.$$x(".//button").findBy((attribute("title", YES.getName()))),
            noButton = parent.$$x(".//button").findBy((attribute("title", NO.getName()))),
            overlayMessage = parent.$x(".//h1");


    @Override
    public IAddToAllGroupsOverlay verifyPopupDisplayed() {
        SeleniumUtils.verifyElementDisplayed(parent, true);
        return CaseIntakePageFactory.getWrappedAddToAllGroupsOverlay();
    }

    @Override
    public IAddToAllGroupsOverlay verifyMessage(String message) {
        overlayMessage.shouldHave(text(message));
        return this;
    }

    @Override
    public IAddToAllGroupsOverlay verifyYesButtonDisplayed() {
        SeleniumUtils.verifyElementDisplayed(yesButton, true);
        return this;
    }

    @Override
    public IAddToAllGroupsOverlay verifyNoButtonDisplayed() {
        SeleniumUtils.verifyElementDisplayed(noButton, true);
        return CaseIntakePageFactory.getWrappedAddToAllGroupsOverlay();
    }

    @Override
    public IAddToAllGroupsOverlay yes() {
        yesButton.shouldBe(enabled).execute(JavaScriptFunction.jsClick());
        waitForSpinnerToDisappear();
        return this;
    }

    @Override
    public IInboxItemRecordPage no() {
        noButton.shouldBe(enabled).click();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }
}
