package domain.web.pageobjects.overlays.submissions.approvalRequired;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;


public class RejectionOverlay implements IRejectionOverlay {

    private final static String REJECTION_JUSTIFICATION = "Rejection Justification", SAVE = "Save", CANCEL = "Cancel";

    private final SelenideElement parent = $$(By.xpath(".//*[@class='slds-modal__container']")).find(text(REJECTION_JUSTIFICATION)),
            commentArea = parent.$x(".//textarea"),
            saveButton = parent.$$x(".//button").find(exactText(SAVE)),
            cancelButton = parent.$$x(".//button").find(exactText(CANCEL));

    @Override
    public IReportSchedulerCaseList cancel() {
        cancelButton.click();
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    @Override
    public IReportSchedulerCaseList save() {
        saveButton.click();
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    @Override
    public IRejectionOverlay addComment(String comment) {
        commentArea.setValue(comment);
        return SubmissionsPageFactory.getRejectionOverlay();
    }

    @Override
    public IRejectionOverlay verifyCommentIsEmpty() {
        commentArea.shouldHave(empty);
        return SubmissionsPageFactory.getRejectionOverlay();
    }

    @Override
    public IRejectionOverlay verifyCommentSectionIsVisible() {
        commentArea.shouldBe(visible, Duration.ofSeconds(30));
        return SubmissionsPageFactory.getRejectionOverlay();
    }

}
