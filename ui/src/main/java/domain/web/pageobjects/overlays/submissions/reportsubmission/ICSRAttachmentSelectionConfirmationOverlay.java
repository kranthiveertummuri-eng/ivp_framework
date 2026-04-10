package domain.web.pageobjects.overlays.submissions.reportsubmission;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.submissions.reportscheduler.ICSRAttachmentSelectionOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import utils.WaitUtils;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$$x;
import static utils.JavaScriptFunction.waitForHTML;


public class ICSRAttachmentSelectionConfirmationOverlay implements IICSRAttachmentSelectionConfirmationOverlay {

    private final SelenideElement parent = $$x("//span[contains(text(), 'ICSR Attachment Selection Confirmation')]").find(Condition.visible).ancestor("section"),
            yesButton = parent.$$x(".//button").find(Condition.text("Yes")),
            noButton = parent.$$x(".//button").find(Condition.text("No"));

    @Override
    public IEmailSubmissionOverlay clickYesButton() {
        waitForHTML();
        yesButton.click();
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public ICSRAttachmentSelectionOverlay clickYesForSchedulerTabButton() {
        waitForHTML();
        yesButton.click();
        return SubmissionsPageFactory.getICSRAttachmentSelectionOverlay();
    }


    @Override
    public IEmailSubmissionOverlay clickNoButton() {
        waitForHTML();
        if(WaitUtils.isElementPresent(parent, Duration.ofSeconds(7))){
            noButton.shouldHave(Condition.visible).click();
        }
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }


    @Override
    public IEmailSubmissionOverlay clickNoForSchedulerTabButton() {
        waitForHTML();
        if(WaitUtils.isElementPresent(parent, Duration.ofSeconds(7))){
            noButton.shouldHave(Condition.visible).click();
        }
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay verifyEmailSubmissionPromptMessageDoesNotAppeared() {
        parent.shouldNotHave(Condition.exist);
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }
}