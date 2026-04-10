package domain.web.pageobjects.pages.caseprocessing.regulatoryReports;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;

import static com.codeborne.selenide.Selenide.$;


public class RegulatoryReportPage<T> implements IRegulatoryReportPage {

    private SelenideElement parent = $("section.active");

    @Override
    public IReportListPage reportList() {
        return SubmissionsPageFactory.getReportListPage();
    }

}
