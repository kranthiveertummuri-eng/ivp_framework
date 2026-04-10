package domain.web.pageobjects.overlays.submissions.reportscheduler;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.report.IReportPageBoxPreviewLayoutFrame;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;
import helpers.EnvironmentHelper;

import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;


public class DraftReportPreviewOverlay implements IDraftReportPreviewOverlay {

    private final static String PAGE_TITLE = "Report Preview";

    private final SelenideElement parent = $$x(".//h1").find(Condition.text(PAGE_TITLE)).closest(".modal-container"),
            closeButton = parent.$("lightning-icon.closeIcon"),
            regenerateOldReportButton = $x(".//div[@role='alert']//a"),
            reportViewFrame = parent.$("." + EnvironmentHelper.ENV.getCSNameSpace() + "BoxAttachmentViewer").$("iframe");


    @Override
    public IReportPageBoxPreviewLayoutFrame getReportPageBoxPreviewLayoutFrame() {
        waitForHTML();
//        Selenide.switchTo().frame(reportViewFrame).switchTo().frame(0);
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportSchedulerCaseList regenerateReportAfterCaseUpdates() {
        regenerateOldReportButton.click(ClickOptions.usingJavaScript());
        Selenide.sleep(45000);
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    @Override
    public IReportSchedulerCaseList closeDraftOverlay() {
        closeButton.shouldHave(Condition.visible).execute(jsClick());
        Selenide.sleep(10000);
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }

}
