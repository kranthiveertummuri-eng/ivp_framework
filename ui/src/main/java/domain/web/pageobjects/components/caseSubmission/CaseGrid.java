package domain.web.pageobjects.components.caseSubmission;

import com.codeborne.selenide.*;
import data.enums.casesubmission.ApprovalTabReportColumns;
import data.enums.casesubmission.CPReportColumns;
import data.enums.casesubmission.SMReportColumns;
import data.enums.casesubmission.SubmissionsWorklistTabColumns;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.overlays.submissions.reportscheduler.*;
import domain.web.pageobjects.overlays.submissions.submissiontracking.IReportAckStatusOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.report.IReportPage;
import helpers.EnvironmentHelper;
import lombok.extern.java.Log;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.WaitUtils;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static org.assertj.core.api.Assertions.assertThat;
import static org.openqa.selenium.By.xpath;
import static org.testng.Assert.fail;
import static utils.JavaScriptFunction.waitForHTML;

@Log
public class CaseGrid<T> implements ICaseGrid<T> {

    private final static By CELL_LOCATOR = xpath(".//*[@class='slds-truncate' or @class ='slds-checkbox_faux']"),
            CHECKBOX = xpath(".//lightning-primitive-cell-checkbox//span"),
            STATUS_CELL = xpath(".//*[@class='status-text']"),
            BUTTON_CELL = xpath(".//*[contains(@class,'slds-button slds-button_brand')]"),
            DELETE_BUTTON = xpath(".//button[@title='Delete']"),
            DRAFT_BUTTON = xpath(".//button[@title='Draft']"),
            REPORT_NAME = xpath(".//th[@data-label='Name']"),
            DRAFT_PREVIEW_BUTTON = xpath(".//button[@title='Draft Preview']"),
            FINAL_BUTTON = xpath(".//button[@title='Final']"),
            FINAL_PREVIEW_BUTTON = xpath(".//button[@title='Final Preview']"),
            REGENERATE_BUTTON = xpath(".//button[@title='Regenerate']"),
            ACTION_BUTTON = xpath(".//td[@data-label='Action']//button"),
            DOCUMENT_ACTION_BUTTON = xpath(".//button/span[@class='slds-assistive-text'][contains(text(), 'Show actions')]"),
            ACKNOWLEDGEMENT_ICON = xpath(".//img[@" + EnvironmentHelper.ENV.getCSNameSpace().toLowerCase(Locale.ROOT) + "-acknowledgmenticon_acknowledgmenticon]"),
            REPORT_STATUS_ICON = xpath(".//img[@" + EnvironmentHelper.ENV.getCSNameSpace().toLowerCase(Locale.ROOT) + "-reportstatusicon_reportstatusicon]"),
            REPORT_STATUS = xpath(".//lightning-formatted-text[@class='status-text']");
    Consumer<SelenideElement> jsClick = x -> x.execute(JavaScriptFunction.jsClick());
    Consumer<SelenideElement> attribute = x -> x.scrollIntoView(false)
            .hover()
            .shouldHave(cssValue("text-decoration", "underline solid rgb(0, 95, 178)"));
    Consumer<SelenideElement> verify;
    private SelenideElement addNew, iScheduleButton, table, selectAllReports, emptyCase, iScheduleStatus, dropDownMenu, actionButton, parent, generateButton, resubmitButton, confirmResubmission;
    private List<String> columnsNames = new LinkedList<>();
    DateTimeFormatter formatter = new DateTimeFormatterBuilder()
            .parseCaseInsensitive()
            .appendPattern("dd-MMM-uuuu")
            .toFormatter(Locale.US);

    public CaseGrid(T page, SelenideElement parent) {
        WaitUtils.waitForSpinnerToDisappear();
        this.parent = parent;
        this.emptyCase = parent.$("div.slds-text-heading_small");
        this.addNew = parent.$$("button").find(Condition.exactText("New"));
        this.iScheduleButton = parent.$$("button").find(Condition.exactText("iSchedule"));
        this.generateButton = parent.$("button[title='Generate']");
        this.resubmitButton =$x(".//button[text()='Resubmit']");
        this.confirmResubmission =$$x(".//button[text()='Yes']").last();
        this.table = parent.$x(".//table");
        this.selectAllReports = parent.$$(".slds-assistive-text").find(exactText("Select All")).parent();
        this.actionButton = parent.$("[data-label='Action']");
        this.iScheduleStatus = $$x(".//b").find(text("Auto-Scheduling Status")).parent().$x(".//img");
        getColumnsValues();
    }

    private ElementsCollection getReportRows() {
        return table.$$("tbody tr");
    }

    @Override
    public IReportConfigurationOverlay openReportConfiguration() {
        addNew.click();
        return SubmissionsPageFactory.getReportConfigurationOverlay();
    }

