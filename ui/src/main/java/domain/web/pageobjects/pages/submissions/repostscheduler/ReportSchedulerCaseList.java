package domain.web.pageobjects.pages.submissions.repostscheduler;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseSubmission.ISearch;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import helpers.EnvironmentHelper;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static domain.web.pageobjects.pages.SubmissionsPageFactory.getReportSchedulerCaseList;
import static domain.web.pageobjects.pages.SubmissionsPageFactory.getReportSchedulerTableCases;


public class ReportSchedulerCaseList implements IReportSchedulerCaseList {
    private SelenideElement parent = $(
            "section." + EnvironmentHelper.ENV.getCSNameSpace() + "SubmissionsTabLayout");

    @Override
    public IReportSchedulerTableCases<IReportSchedulerCaseList> reportSchedulerTableCases() {
        return getReportSchedulerTableCases(getReportSchedulerCaseList(this), parent);
    }

    @Override
    public ISearch<IReportSchedulerCaseList> search() {
        return SubmissionsPageFactory.getSearch(getReportSchedulerCaseList(this), parent);
    }

    @Override
    public IReportSchedulerCaseList verifyAlertMessage(String message) {
        $(".toastContainer .toastMessage").shouldHave(text(message));
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    @Override
    public IReportSchedulerCaseList closeModalOverlay() {
        $(".slds-modal__container .slds-modal__close").shouldBe(visible).click();
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }
}