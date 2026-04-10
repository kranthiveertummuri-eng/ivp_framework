package domain.web.pageobjects.overlays.submissions.reportscheduler;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;

public class GenerationErrorOverlay implements IGenerationErrorOverlay {

    private final static String PAGE_TITLE = "Error Message";
    private final static String WARNING_MESSAGE_TITLE = "Report generation resulted in Generation Error. If you want to regenerate this draft";

    private final SelenideElement parent = $$x(".//h1").filter(visible).find(exactText(PAGE_TITLE)).closest(".slds-modal__container"),
            errorCodeInput = parent.$$x(".//label").find(text("Error Code")).closest(".slds-grid").$x(".//input"),
            errorMessageInput = parent.$$x(".//label").find(text("Error Message")).closest(".slds-grid").$x(".//textarea"),
            errorIdInput = parent.$$x(".//label").find(text("Error Id")).closest(".slds-grid").$x(".//input"),
            closeButton = parent.$$(".modal-footer button").find(exactText("Close")),
            clickHereButton = parent.$$("span").find(text("warning")).parent().$x(".//a"),
            warningMessage = $$x(".//h2").find(text(WARNING_MESSAGE_TITLE));

    @Override
    public IGenerationErrorOverlay verifyErrorCodeIsEmpty() {
        errorCodeInput.shouldHave(empty);
        return SubmissionsPageFactory.getNewGenerationErrorOverlay();
    }

    @Override
    public IGenerationErrorOverlay verifyErrorCode(String errorCode) {
        errorCodeInput.shouldHave(text(errorCode));
        return SubmissionsPageFactory.getNewGenerationErrorOverlay();
    }

    @Override
    public IGenerationErrorOverlay verifyIsErrorMessageIsEmpty() {
        errorMessageInput.shouldHave(empty);
        return SubmissionsPageFactory.getNewGenerationErrorOverlay();
    }

    @Override
    public IGenerationErrorOverlay verifyErrorIdIsEmpty() {
        errorIdInput.shouldHave(empty);
        return SubmissionsPageFactory.getNewGenerationErrorOverlay();
    }

    @Override
    public IGenerationErrorOverlay verifyErrorCodeIsNotEmpty() {
        errorCodeInput.shouldHave(not(empty));
        return SubmissionsPageFactory.getNewGenerationErrorOverlay();
    }

    @Override
    public IGenerationErrorOverlay verifyIsErrorMessageIsNotEmpty() {
        errorMessageInput.shouldHave(not(empty));
        return SubmissionsPageFactory.getNewGenerationErrorOverlay();
    }

    @Override
    public IGenerationErrorOverlay verifyErrorMessage(String errorMessage) {
        errorMessageInput.shouldHave(text(errorMessage));
        return SubmissionsPageFactory.getNewGenerationErrorOverlay();
    }

    @Override
    public IGenerationErrorOverlay verifyErrorIdIsNotEmpty() {
        errorIdInput.shouldHave(not(empty));
        return SubmissionsPageFactory.getNewGenerationErrorOverlay();
    }

    @Override
    public IGenerationErrorOverlay verifyCloseButtonIsExist() {
        closeButton.shouldBe(exist);
        return SubmissionsPageFactory.getNewGenerationErrorOverlay();
    }

    @Override
    public IGenerationErrorOverlay verifyWarningMessageIsExist() {
        warningMessage.shouldBe(exist);
        return SubmissionsPageFactory.getNewGenerationErrorOverlay();
    }

    @Override
    public IReportSchedulerCaseList close() {
        closeButton.click();
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    @Override
    public IReportSchedulerCaseList regenerateReport() {
        clickHereButton.shouldHave(interactable, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    @Override
    public IGenerationErrorOverlay verifyErrorMessageNotCorrect(String errorMessage) {
        errorMessageInput.shouldNotHave(text(errorMessage));
        return SubmissionsPageFactory.getNewGenerationErrorOverlay();
    }
}
