package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import org.assertj.core.api.Assertions;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$$x;
import static data.enums.caseintake.Button.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class SourceGroupCommentOverlay extends AbstractOverlay implements ISourceGroupCommentOverlay {
    private final SelenideElement parent = $$x("//h2").findBy(text("Comment to Group")).$x(".//ancestor::section[@role='dialog']"),
            commentField = parent.$$x(".//label").findBy(text("Comment")).parent().$x(".//textarea"),
            commentFieldReadOnly = parent.$x(".//p[@class='slds-text-heading_small']");

    @Override
    public ISourceGroupCommentOverlay verifySourceGroupCommentOverlayDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(parent, isDisplayed);
        return CaseIntakePageFactory.getWrappedSourceGroupCommentOverlay();
    }

    @Override
    public ISourceGroupCommentOverlay verifyCommentFieldDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(commentField, isDisplayed);
        return CaseIntakePageFactory.getWrappedSourceGroupCommentOverlay();
    }

    @Override
    public ISourceGroupCommentOverlay verifySaveBtnDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(getButtonByName(parent, SAVE), isDisplayed);
        return CaseIntakePageFactory.getWrappedSourceGroupCommentOverlay();
    }

    @Override
    public ISourceGroupCommentOverlay verifyCancelBtnDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(getButtonByName(parent, CANCEL), isDisplayed);
        return CaseIntakePageFactory.getWrappedSourceGroupCommentOverlay();
    }

    @Override
    public ISourceGroupCommentOverlay typeComment(String comment) {
        commentField.shouldBe(enabled).clear();
        commentField.sendKeys(comment);
        return CaseIntakePageFactory.getWrappedSourceGroupCommentOverlay();
    }

    @Override
    public IInboxItemRecordPage save() {
        getButtonByName(parent, SAVE).shouldBe(enabled).execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public ISourceGroupCommentOverlay verifyComment(String expectedComment) {
        Assertions.assertThat(commentField.getValue()).isEqualTo(expectedComment);
        return CaseIntakePageFactory.getWrappedSourceGroupCommentOverlay();
    }

    @Override
    public IInboxItemRecordPage cancel() {
        getButtonByName(parent, CANCEL).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public ISourceGroupCommentOverlay verifyCloseBtnDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(getButtonByName(parent, CLOSE), isDisplayed);
        return CaseIntakePageFactory.getWrappedSourceGroupCommentOverlay();
    }

    @Override
    public IInboxItemRecordPage close() {
        getButtonByName(parent, CLOSE).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public ISourceGroupCommentOverlay verifyCommentInReadOnlyMode(String expectedComment) {
        Assertions.assertThat(commentFieldReadOnly.getText()).isEqualTo(expectedComment);
        return CaseIntakePageFactory.getWrappedSourceGroupCommentOverlay();
    }
}
