package domain.web.pageobjects.overlays.submissions.reportscheduler;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.report.IReportPageBoxPreviewLayoutFrame;
import helpers.EnvironmentHelper;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;


public class ReportPreviewOverlay implements IReportPreviewOverlay {

    private final static String PAGE_TITLE = "Report Preview", PAGE_TITLE_E2B = "E2B Validation Report";

    private final SelenideElement parent = $$x(".//h2").find(or("test",Condition.text(PAGE_TITLE), Condition.text(PAGE_TITLE_E2B))).closest(".slds-modal__container"),
            reportViewFrame = parent.$(".box-attachment." + EnvironmentHelper.ENV.getCSNameSpace() + "BoxAttachmentViewer").$("iframe"),
            openInNewWindow = parent.$$("button").find(exactText("Open In New Window")),
            close = parent.$$("button").find(exactText("Close"));

    @Override
    public IReportPageBoxPreviewLayoutFrame isReportPageBoxPreviewLayoutFrameDisplayed() {
        Selenide.sleep(7000);
        parent.shouldHave(visible);
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame getReportPageBoxPreviewLayoutFrame() {
        openInNewWindow.shouldHave(visible);
        reportViewFrame.shouldHave(visible);
        Selenide.sleep(5000);
        Selenide.switchTo().frame(reportViewFrame);
        Selenide.sleep(5000);
        Selenide.switchTo().frame(0);
        Selenide.sleep(5000);
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame close() {
        Selenide.switchTo().defaultContent();
        close.click();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }
}
