package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.JavaScriptFunction;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.CANCEL;
import static data.enums.caseintake.Button.SAVE;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class DeleteSourceGroupOverlay implements IDeleteSourceGroupOverlay {
    private final static String MESSAGE = "All files of this Group will be ungrouped. Do you want to continue?";
    private final SelenideElement parent = $x("//section[@role='dialog']"),
            saveButton = parent.$$x(".//button").findBy((attribute("title", SAVE.getName()))),
            cancelButton = parent.$$x(".//button").findBy((attribute("title", CANCEL.getName()))),
            overlayMessage = parent.$x(".//h1");

    @Override
    public IDeleteSourceGroupOverlay verifyPopupDisplayed() {
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getDeleteSourceGroupOverlay();
    }

    @Override
    public IDeleteSourceGroupOverlay verifyMessage() {
        overlayMessage.shouldHave(exactText(MESSAGE));
        return CaseIntakePageFactory.getDeleteSourceGroupOverlay();
    }

    @Override
    public IDeleteSourceGroupOverlay verifySaveButtonDisplayed() {
        saveButton.shouldBe(visible);
        return CaseIntakePageFactory.getDeleteSourceGroupOverlay();
    }

    @Override
    public IDeleteSourceGroupOverlay verifyCancelButtonDisplayed() {
        cancelButton.shouldBe(visible);
        return CaseIntakePageFactory.getDeleteSourceGroupOverlay();
    }

    @Override
    public IInboxItemRecordPage save() {
        saveButton.shouldBe(enabled).execute(JavaScriptFunction.jsClick());
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage cancel() {
        cancelButton.shouldBe(enabled).click();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }
}
