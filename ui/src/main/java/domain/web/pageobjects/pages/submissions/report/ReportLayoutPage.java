package domain.web.pageobjects.pages.submissions.report;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;

import static com.codeborne.selenide.Selenide.$$;


public class ReportLayoutPage implements IReportLayoutPage {

    private final static String REPORT = "Report";
    private final SelenideElement parent = $$("h1").find(Condition.exactText(REPORT)).closest("section"),
            reportLayoutFrame = parent.$("iframe[title^='Edit Page Layout: Report Layout']");

    @Override
    public IReportLayoutFrame switchToReportLayoutFrame() {
        Selenide.switchTo().frame(reportLayoutFrame);
        return SubmissionsPageFactory.getReportLayoutFrame();
    }
}