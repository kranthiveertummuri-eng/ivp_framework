package domain.web.pageobjects.overlays.submissions.reportscheduler;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;

import static com.codeborne.selenide.Selenide.$$x;
import static utils.JavaScriptFunction.waitForHTML;


public class BulkReportGenerationOverlay implements IBulkReportGenerationOverlay {

    private final static String  OVERLAY_TITLE = "Bulk Reports Generation";

    private final SelenideElement parent = $$x(".//header[@class='slds-modal__header']").find(Condition.text(OVERLAY_TITLE)).closest("div"),
            confirmButton = parent.$x(".//button[text()='Confirm']");

    @Override
    public IReportSchedulerCaseList confirmBulkGeneration() {
        waitForHTML();
        if (parent.exists()) {
            confirmButton.click();
        }
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }
}