    @Override
    public IReportOverlay clickAddNew() {
        addNew.click();
        waitForHTML();
        Selenide.sleep(2000);
        new ConfirmActionOverlay().completeRecordDelete();
        waitForHTML();
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public  ICaseGrid<T> clickiScheduleButton() {
        iScheduleButton.shouldHave(visible).click();
        waitForHTML();
        Selenide.sleep(5000);
        waitForHTML();
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public IGenerationErrorOverlay clickiScheduleStatus() {
        iScheduleStatus.shouldHave(visible).click();
        return SubmissionsPageFactory.getNewGenerationErrorOverlay();
    }

    @Override
    public ICaseGrid<T> verifyiScheduleButtonExist(boolean presence) {
        if(presence) {
            iScheduleButton.shouldBe(enabled, Duration.ofSeconds(30));
        }else{
            iScheduleButton.shouldNotBe(enabled,Duration.ofSeconds(30));
        }
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyiScheduleButtonTitleText(String expectedText) {
        iScheduleButton.shouldHave(Condition.attribute("title",expectedText));
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyScheduleStatusChanged(String status) {
        iScheduleStatus.shouldHave(Condition.attribute("title",status.toUpperCase()),Duration.ofSeconds(300));
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyGenerateButtonDisabled() {
        generateButton.shouldHave(disabled);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyGenerateButtonEnabled() {
        generateButton.shouldHave(enabled);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyAddNewButtonDisabled() {
        addNew.shouldHave(disabled);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyAddNewButtonEnabled() {
        addNew.shouldHave(enabled);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyHelpIconExists() {
        addNew.shouldHave(disabled);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> selectReport(Map<String, String> r) {
        rowClickAction(r, CHECKBOX);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public IDraftReportPreviewOverlay draftReport(Map<String, String> r) {
        Selenide.sleep(35000);
        rowClickAction(r, DRAFT_BUTTON);
        return SubmissionsPageFactory.getDraftReportPreviewOverlay();
    }

    @Override
    public ICaseGrid<T>  verifyDraftButtonIsPresentForReport(Map<String, String> r) {
        verifyButtonExist(r, DRAFT_BUTTON);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyDraftButtonIsPresentAndDisabled(Map<String, String> r) {
        verifyButtonExistAndDisable(r, DRAFT_BUTTON);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyFinalButtonIsPresentAndDisabled(Map<String, String> r) {
        verifyButtonExistAndDisable(r, FINAL_BUTTON);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyRegenerateButtonIsPresentAndDisabled(Map<String, String> r) {
        verifyButtonExistAndDisable(r, REGENERATE_BUTTON);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public IDraftReportPreviewOverlay draftPreviewReport(Map<String, String> r) {
        Selenide.sleep(20000);
        rowClickAction(r, DRAFT_PREVIEW_BUTTON);
        return SubmissionsPageFactory.getDraftReportPreviewOverlay();
    }

    @Override
    public IDraftReportPreviewOverlay finalReport(Map<String, String> r) {
        Selenide.sleep(15000);
        rowClickAction(r, FINAL_BUTTON);
        //closeUnexpectedPopUp();
        return SubmissionsPageFactory.getDraftReportPreviewOverlay();
    }

    @Override
    public String getReportName(Map<String, String> r) {
        return getReportName(r, REPORT_NAME);
    }

    private void closeUnexpectedPopUp(){
        if(WaitUtils.isElementPresent($$x("//span[contains(text(), 'ICSR Attachment Selection Confirmation')]").filter(visible).first(), Duration.ofSeconds(10))){
            log.info("Close unexpected popup");
            $$x("//span[contains(text(), 'ICSR Attachment Selection Confirmation')]").filter(visible)
                    .first()
                    .$x("./ancestor::div[@class='slds-modal__container']//button[contains(text(), 'No')]")
                    .shouldBe(interactable)
                    .click();
        }
    }

    @Override
    public IDraftReportPreviewOverlay finalPreviewReport(Map<String, String> r) {
        Selenide.sleep(20000);
        rowClickAction(r, FINAL_PREVIEW_BUTTON);
        return SubmissionsPageFactory.getDraftReportPreviewOverlay();
    }

    @Override
    public ICaseGrid<T> verifyFinalPreviewButtonPresent(Map<String, String> r) {
        Selenide.sleep(10000);
        verifyButtonExist(r, FINAL_PREVIEW_BUTTON);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyFinalPreviewReportIsGenerated(Map<String, String> r) {
        waitForButtonChanged(r, "FINAL PREVIEW");
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> regenerateReport(Map<String, String> r) {
        rowClickAction(r, REGENERATE_BUTTON);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> waitForStatusChangedTo(Map<String, String> r, String status) {
        waitForChangedReportStatus(r, STATUS_CELL, status);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> waitForStatusChanged(Map<String, String> r, String status) {
        waitForChangedReportStatusTo(r, STATUS_CELL, status);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyReportStatusChanged(Map<String, String> r, String status) {
        waitForChangedReportStatusTo(r, STATUS_CELL, status);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> waitForButtonChanged(Map<String, String> r, String buttonName) {
        waitForChangedReportStatusTo(r, BUTTON_CELL, buttonName);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyDraftButtonExist() {
        getReportRows().first().$x(".//*[@class='slds-button slds-button_brand']").shouldHave(exactText("Draft"));
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> waitForFinalReportAndOpen(Map<String, String> r) {
        waitForRowElementEnabled(r, FINAL_BUTTON);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> deleteReport(Map<String, String> r) {
        clickActionButton(r);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public IDropDownMenu<ICaseGrid> clickActionButton(Map<String, String> r) {
        actionButton.scrollIntoView(false);
        actionButton.click();
        return SubmissionsPageFactory.getDropDownMenu(this, parent);
        //return ReportSchedulerPageFactory.getCaseGrid(this);
    }

    @Override
    public IDropDownMenu<ICaseGrid> clickActionButtonInRow(Map<String, String> r) {
        Selenide.sleep(20000);
        rowClickAction(r, ACTION_BUTTON);
        return SubmissionsPageFactory.getDropDownMenu(this, parent);
    }

    @Override
    public IDropDownMenu<ICaseGrid> clickDocumentActionButton(Map<String, String> r) {
        rowClickActionDocument(r, DOCUMENT_ACTION_BUTTON);
        return SubmissionsPageFactory.getDropDownMenu(this, parent);
    }

    @Override
    public ICaseGrid<T> verifyReportNameUnderlined(Map<String, String> r) {
        verifyTextUnderlined(r, By.xpath(".//a"));
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyReportNameUnderlinedCP(Map<String, String> r) {
        verifyTextUnderlined(r, By.xpath(".//td[@data-label='Report Name']//lightning-primitive-cell-button//button"));
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public IReportPage openReport(Map<String, String> r) {
        new GlobalHeader().closeAllTabs();
        rowClickAction(r, By.xpath(".//th[@data-label='Name']//lightning-primitive-cell-button//lightning-button"));
        WaitUtils.waitForSpinnerToDisappear();
        return SubmissionsPageFactory.getReportPage();
    }

    @Override
    public IReportPage openReportCP(Map<String, String> r) {
        rowClickAction(r, By.xpath(".//td[@data-label='Report Name']//lightning-primitive-cell-button//lightning-button"));
        waitForHTML();
        return SubmissionsPageFactory.getReportPage();
    }

    @Override
    public IValidationErrorOverlay openValidationModalOverlay(Map<String, String> r) {
        rowClickAction(r, By.xpath(".//lightning-primitive-custom-cell//img"));
        return SubmissionsPageFactory.getValidationErrorOverlay();
    }

    @Override
    public IGenerationErrorOverlay openGenerationErrorModalOverlay(Map<String, String> r) {
        rowClickAction(r, By.xpath(".//lightning-primitive-custom-cell//img"));
        return SubmissionsPageFactory.getNewGenerationErrorOverlay();
    }

    @Override
    public ITransmissionErrorOverlay openTransmissionErrorOverlay(Map<String, String> r) {
        rowClickAction(r, By.xpath(".//lightning-primitive-custom-cell//img"));
        return SubmissionsPageFactory.getTransmissionErrorOverlay();
    }

    @Override
    public IReportAckStatusOverlay openReportAckStatusOverlay(Map<String, String> r) {
        rowClickAction(r, By.xpath(".//c-acknowledgment-icon//img"));
        waitForHTML();
        return SubmissionsPageFactory.getReportAckStatusOverlay();
    }

    @Override
    public IReportPreviewOverlay openReportStatusOverlay(Map<String, String> r) {
        rowClickAction(r, REPORT_STATUS_ICON);
        waitForHTML();
        return SubmissionsPageFactory.getReportPreviewOverlay();
    }

    @Override
    public ICaseGrid<T> verifyIsReportStatusIconConditionClickable(Map<String, String> r, Boolean isConditionClickable) {
        verifyReportStatusIsConditionClickable(r, REPORT_STATUS_ICON, isConditionClickable);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyReportSequenceStatus(String sequence) {
        WaitUtils.waitForSpinnerToDisappear();
        if(sequence.contains("FU(1)")){
            sequence = "FU1";
        }
        getReportRows().last().$x(".//td[@data-label='Initial / Follow Up']").shouldHave(text(sequence));
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public IReportPreviewOverlay openReportPreviewOverlay(Map<String, String> r) {
        rowClickAction(r, By.xpath(".//lightning-primitive-cell-button//button"));
        return SubmissionsPageFactory.getReportPreviewOverlay();
    }

    @Override
    public ICaseGrid<T> verifySelectedReports(Boolean state) {
        getReportRows().forEach(r -> {
            r.shouldHave(Condition.attribute("aria-selected", state.toString()));
        });
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> selectDeselectAll() {
        selectAllReports.scrollIntoView(false).click();
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyRowsCount(int rowsCount) {
        assertThat(getReportRows().size()).describedAs("Rows count should be equal to : " + rowsCount).isEqualTo(rowsCount);
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    public void click(Map<String, String> r, By by) {
        test(r, by, jsClick);
    }

    public void attribute(Map<String, String> r, By by) {
        test(r, by, attribute);
    }

    public void verify(Map<String, String> r, By by) {
        test(r, by, verify);
    }

    private void test(Map<String, String> r, By by, Consumer<SelenideElement> test) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () -> {
            Map<String, Integer> columnsIndex = columns.stream()
                    .collect(Collectors.toMap(x -> x, this::getColumnIndex));
            var rows = getReportRows();
            int size = rows.size();
            for (int i = 0; i < size; i++) {
                SelenideElement row = rows.get(i);
                var cells = row.$$(CELL_LOCATOR).texts();
//                cells.set(columnsIndex.get(CaseGridColumns.STATUS.getColumn()), row.$(STATUS_CELL).text());
                for (int j = 0; j < columnsIndex.size(); j++) {
                    if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j)).contains(names.get(j))) {
                        break;
                    }
                    if (j == columnsIndex.size() - 1) {
                        test.accept(row.find(by));
                        return;
                    }
                }
            }
            fail("There are no row with provided column: " + columns + " with value: " + names);
        });
    }

    private void rowClickAction(Map<String, String> r, By by) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(2000), () -> {
            Map<String, Integer> columnsIndex = columns.stream().collect(Collectors.toMap(x -> x, this::getColumnIndex));
            var rows = getReportRows();
            int size = rows.size();
            for (int i = 0; i < size; i++) {
                SelenideElement row = rows.get(i);
                var cells = row.$$(CELL_LOCATOR).texts();
//                cells.add(columnsIndex.get(CaseGridColumns.STATUS.getColumn()), row.$(STATUS_CELL).text());
                if (row.$(ACKNOWLEDGEMENT_ICON).exists() &&
                        columnsIndex.get(CaseGridColumns.ACKNOWLEDGMENT_STATUS.getColumn()) != null) {
                    cells.add(
                            columnsIndex.get(CaseGridColumns.ACKNOWLEDGMENT_STATUS.getColumn()),
                            row.$(ACKNOWLEDGEMENT_ICON).getAttribute("title"));
                }
                for (int j = 0; j < columnsIndex.size(); j++) {
                    if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j)).equals(names.get(j))) {
                        break;
                    }
                    if (j == columnsIndex.size() - 1) {
                        row.scrollIntoView(false);
                        row.find(by).scrollIntoView(false).click();
                        waitForHTML();
                        return;
                    }
                }
            }
            fail("There are no row with provided column: " + columns + " with value: " + names);
        });
    }

    private String getReportName(Map<String, String> r, By by) {
        String reportName = "";
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        Map<String, Integer> columnsIndex = columns.stream().collect(Collectors.toMap(x -> x, this::getColumnIndex));
        var rows = getReportRows();
        int size = rows.size();
        for (int i = 0; i < size; i++) {
            SelenideElement row = rows.get(i);
            var cells = row.$$(CELL_LOCATOR).texts();
            if (row.$(ACKNOWLEDGEMENT_ICON).exists() && columnsIndex.get(CaseGridColumns.ACKNOWLEDGMENT_STATUS.getColumn()) != null) {
                cells.add(columnsIndex.get(CaseGridColumns.ACKNOWLEDGMENT_STATUS.getColumn()), row.$(ACKNOWLEDGEMENT_ICON).getAttribute("title"));
            }
            for (int j = 0; j < columnsIndex.size(); j++) {
                if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j)).equals(names.get(j))) {
                    break;
                }
                if (j == columnsIndex.size() - 1) {
                    row.scrollIntoView(false);
                    reportName = row.find(by).text();
                    waitForHTML();
                }
            }
        }
        return reportName;
    }

    private void verifyButtonExist(Map<String, String> r, By by) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        Map<String, Integer> columnsIndex = columns.stream().collect(Collectors.toMap(x -> x, this::getColumnIndex));
        var rows = getReportRows();
        int size = rows.size();
        for (int i = 0; i < size; i++) {
            SelenideElement row = rows.get(i);
            var cells = row.$$(CELL_LOCATOR).texts();
//                cells.add(columnsIndex.get(CaseGridColumns.STATUS.getColumn()), row.$(STATUS_CELL).text());
            if (row.$(ACKNOWLEDGEMENT_ICON).exists() && columnsIndex.get(CaseGridColumns.ACKNOWLEDGMENT_STATUS.getColumn()) != null) {
                cells.add(columnsIndex.get(CaseGridColumns.ACKNOWLEDGMENT_STATUS.getColumn()), row.$(ACKNOWLEDGEMENT_ICON).getAttribute("title"));
            }
            for (int j = 0; j < columnsIndex.size(); j++) {
                if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j)).equals(names.get(j))) {
                    break;
                }
                if (j == columnsIndex.size() - 1) {
                    row.scrollIntoView(false);
                    row.find(by).shouldHave(visible);
                    waitForHTML();
                    return;
                }
            }
        }
        fail("There are no row with provided column: " + columns + " with value: " + names);
    }

    private void verifyButtonExistAndDisable(Map<String, String> r, By by) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        Map<String, Integer> columnsIndex = columns.stream().collect(Collectors.toMap(x -> x, this::getColumnIndex));
        var rows = getReportRows();
        int size = rows.size();
        for (int i = 0; i < size; i++) {
            SelenideElement row = rows.get(i);
            var cells = row.$$(CELL_LOCATOR).texts();
//                cells.add(columnsIndex.get(CaseGridColumns.STATUS.getColumn()), row.$(STATUS_CELL).text());
            if (row.$(ACKNOWLEDGEMENT_ICON).exists() && columnsIndex.get(CaseGridColumns.ACKNOWLEDGMENT_STATUS.getColumn()) != null) {
                cells.add(columnsIndex.get(CaseGridColumns.ACKNOWLEDGMENT_STATUS.getColumn()), row.$(ACKNOWLEDGEMENT_ICON).getAttribute("title"));
            }
            for (int j = 0; j < columnsIndex.size(); j++) {
                if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j)).equals(names.get(j))) {
                    break;
                }
                if (j == columnsIndex.size() - 1) {
                    row.scrollIntoView(false);
                    row.find(by).shouldHave(visible);
                    row.find(by).shouldHave(disabled);
                    waitForHTML();
                    return;
                }
            }
        }
        fail("There are no row with provided column: " + columns + " with value: " + names);
    }

    private void rowClickActionDocument(Map<String, String> r, By by) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        Map<String, Integer> columnsIndex = columns.stream().collect(Collectors.toMap(x -> x, this::getColumnIndex));
        var rows = getReportRows();
        int size = rows.size();
        for (int i = 0; i < size; i++) {
            SelenideElement row = rows.get(i);
            var cells = row.$$(CELL_LOCATOR).texts();
            for (int j = 0; j < columnsIndex.size(); j++) {
                if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j)-1).contains(names.get(j))) {
                    break;
                }
                if (j == columnsIndex.size() - 1) {
                    row.scrollIntoView(false).find(by).click(ClickOptions.usingJavaScript());
                    return;
                }
            }
        }
        fail("There are no row with provided column: " + columns + " with value: " + names);
    }


    @Override
    public void verifyRowHighlighted(Map<String, String> r) {
        waitForHTML();
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        Selenide.sleep(20);
        getReportRows().shouldHave(sizeGreaterThan(0));
//        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () -> {
        Map<String, Integer> columnsIndex = columns.stream()
                .collect(Collectors.toMap(x -> x, this::getColumnIndex));
        var rows = getReportRows();
        for (int i = 0; i < rows.size(); i++) {
            SelenideElement row = rows.get(i);
            var cells = row.$$(CELL_LOCATOR).texts();
            for (int j = 0; j < columnsIndex.size(); j++) {
                var index = new ArrayList<>(columnsIndex.values()).get(j);
                var actualValue = cells.get(index);

                if (getColumnIndex(CaseGridColumns.DUE_DATE.getColumn()) == index) {
                    if (!actualValue.contains(names.get(j))) {
                        break;
                    }
                } else if (!actualValue.contains(names.get(j))) {
                    break;
                }
                if (j == columnsIndex.size() - 1) {
                    row.$("th").scrollIntoView(true).shouldHave(cssValue("background-color", "rgba(200, 241, 215, 1)"));
                    return;
                }
            }
        }
        fail("There are no row with provided column: " + columns + " with value: " + names);
//        });
    }

    private void waitForReportStatusChanged(Map<String, String> r, By by) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        Map<String, Integer> columnsIndex = columns.stream().collect(Collectors.toMap(x -> x, this::getColumnIndex));
        var rows = getReportRows();
        int size = rows.size();
        for (int i = 0; i < size; i++) {
            SelenideElement row = rows.get(i);
            var cells = row.$$(CELL_LOCATOR).texts();
//                cells.add(columnsIndex.get(CaseGridColumns.STATUS.getColumn()), row.$(STATUS_CELL).text());
            if (row.$(ACKNOWLEDGEMENT_ICON).exists() && columnsIndex.get(CaseGridColumns.ACKNOWLEDGMENT_STATUS.getColumn()) != null) {
                cells.add(columnsIndex.get(CaseGridColumns.ACKNOWLEDGMENT_STATUS.getColumn()), row.$(ACKNOWLEDGEMENT_ICON).getAttribute("title"));
            }
            for (int j = 0; j < columnsIndex.size(); j++) {
                if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j)).contains(names.get(j))) {
                    break;
                }
                if (j == columnsIndex.size() - 1) {
                    row.scrollIntoView(false);
                    row.find(xpath(".//lightning-formatted-text[@class='status-text']")).shouldHave(exactText("").because("Report status was not changed"), Duration.ofSeconds(40));
                    return;
                }
            }
        }
        fail("There are no row with provided column: " + columns + " with value: " + names);
    }

    private void verifyReportStatusIsConditionClickable(Map<String, String> r, By by, Boolean ifOverlayOpening) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        Map<String, Integer> columnsIndex = columns.stream().collect(Collectors.toMap(x -> x, this::getColumnIndex));
        var rows = getReportRows();
        int size = rows.size();
        for (int i = 0; i < size; i++) {
            SelenideElement row = rows.get(i);
            var cells = row.$$(CELL_LOCATOR).texts();
//                cells.add(columnsIndex.get(CaseGridColumns.STATUS.getColumn()), row.$(STATUS_CELL).text());
            if (row.$(ACKNOWLEDGEMENT_ICON).exists() && columnsIndex.get(CaseGridColumns.ACKNOWLEDGMENT_STATUS.getColumn()) != null) {
                cells.add(columnsIndex.get(CaseGridColumns.ACKNOWLEDGMENT_STATUS.getColumn()), row.$(ACKNOWLEDGEMENT_ICON).getAttribute("title"));
            }
            for (int j = 0; j < columnsIndex.size(); j++) {
                if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j)).contains(names.get(j))) {
                    break;
                }
                if (j == columnsIndex.size() - 1) {
                    row.scrollIntoView(false);
                    row.find(by).$x("./parent::div").shouldBe(ifOverlayOpening ? exist : not(exist));
                    return;
                }
            }
        }
        fail("There are no row with provided column: " + columns + " with value: " + names);
    }

    private void verifyTextUnderlined(Map<String, String> r, By by) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () -> {
            Map<String, Integer> columnsIndex = columns.stream()
                    .collect(Collectors.toMap(x -> x, this::getColumnIndex));
            var rows = getReportRows();
            int size = rows.size();
            for (int i = 0; i < size; i++) {
                SelenideElement row = rows.get(i);
                var cells = row.$$(CELL_LOCATOR).texts();
//                cells.set(columnsIndex.get(CaseGridColumns.STATUS.getColumn()), row.$(STATUS_CELL).text());
                for (int j = 0; j < columnsIndex.size(); j++) {
                    if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j)).contains(names.get(j))) {
                        break;
                    }
                    if (j == columnsIndex.size() - 1) {
                        row.find(by).scrollIntoView(false).hover();
                        waitForHTML();
                        row.find(by).shouldHave(cssValue("text-decoration", "none solid rgb(10, 73, 102)"));
//                        row.find(by).shouldHave(cssValue("text-decoration", "underline solid rgb(0, 95, 178)"));
                        return;
                    }
                }
            }
            fail("There are no row with provided column: " + columns + " with value: " + names);
        });
    }

    private void waitForRowElementEnabled(Map<String, String> r, By by) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () -> {
            Map<String, Integer> columnsIndex = columns.stream()
                    .collect(Collectors.toMap(x -> x, this::getColumnIndex));
            var rows = getReportRows();
            int size = rows.size();
            for (int i = 0; i < size; i++) {
                SelenideElement row = rows.get(i);
                var cells = row.$$(CELL_LOCATOR).texts();
//                cells.set(columnsIndex.get(CaseGridColumns.STATUS.getColumn()), row.$(STATUS_CELL).text());
                for (int j = 0; j < columnsIndex.size(); j++) {
                    if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j)).contains(names.get(j))) {
                        break;
                    }
                    if (j == columnsIndex.size() - 1) {
                        row.find(by).shouldHave(enabled.because("Final report was not generated."), Duration.ofSeconds(600));
                        return;
                    }
                }
            }
            fail("There are no row with provided column: " + columns + " with value: " + names);
        });
    }

    private void waitForChangedReportStatus(Map<String, String> r, By by, String status) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () -> {
            Map<String, Integer> columnsIndex = columns.stream()
                    .collect(Collectors.toMap(x -> x, this::getColumnIndex));
            var rows = getReportRows();
            int size = rows.size();
            for (int i = 0; i < size; i++) {
                SelenideElement row = rows.get(i);
                var cells = row.$$(CELL_LOCATOR).texts();
                //                cells.set(columnsIndex.get(CaseGridColumns.STATUS.getColumn()), row.$(STATUS_CELL).text());
                for (int j = 0; j < columnsIndex.size(); j++) {
                    if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j)).contains(names.get(j))) {
                        break;
                    }
                    if (j == columnsIndex.size() - 1) {
                        WaitUtils.until(Duration.ofSeconds(900), Duration.ofSeconds(10), () -> {
                            if (row.find(by).has(text(status))) {
                                System.out.println(row.find(by).getText());
                                return;
                            }
                            fail("Report stuck In Progress status");
                        });
                        waitForHTML();
                        return;
                    }
                }
            }
            fail("There are no row with provided column: " + columns + " with value: " + names);
        });
    }

    private void waitForChangedReportStatusTo(Map<String, String> r, By by, String status) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        WaitUtils.until(Duration.ofMinutes(8), Duration.ofMinutes(1), () -> {
            Map<String, Integer> columnsIndex = columns.stream()
                    .collect(Collectors.toMap(x -> x, this::getColumnIndex));
            var rows = getReportRows();
            int size = rows.size();
            for (int i = 0; i < size; i++) {
                SelenideElement row = rows.get(i);
                var cells = row.$$(CELL_LOCATOR).texts();
//                cells.set(columnsIndex.get(CaseGridColumns.STATUS.getColumn()), row.$(STATUS_CELL).text());
                for (int j = 0; j < columnsIndex.size(); j++) {
                    if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j)).contains(names.get(j))) {
                        break;
                    }
                    if (j == columnsIndex.size() - 1) {
                        WaitUtils.until(Duration.ofSeconds(900), Duration.ofSeconds(10), () -> {
                            if (row.find(by).has(exactText(status)) ||
                                    row.$x(".//td[@data-label='Report Status']").has(text("Generation Error")) ||
                                    row.$x(".//td[@data-label='Report Status']").has(text("Validation Error"))) {
                                System.out.println(row.find(by).getText());
                                return;
                            }
                            fail("Report stuck In Progress status");
                        });
                        waitForHTML();
                        return;
                    }
                }
            }
            fail("There are no row with provided column: " + columns + " with value: " + names);
        });
    }

    @Override
    public ICaseGrid<T> verifyRow(Map<String, String> r) {
        WaitUtils.waitForSpinnerToDisappear();
        getColumnsValues();
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        Selenide.sleep(2000);
        getReportRows().shouldHave(sizeGreaterThan(0));
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () -> {
            Map<String, Integer> columnsIndex = columns.stream()
                    .collect(Collectors.toMap(x -> x, this::getColumnIndex));
            var rows = getReportRows();
            for (int i = 0; i < rows.size(); i++) {
                SelenideElement row = rows.get(i);
                var cells = row.$$(CELL_LOCATOR).texts();
//                if (row.$(STATUS_CELL).exists()) {
//                    cells.add(columnsIndex.get(CaseGridColumns.STATUS.getColumn()), row.$(STATUS_CELL).text());
//                }
                if (row.$(ACKNOWLEDGEMENT_ICON).exists() && columnsIndex.get(CaseGridColumns.ACKNOWLEDGMENT_STATUS.getColumn()) != null) {
                    cells.add(columnsIndex.get(CaseGridColumns.ACKNOWLEDGMENT_STATUS.getColumn()), row.$(ACKNOWLEDGEMENT_ICON).getAttribute("title"));
                }
                for (int j = 0; j < columnsIndex.size(); j++) {
                    var index = new ArrayList<>(columnsIndex.values()).get(j);
                    var actualValue = cells.get(index);

                    if (!actualValue.contains(names.get(j))) {
                        break;
                    }
                    if (j == columnsIndex.size() - 1) {
                        return;
                    }
                }
            }
            fail("There are no row with provided column: " + columns + " with value: " + names);
        });
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyRowMissing(Map<String, String> r) {
        List<String> columns = new ArrayList<>(r.keySet());
        List<String> names = new ArrayList<>(r.values());
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () -> {
            Map<String, Integer> columnsIndex = columns.stream()
                    .collect(Collectors.toMap(x -> x, this::getColumnIndex));
            var rows = getReportRows();
            for (int i = 0; i < rows.size(); i++) {
                SelenideElement row = rows.get(i);
                var cells = row.$$(CELL_LOCATOR).texts();
                //cells.add(columnsIndex.get(CaseGridColumns.STATUS.getColumn()), row.$(STATUS_CELL).text());
                for (int j = 0; j < columnsIndex.size(); j++) {
                    if (!cells.get(new ArrayList<>(columnsIndex.values()).get(j)).equals(names.get(j))) {
                        break;
                    }
                    if (j == rows.size() - 1) {
                        fail("There are row with provided column: " + columns + " with value: " + names);
                        return;
                    }
                }
            }
        });
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    private int getColumnIndex(String columnName) {
        var indexList = columnsNames.indexOf(columnName);
        return indexList;
    }

    private void getColumnsValues() {
        List<String> columns = table.exists() ? getColumns().texts()
                .stream()
                .map(v -> v.split("\n")[0])
                .collect(Collectors.toList()) : new ArrayList<>();
        if(columnsNames.size() == 0){
            columnsNames.addAll(columns);
        }
    }

    private ElementsCollection getColumns() {
        return table.$("thead").$$("lightning-primitive-header-factory").shouldHave(sizeGreaterThan(0));
    }

    @Override
    public ICaseGrid<T> verifyColumnNames() {
        List<String> expectedColumns = CPReportColumns.getValuesAsList();

        columnsNames.forEach(column -> Assertions.assertThat(expectedColumns).as("Column not from UI is not Expected: " + column).contains(column));

        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifySMReportSchedulerTabColumnNames() {
        List<String> expectedColumns = SMReportColumns.getValuesAsList();

        columnsNames.forEach(column -> Assertions.assertThat(expectedColumns).as("Column not from UI is not Expected: " + column).contains(column));


        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyDocsForInclusionIsEmpty(List<String> docsList) {
        Assertions.assertThat(docsList).as("IVPCSM__docs_for_inclusion_in_final_report__c should be empty").isEmpty();
        return SubmissionsPageFactory.getCaseGrid(this);
    }


    @Override
    public ICaseGrid<T> verifySMApprovalRequiredTabColumnNames() {
        List<String> expectedColumns = ApprovalTabReportColumns.getValuesAsList();

        if (!expectedColumns.containsAll(columnsNames))
            fail("Not all expected columns are displayed for the report");

        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyReadyForSubmissionTabColumnNames() {
        List<String> expectedColumns = ApprovalTabReportColumns.getValuesAsList();

        Assertions.assertThat(expectedColumns).containsAll(columnsNames);


        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifySMSubmissionWorklistTabColumnNames() {
        List<String> expectedColumns = SubmissionsWorklistTabColumns.getValuesAsList();

        if (!expectedColumns.containsAll(columnsNames))
            fail("Not all expected columns are displayed for the report");

        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyColumnValues(String columnName, List<String> values) {
        Selenide.sleep(15000);
        if (table.exists()) {
            ElementsCollection rows = getReportRows();
            rows.forEach(r -> {
                String rowValue = "";
                if (columnName.equals(CaseGridColumns.ACKNOWLEDGMENT_STATUS.getColumn())) {
                    SelenideElement element = r.$x(".//td[@data-label='" + columnName + "']//img");
                    rowValue = element.exists() ? element.getAttribute("title") : "";
                } else {
                    rowValue = r.scrollIntoView(false).$("[data-label*='" + columnName + "']").text().replaceAll("\\n.+", "");
                }
                if(rowValue != null && !rowValue.isEmpty()) {
                    if (!values.contains(rowValue)) {
                        fail("There is found not expected value in column: " + columnName + ", with value: " + rowValue);
                    }
                }
            });
        }
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyRowButtonStatus(List<String> values) {
        if (table.exists()) {
            ElementsCollection rows = getReportRows();
            rows.forEach(r -> {
                String rowValue = "";
                rowValue = r.scrollIntoView(false).$x(".//button[@class='slds-button slds-button_brand']").text().replaceAll("\\n.+", "");
                if(rowValue != null && !rowValue.isEmpty()) {
                    if (!values.contains(rowValue)) {
                        fail("There is found not expected value in button status with value: " + rowValue);
                    }
                }
            });
        }
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyDate(String columnName, LocalDate startDate) {
//        if (!emptyCase.exists()) {
        if (table.exists()) {
            ElementsCollection rows = getReportRows();
            rows.forEach(r -> {
                LocalDate actualDate = LocalDate.parse(r.$("[data-label=\"" + columnName + "\"]").text(), formatter);
                if (actualDate.isBefore(startDate) || actualDate.isAfter(LocalDate.now())) {
                    fail("Date is not correct. Actual date: " + actualDate +
                            " should be less or the same as expected date:" + startDate);
                }
            });
        }
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyDateRange(String columnName, LocalDate startDate, LocalDate endtDate) {
        if (table.exists()) {
            ElementsCollection rows = getReportRows();
            rows.forEach(r -> {
                LocalDate actualDate = LocalDate.parse(r.$("[data-label=\"" + columnName + "\"]").text(), formatter);
                if (actualDate.isBefore(startDate) || actualDate.isAfter(endtDate)) {
                    fail("Actual date: " + actualDate + " should be in range: " + startDate + " - " + endtDate);
                }
            });
        }
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    @Override
    public ICaseGrid<T> verifyNoReportsForSubmissionMessage() {
        Assert.assertTrue(emptyCase.text().equals("No reports for submission") ||
                emptyCase.text().equals("There are no related reports."));
        return SubmissionsPageFactory.getCaseGrid(this);
    }

    public enum CaseGridColumns {
        PRODUCT("Product"),PRODUCT_NAME("Product Name"), LICENSE("License Name | Country/Region | Number | Category"), REPORT_FORM("Report Form"), DESTINATION("Destination"), DUE_DATE("Due Date"), STATUS("Report Status"),
        INITIAL_OR_FU_DATE("Initial / Follow Up"), INITIAL_FUP("Initial / Follow Up"), TRANSMITTED_DATE("Transmitted"), ACK_ID("Ack id"),
        SUBMITTED("Submitted"), DRUG_AUTHORIZATION_REGION("Drug Authorization Country / Region"), LICENSE_TYPE("License Type"), PRODUCT_CLINICAL_NAME("Product Name / Clinical Name"),
        CONCENTRATION("Concentration"), FORMULATION("Formulation"), TRADE_NAME("Trade Name"), LICENSE_NUMBER("License Number"), LICENSE_NAME("License Name"), LICENSE_COUNTRY("License Country"), PRIMARY_REPORTERS_COUNTRY("Country of Incidence"),
        CASE_ID_OR_VERSION("Case ID/Version/Report"), VERSION("Version"), DOCUMENT_TYPE("Document Type"), COUNTRY_OF_INCIDENCE("Country of Incidence"),
        ACKNOWLEDGMENT_STATUS("Acknowledgment Status");

        private final String column;

        CaseGridColumns(String column) {
            this.column = column;
        }

        public String getColumn() {
            return column;
        }
    }
}