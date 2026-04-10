package domain.web.pageobjects.overlays.submissions.approvalRequired;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;


public class ApproveOverlay implements IApproveOverlay {

    private final static String APPROVAL_JUSTIFICATION = "Approval Justification", SAVE = "Save", CANCEL = "Cancel";

    private final SelenideElement parent = $$(By.xpath(".//*[@class='slds-modal__container']")).find(text(APPROVAL_JUSTIFICATION)),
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
        Selenide.sleep(10000);
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    @Override
    public IApproveOverlay addComment(String comment) {
        commentArea.setValue(comment);
        return SubmissionsPageFactory.getApproveOverlay();
    }

    @Override
    public IApproveOverlay verifyCommentIsEmpty() {
        commentArea.shouldHave(empty);
        return SubmissionsPageFactory.getApproveOverlay();
    }

    @Override
    public IApproveOverlay verifyCommentSectionVisible() {
        commentArea.shouldBe(visible, Duration.ofSeconds(30));
        return SubmissionsPageFactory.getApproveOverlay();
    }

}
