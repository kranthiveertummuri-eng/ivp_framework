package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.JavaScriptFunction;
import utils.SeleniumUtils;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.waitForHTML;

public class IntakeCommentsOverlay extends AbstractOverlay implements IIntakeCommentsOverlay {

    SelenideElement parent = $$("h2").find(Condition.exactText("Comments")).closest(".slds-modal__container"),
            commentArea = parent.$x(".//textarea"),
            cancel = parent.$$("button").find(Condition.exactText("Cancel")),
            save = parent.$$("button").find(Condition.exactText("Save")),
            errorMessage = parent.$$x(".//*[@class='error-message']").find(Condition.exactText("Comment is required"));

    @Override
    public IIntakeCommentsOverlay fillComment(String comment) {
        commentArea.clear();
        commentArea.sendKeys(comment);
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeCommentsOverlay();
    }

    @Override
    public IIntakeCommentsOverlay verifyCancelBtnDisplayed() {
        SeleniumUtils.verifyElementDisplayed(cancel, true);
        return CaseIntakePageFactory.getWrappedIntakeCommentsOverlay();
    }

    @Override
    public IIntakeCommentsOverlay verifySaveBtnDisplayed(boolean condition) {
        SeleniumUtils.verifyElementDisplayed(save, condition);
        return CaseIntakePageFactory.getWrappedIntakeCommentsOverlay();
    }

    @Override
    public IIntakeCommentsOverlay verifyDisabledFld(String value) {
        assertEquals(commentArea.shouldBe(visible).getValue(), value, "Comment field has wrong value!");
        assertEquals(commentArea.getAttribute("disabled"), "true", "Field is not disabled");
        return CaseIntakePageFactory.getWrappedIntakeCommentsOverlay();
    }

    @Override
    public IIntakeCommentsOverlay verifyErrorMessageDisplayed() {
        SeleniumUtils.verifyElementDisplayed(errorMessage, true);
        return CaseIntakePageFactory.getWrappedIntakeCommentsOverlay();
    }

    @Override
    public IInboxItemRecordPage cancel() {
        cancel.execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage save() {
        save.execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IIntakeCommentsOverlay verifyPopupOpen() {
        SeleniumUtils.verifyElementDisplayed(parent, true);
        return CaseIntakePageFactory.getWrappedIntakeCommentsOverlay();
    }
}
