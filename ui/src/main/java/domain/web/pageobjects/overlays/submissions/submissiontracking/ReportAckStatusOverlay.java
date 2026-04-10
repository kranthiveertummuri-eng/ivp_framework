package domain.web.pageobjects.overlays.submissions.submissiontracking;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.report.IReportPageBoxPreviewLayoutFrame;
import helpers.EnvironmentHelper;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$$x;


public class ReportAckStatusOverlay implements IReportAckStatusOverlay {

    private final static String PAGE_TITLE = "Report Preview";

    private final SelenideElement parent = $$x(".//h2").find(Condition.text(PAGE_TITLE)).closest(".slds-modal__container"),
            reportViewFrame = parent.$("." + EnvironmentHelper.ENV.getCSNameSpace() + "BoxAttachmentViewer").$("iframe"),
            openInNewWindow = parent.$$("button").find(exactText("Open In New Window"));

    @Override
    public IReportPageBoxPreviewLayoutFrame getReportPageBoxPreviewLayoutFrame() {
        Selenide.switchTo().frame(reportViewFrame).switchTo().frame(0);
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public IReportPageBoxPreviewLayoutFrame isReportPageBoxPreviewLayoutFrameDisplayed() {
        parent.shouldBe(Condition.visible);
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }
}