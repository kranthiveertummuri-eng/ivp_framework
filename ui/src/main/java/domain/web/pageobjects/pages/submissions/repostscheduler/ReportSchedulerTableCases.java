package domain.web.pageobjects.pages.submissions.repostscheduler;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.components.caseSubmission.IPagination;
import domain.web.pageobjects.components.caseSubmission.ISearch;
import domain.web.pageobjects.overlays.submissions.approvalRequired.IApproveOverlay;
import domain.web.pageobjects.overlays.submissions.approvalRequired.IRejectionOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import helpers.EnvironmentHelper;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.WaitUtils;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import static com.codeborne.selenide.CollectionCondition.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.casesubmission.Status.NO_SUBMISSION_REQUIRED;
import static data.enums.casesubmission.reportscheduler.DateType.AWARE_DATE;
import static data.enums.casesubmission.reportscheduler.DateType.MRD_DATE;
import static org.openqa.selenium.By.xpath;
import static org.testng.Assert.fail;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;


public class ReportSchedulerTableCases<T> implements IReportSchedulerTableCases<T> {

    private final static By EXPAND_BUTTON = xpath(".//button/div//lightning-primitive-icon");
    private final static String CASE_NUMBER_PREF = "Case Number: ";
    private final static String DATE_FORMAT_REG_EX = "\\d{2}-\\w{2}\\p{Upper}-\\d{4}";
    private T page;
    private final SelenideElement tableCasesHeader, generateButton, expandButton, collapseButton, parent1, approveButton, rejectButton,
            noSubmitButton, submitButton, manualSubmitButton, settingsButton, confirmBulkGenerate, resubmit;
    private ElementsCollection tableRows, cases, reportsName;

    public ReportSchedulerTableCases(T page, SelenideElement parent) {
        waitForHTML();
        this.page = page;
        this.parent1 = parent;
        this.tableCasesHeader = parent1.$(".slds-page-header");
        this.tableRows = parent1.$$("article ." + EnvironmentHelper.ENV.getCSNameSpace() + "CaseCardView");
        this.generateButton = $x(".//span[contains(text(), 'Generate')]").ancestor("a");
        this.expandButton = this.tableCasesHeader.$$("button").find(exactText("Expand All"));
        this.collapseButton = this.tableCasesHeader.$$("button").find(exactText("Collapse all"));
        this.approveButton = $x(".//a[@role='menuitem']//span[text()='Approve']").parent();
        this.rejectButton = $x(".//a[@role='menuitem']//span[text()='Reject']").parent();
        this.noSubmitButton = $x(".//a[@role='menuitem']//span[text()='No Submission Required']").parent();
        this.resubmit = $x(".//a[@role='menuitem']//span[text()='Resubmit']").parent();
        this.submitButton = this.tableCasesHeader.$$("button").find(exactText("Submit"));
        this.manualSubmitButton = this.tableCasesHeader.$$("button").find(exactText("Manual Submission"));
        this.cases = parent1.$$("article." + EnvironmentHelper.ENV.getCSNameSpace() + "CaseCardView h3");
        this.reportsName = parent1.$$("article tbody tr th[data-label='Name']");
        this.settingsButton = parent.$x(".//span[contains(text() ,'Settings')]").closest("button");
        this.confirmBulkGenerate= $x(".//span[contains(text(),'Bulk Reports Generation')]").closest(".slds-modal__container").$x(".//button[text()='Confirm']");
    }

