package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.redactformpage.recognizeformpage.IRedactFormPage;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class RedactOverlay extends AbstractOverlay implements IRedactOverlay {
    SelenideElement parent = $$x(".//h1").find(Condition.exactText("You are confirming all sensitive information is hidden")).closest(".c-modal-container"),
            save = parent.$$x(".//button").findBy(Condition.exactText("Save")),
            yes = $$x("//button").findBy(Condition.exactText("Yes")),
            cancel = parent.$$x(".//button").findBy(Condition.exactText("Cancel"));

    @Override
    public IRedactOverlay verifyWarningMessage() {
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getRedactOverlay();
    }

    @Override
    public IRedactOverlay verifySaveBtnVisible() {
        save.shouldBe(visible);
        return CaseIntakePageFactory.getRedactOverlay();
    }

    @Override
    public IRedactOverlay verifyCancelBtnVisible() {
        cancel.shouldBe(visible);
        return CaseIntakePageFactory.getRedactOverlay();
    }

    @Override
    public IInboxItemRecordPage save() {
        save.shouldBe(Condition.enabled).click();
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IRedactFormPage yes() {
        yes.shouldBe(visible).execute(jsClick());
        waitForSpinnerToDisappear();
        waitForHTML();
        return CaseIntakePageFactory.getWrappedRedactFormPage();
    }

    @Override
    public IRedactOverlay verifyRedactionCanvas() {
        Selenide.sleep(1000);
        // need to create a screenshot
        return CaseIntakePageFactory.getRedactOverlay();
    }
}
