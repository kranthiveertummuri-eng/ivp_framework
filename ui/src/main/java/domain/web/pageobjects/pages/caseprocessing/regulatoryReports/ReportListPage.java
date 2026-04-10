package domain.web.pageobjects.pages.caseprocessing.regulatoryReports;

import com.codeborne.selenide.*;
import data.constans.UIStrings;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.components.caseSubmission.INewPicklist;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.overlays.submissions.reportscheduler.IGenerationErrorOverlay;
import domain.web.pageobjects.overlays.submissions.reportscheduler.IReportOverlay;
import domain.web.pageobjects.overlays.submissions.reportsubmission.INoSubmissionOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import helpers.EnvironmentHelper;
import org.openqa.selenium.Keys;
import utils.JavaScriptFunction;
import utils.WaitUtils;

import java.time.Duration;
import java.util.Map;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.actions;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getLightingCombobox;
import static utils.JavaScriptFunction.jsClick;


public class ReportListPage<T> implements IReportListPage {

    private SelenideElement parent, reportList, addNewButton, noSubmitButton, draftButton, helpIcon, iScheduleStatus,
            noRelatedReports, iScheduleButton, reportTypeSearchBox, reportingDestinationSearchBox, searchButton;
    private ElementsCollection rows;

    public ReportListPage() {
        this.parent = $("[title*='Report List']").closest("." + EnvironmentHelper.ENV.getCSNameSpace() + "CaseReportsDataTable");
        this.reportList = this.parent.$$("button").findBy(text("Report List"));
        this.addNewButton = this.parent.$$("button").find(Condition.exactText("New"));
        this.noSubmitButton = this.parent.$$("button").find(Condition.exactText("No Submit"));
        this.draftButton = this.parent.$$("button").find(Condition.exactText("Draft"));
        this.iScheduleButton = this.parent.$$("button").find(Condition.exactText("iSchedule"));
        this.iScheduleStatus = this.parent.$("span.slds-badge.slds-badge_lightest");
        this.helpIcon = this.parent.$$("button").find(text("Help"));
        this.noRelatedReports = this.parent.$$(".slds-text-heading_small").find(text("There are no related reports."));
        this.rows = this.parent.$$("table tbody tr");
        this.reportTypeSearchBox = this.parent.$$("label").findBy(text(UIStrings.REPORT_TYPE)).parent().$x(".//input");
        this.reportingDestinationSearchBox = this.parent.$$("label").findBy(text(UIStrings.REPORTING_DESTINATION)).parent().$x(".//input");
        this.searchButton = this.parent.$$("button").findBy(text("Search"));
    }

    @Override
    public IReportListPage expandReportList() {
        if (reportList.getAttribute("aria-expanded").equals("false")) {
            reportList.click();
        }
        return SubmissionsPageFactory.getReportListPage();//getCaseGrid(this, parent);
    }

    @Override
    public ElementsCollection getERows() {
        return rows.shouldHave(CollectionCondition.sizeGreaterThan(0));
    }

    @Override
    public ICaseGrid caseGrid() {
//        addNewButton.shouldHave(visible, Duration.ofSeconds(15));
        Selenide.sleep(5000);
        return SubmissionsPageFactory.getCaseGrid(this, parent);
    }

    @Override
    public IReportListPage verifyScheduleStatusChanged(String status) {
        iScheduleStatus.shouldHave(text(status), Duration.ofSeconds(300));
        return SubmissionsPageFactory.getReportListPage();
    }

    @Override
    public IGenerationErrorOverlay clickOnIScheduleStatus() {
        iScheduleStatus.click();
        return SubmissionsPageFactory.getNewGenerationErrorOverlay();
    }

    @Override
    public IReportListPage verifyReportsNotExists() {
        noRelatedReports.shouldHave(visible);
        return SubmissionsPageFactory.getReportListPage();
    }

    @Override
    public IReportOverlay addNewReport() {
        WaitUtils.waitForSpinnerToDisappear();
        addNewButton.shouldHave(visible).click(ClickOptions.usingJavaScript());
        Selenide.sleep(7000);
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportListPage clickNoSubmitButton() {
        noSubmitButton.click();
        return SubmissionsPageFactory.getReportListPage();
    }

    @Override
    public IReportListPage draftButton() {
        draftButton.click();
        return SubmissionsPageFactory.getReportListPage();
    }

    @Override
    public IReportListPage clickOniScheduleButton() {
        iScheduleButton.click();
        return SubmissionsPageFactory.getReportListPage();
    }

    @Override
    public IRegulatoryReportPage verifyAddNewButtonDisabled() {
        WaitUtils.waitForSpinnerToDisappear();
        addNewButton.shouldHave(disabled);
        return SubmissionsPageFactory.expeditedReportsTab();
    }

    @Override
    public IRegulatoryReportPage verifyHelpIconExists() {
        helpIcon.shouldHave(exist);
        return SubmissionsPageFactory.expeditedReportsTab();
    }

    @Override
    public INoSubmissionOverlay noSubmitButton() {
        noSubmitButton.click();
        return SubmissionsPageFactory.getNoSubmissionOverlay();
    }

    @Override
    public ICaseGrid verifyDraftButtonDisabled() {
        draftButton.shouldHave(disabled);
        return SubmissionsPageFactory.getCaseGrid(this, parent);
    }

    @Override
    public void closeRegulatoryReportsTab() {
        new GlobalHeader().closeActiveSubtabForCI();
        //closeRegulatoryReportsTab();
    }

    @Override
    public INoSubmissionOverlay getNoSubmissionOverlay() {
        return SubmissionsPageFactory.getNoSubmissionOverlay();
    }

    @Override
    public IRegulatoryReportPage verifyAlertMessage(String message) {
        $(".toastContainer .toastMessage").shouldHave(text(message));
        return SubmissionsPageFactory.expeditedReportsTab();
    }

    @Override
    public INewPicklist openReportTypeSearchBox() {
        actions().sendKeys(Keys.PAGE_UP).build().perform();
        reportTypeSearchBox.shouldBe(exist,Duration.ofSeconds(30))
                .click();
        return SubmissionsPageFactory.getPicklist(this, parent, UIStrings.REPORT_TYPE);
    }

    @Override
    public IReportListPage selectReportingDestinationFilter(String valueToSelect) {
        getLightingCombobox(parent, UIStrings.REPORTING_DESTINATION, this).selectItem(valueToSelect);
        return SubmissionsPageFactory.getReportListPage();
    }

    @Override
    public IReportListPage clickSearch() {
        searchButton
                .shouldBe(visible,Duration.ofSeconds(20))
                .click(ClickOptions.usingJavaScript());
        WaitUtils.waitForSpinnerToDisappear();
        return SubmissionsPageFactory.getReportListPage();
    }

    @Override
    public IReportListPage selectReportTypeFilter(Map items) {
        openReportTypeSearchBox().newSelectItem(items);
        SubmissionsPageFactory.getPicklist(this, parent, UIStrings.REPORT_TYPE).saveSelection();
        return SubmissionsPageFactory.getReportListPage();
    }

}
