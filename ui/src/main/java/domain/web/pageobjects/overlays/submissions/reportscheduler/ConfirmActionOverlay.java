package domain.web.pageobjects.overlays.submissions.reportscheduler;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;

import static com.codeborne.selenide.Selenide.$$x;
import static utils.JavaScriptFunction.waitForHTML;


public class ConfirmActionOverlay implements IConfirmActionOverlay {

    private final SelenideElement parent = $$x(".//header[@class='slds-modal__header']").find(Condition.text("Confirm Action")).closest("div"),
            yesButton = parent.$x(".//button[text()='Yes']");

    @Override
    public IReportSchedulerCaseList completeRecordDelete() {
        waitForHTML();
        if (parent.exists()) {
            System.out.println("Executing Yes button click in unwanted popup..");
            yesButton.click();
        }
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }
}