package domain.web.pageobjects.pages.submissions.report;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;

import static com.codeborne.selenide.Selenide.$;


public class PageLayout implements IPageLayout {

    private final String REPORT_LAYOUT = "Report Layout";

    private SelenideElement parent = $("[title='Page Layouts']").closest(".setupcontent"), reportLayout = parent.$$(
            "table a").find(Condition.exactText(REPORT_LAYOUT));

    @Override
    public IReportLayoutPage openReportLayout() {
        reportLayout.click();
        return SubmissionsPageFactory.getReportLayoutPage();
    }
}