    @Override
    public IReportSchedulerTableCases<T> expandAll() {
        waitForHTML();
        waitForSpinnerToDisappear();
        expandButton.scrollIntoView(false).click();
        waitForHTML();
        waitForSpinnerToDisappear();
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public Boolean isExpandAllButtonExists() {
        return expandButton.exists();
    }

    @Override
    public List<String> getReports() {
        return reportsName.texts();
    }

    @Override
    public List<String> getCases() {
        List<String> casesList = new ArrayList<>();
        cases.texts().forEach(c -> casesList.add(c.replaceAll(CASE_NUMBER_PREF, "")));
        return casesList;
    }

    private List<String> getValues() {
        return cases.shouldHave(sizeGreaterThanOrEqual(1))
                .texts()
                .stream()
                .map(t -> t.split("\n")[0].replace(CASE_NUMBER_PREF, ""))
                .collect(Collectors.toList());

    }

    private int getCaseIndex(String caseName) {
        return getValues().indexOf(caseName);
    }

    @Override
    public IReportSchedulerTableCases<T> collapseAll() {
        if (collapseButton.exists()) {
            collapseButton.scrollIntoView(false).click();
        }
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public ICaseGrid expandCollapseCaseId(String caseID) {
        waitForHTML();
        expandWithPagination(caseID);
        var row = getRow(caseID);
        row.$(EXPAND_BUTTON).shouldHave(Condition.interactable).scrollIntoView("{block: 'center'}").click();
        waitForSpinnerToDisappear();
        return SubmissionsPageFactory.getCaseGrid(this, row);
    }

    @Override
    public ICaseGrid expandCollapseCaseIdAndVersion(String caseNumber, String version) {
        WaitUtils.waitForSpinnerToDisappear();
        SelenideElement row = getRowWithVersion(caseNumber, version);
        row.click();
        return SubmissionsPageFactory.getCaseGrid(this, row);
    }

    private SelenideElement getRowWithVersion(String caseNumber, String version) {
        List<SelenideElement> el = $$("article[class*='IVPCSMCaseCardView'] button").stream()
                .filter(r -> r.text().contains(caseNumber))
                .collect(Collectors.toList());
        var row = el.stream()
                .filter(r -> r.$(".slds-text-heading_small .slds-badge").text().contains(version))
                .collect(Collectors.toList())
                .get(0)
                .closest("article");
        return row;
    }

    @Override
    public ICaseGrid getCaseGridWithVersion(String caseID, String version) {
        return SubmissionsPageFactory.getCaseGrid(this, getRowWithVersion(caseID, version));
    }

    @Override
    public ICaseGrid getCaseGrid(String caseID) {
        WaitUtils.waitForSpinnerToDisappear();
        return SubmissionsPageFactory.getCaseGrid(this, getRow(caseID));
    }

    private SelenideElement getRow(String caseID) {
        return getRows().get(getCaseIndex(caseID)).closest("article").scrollIntoView(true);
    }

    @Override
    public IReportSchedulerTableCases<T> expand(String caseId) {
        if (!isCaseGridExpanded(caseId)) {
            expandCollapseCaseId(caseId);
        }
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public boolean isCaseGridExpanded(String caseID) {
        return getRow(caseID).$(".slds-button svg").getAttribute("data-key").equals("chevrondown");
    }

    @Override
    public boolean isCaseGridExists(String caseID) {
        return getCaseIndex(caseID) != -1;
    }

    @Override
    public boolean isCaseActive(String caseNumber) {
        return !cases.findBy(text(caseNumber)).closest("button").getAttribute("class").contains("disableEvents");
    }

    @Override
    public IReportSchedulerTableCases<T> expandWithPagination(String caseID) {
        if (pagination().isPaginationSectionExists()) {
            for (int i = 0; i < pagination().getLastPageText(); i++) {
                if (!isCaseGridExists(caseID)) {
                    pagination().nextPage();
                    waitForHTML();
                } else {
                    break;
                }
            }
        }
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public ICaseGrid<IReportSchedulerTableCases> caseGrid(String caseID) {
        var row = getRow(caseID);
        return SubmissionsPageFactory.getCaseGrid(this, row);
    }

    private ElementsCollection getRows() {
        System.out.println("TALBE CASES ___");
        System.out.println(cases.size());
        System.out.println(cases);
        System.out.println("TALBE CASES END___");
        waitForHTML();
        return cases;
    }

    @Override
    public IReportSchedulerTableCases<T> waitForRowsLoaded() {
        tableRows.shouldHave(sizeGreaterThan(0));
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyAllRowsExpandCollpased(Boolean state) {
        getRows().forEach(r -> {
            r.closest("button")
                    .$("lightning-icon svg")
                    .shouldHave(attribute("data-key", state ? "chevrondown" : "chevronright"));
        });
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyExpandButtonDisplayed() {
        expandButton.shouldBe(visible);
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyCollapseButtonDisplayed() {
        collapseButton.shouldBe(visible);
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> generate() {
        settingsButton.shouldBe(visible).click();
        generateButton.click();
        Selenide.sleep(2000);
        if(confirmBulkGenerate.isDisplayed())
            confirmBulkGenerate.click();
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyGenerateDisabled() {
        generateButton.shouldBe(disabled);
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyApproveButtonDisabled() {
        settingsButton.shouldBe(visible).click();
        Assert.assertEquals(approveButton.getAttribute("aria-disabled"),"true");
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyRejectButtonDisabled() {
        settingsButton.shouldBe(visible).click();
        Assert.assertEquals(rejectButton.getAttribute("aria-disabled"),"true");
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyNoSubmitButtonDisabled() {
        settingsButton.shouldBe(visible).click();
        Assert.assertEquals(noSubmitButton.getAttribute("aria-disabled"),"true");
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifySubmitButtonDisabled() {
        submitButton.shouldBe(disabled);
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyResubmitButtonDisabled() {
        settingsButton.shouldBe(visible).click();
        Assert.assertEquals(resubmit.getAttribute("aria-disabled"),"true");
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyManualSubmitButtonDisabled() {
        manualSubmitButton.shouldBe(disabled);
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyIsTableEmpty() {
        tableRows.shouldHave(size(0));
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyRowsCount(Integer rowsCount) {
        getRows().shouldHave(sizeGreaterThanOrEqual(rowsCount));
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyRows(String caseID) {
        getRows().forEach(r ->
                r.shouldHave(text(CASE_NUMBER_PREF + caseID)));
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyRowCaseNumber(String caseID) {
        getRows().find(text(caseID));
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyColumnValues(String columnName, List<String> values) {
        getRows().forEach(r ->
                SubmissionsPageFactory.getCaseGrid(this, r.closest(".slds-section"))
                        .verifyColumnValues(columnName, values));
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyColumns() {
/*        private List<String> columnsNames = new LinkedList<>();
        List<String> expectedColumns = CPReportColumns.getValuesAsList();

        if (!expectedColumns.containsAll(columnsNames))
            fail("Not all expected columns are displayed for the report");*/

        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyCaseCardDate(LocalDate startDate) {
        DateTimeFormatter formatter = new DateTimeFormatterBuilder()
                .parseCaseInsensitive()
                .appendPattern("dd-MMM-uuuu")
                .toFormatter(Locale.US);
        getRows().forEach(r -> {
            LocalDate actualDate;
          String text =  r.closest("button").$("lightning-formatted-text").text();
          if (!text.isEmpty()) {
              actualDate = LocalDate.parse(text, formatter);
            if (actualDate.isBefore(startDate) || actualDate.isAfter(LocalDate.now())) {
                fail("Actual date: " + actualDate + " should be in range: " + startDate + " - " + LocalDate.now());
            }
          }
        });
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public String getAwareDate(String caseId) {
        return getRow(caseId).$$(".slds-badge b").find(text(AWARE_DATE.getDateType())).parent().$("lightning-formatted-text").text();
    }

    @Override
    public IReportSchedulerTableCases<T> verifyAwareDateFormat(String caseId) {
         getRow(caseId).$$(".slds-badge b").find(text(AWARE_DATE.getDateType())).parent().$("lightning-formatted-text").shouldHave(matchText(DATE_FORMAT_REG_EX));
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyMrdDateFormat(String caseId) {
         getRow(caseId).$$(".slds-badge b").find(text(MRD_DATE.getDateType())).parent().$("lightning-formatted-text").shouldHave(matchText(DATE_FORMAT_REG_EX));
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyCaseVersion(String caseId, String expectedVersionNumber) {
        String caseVersion = getRow(caseId).$$(".slds-badge b").find(text("Version")).parent().getText().split(": ")[1];
        Assert.assertTrue(caseVersion.equals(expectedVersionNumber));
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyCaseNumber(String caseId) {
        String caseNumber = getRows().find(text(caseId)).getText().split(": ")[1];
        Assert.assertTrue(caseNumber.equals(caseId));
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public LocalDate getMrdDate(String caseId) {
        return LocalDate.parse(getRow(caseId).$$(".slds-badge b").find(text(MRD_DATE.getDateType())).parent().$("lightning-formatted-text").text(), DateTimeFormatter.ofPattern("MMM d, yyyy"));
    }

    @Override
    public IReportSchedulerTableCases<T> verifyMrdDate(String caseId, String mrdDate) {
        getRow(caseId).$$(".slds-badge b").find(text(MRD_DATE.getDateType())).parent()
                .$("lightning-formatted-text").shouldHave(text(mrdDate));
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyCaseCardCountry(List<String> values) {
        getRows().forEach(r -> {
            String actualCountry = r.closest("button")
                    .$$(".slds-badge")
                    .filter(text("Country"))
                    .first()
                    .text()
                    .split(": ")[1];
            if (!values.contains(actualCountry)) {
                fail(" Actual country: " + actualCountry + " should not be contains in: " + values);
            }
        });
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IReportSchedulerTableCases<T> verifyDateValues(String columnName, LocalDate localDate) {
        getRows().forEach(r -> SubmissionsPageFactory.getCaseGrid(this, r).verifyDate(columnName, localDate));
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }

    @Override
    public IPagination<IReportSchedulerTableCases> pagination() {
        return SubmissionsPageFactory.getPagination(this, parent1);
    }

    @Override
    public ISearch<IReportSchedulerTableCases> search() {
        return SubmissionsPageFactory.getSearch(this, parent1);
    }

    @Override
    public IApproveOverlay clickApprove() {
        settingsButton.shouldBe(visible, Duration.ofSeconds(30)).click();
        approveButton.shouldBe(visible, Duration.ofSeconds(30)).click();
        return SubmissionsPageFactory.getApproveOverlay();
    }

    @Override
    public IRejectionOverlay clickReject() {
        settingsButton.shouldBe(visible,Duration.ofSeconds(30)).click();
        rejectButton.shouldBe(visible,Duration.ofSeconds(30)).click();
        return SubmissionsPageFactory.getRejectionOverlay();
    }

    @Override
    public IReportSchedulerTableCases<T> clickSettings() {
        settingsButton.click();
        return SubmissionsPageFactory.getReportSchedulerTableCases(this);
    }
}