package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.caseintake.Button;
import domain.web.page_objects_unified.pages.IDocumentViewerPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import org.openqa.selenium.By;
import utils.TimeUtils;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.CANCEL;
import static data.enums.caseintake.Button.SAVE;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class ITriageOverlay implements IiTriageOverlay {
    SelenideElement parent = $x(".//section[@role= 'dialog' and .//h2]"),
            selectDropdown = parent.$x(".//select"),
            acceptJustification = parent.$x(".//label[text() = 'Acceptance Justification']/..//textarea[@name='input']"),
            rejectJustification = parent.$x(".//label[text() = 'Rejection Justification']/..//textarea[@name='input']"),
            warningMessage = parent.$x(".//div[contains(@id,'help-message')and text() = 'Complete this field.']");
    private final By yesButton = By.xpath(".//button[text()='Yes']");
    private final By actionRestrictedMessage = By.xpath(".//label[text()='" + UIStrings.ACTION_IS_RESTRICTED + "']");
    private final By closeButton = By.xpath(".//button[@title='" + Button.CLOSE.getName() + "']");

    @Override
    public IInboxItemRecordPage save() {
        getButtonByName(parent, SAVE).shouldBe(enabled).execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage cancel() {
        getButtonByName(parent, CANCEL).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IiTriageOverlay verifyCancelBtnVisible() {
        verifyElementDisplayed(getButtonByName(parent, CANCEL), true);
        return CaseIntakePageFactory.getItriageOverlay();
    }

    @Override
    public IiTriageOverlay selectReason(String reason) {
        TimeUtils.waitABit();
        selectDropdown.selectOptionContainingText(reason);
        Selenide.sleep(500);
        return this;
    }

    @Override
    public IiTriageOverlay verifyPopupOpen() {
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getItriageOverlay();
    }

    @Override
    public IiTriageOverlay acceptJustificationComment(String comment) {
        acceptJustification.shouldBe(visible).sendKeys(comment);
        return CaseIntakePageFactory.getItriageOverlay();
    }

    @Override
    public IiTriageOverlay rejectJustificationComment(String comment) {
        rejectJustification.shouldBe(visible).sendKeys(comment);
        return CaseIntakePageFactory.getItriageOverlay();
    }

    @Override
    public IiTriageOverlay verifyWarningMessage() {
        warningMessage.shouldBe(visible);
        return CaseIntakePageFactory.getItriageOverlay();
    }

    @Override
    public IiTriageOverlay clickYesButton() {
        TimeUtils.waitABit();
        parent.$(yesButton).shouldHave(Condition.enabled).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getItriageOverlay();
    }

    @Override
    public IiTriageOverlay verifyActionIsRestricted(boolean isAllowed) {
        if(isAllowed){
            parent.$(actionRestrictedMessage).shouldHave(hidden, TimeUtils.TIMEOUT_XL);
        }else {
            parent.$(actionRestrictedMessage).shouldHave(visible, TimeUtils.TIMEOUT_XL);
        }
        return UnifiedPageFactory.getItriageOverlay();
    }

    @Override
    public IDocumentViewerPage closeDialog() {
        parent.$(closeButton).shouldHave(Condition.enabled).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getDocumentViewerPage();
    }
}