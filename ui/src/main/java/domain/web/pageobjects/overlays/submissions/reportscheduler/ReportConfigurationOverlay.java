package domain.web.pageobjects.overlays.submissions.reportscheduler;

import com.codeborne.selenide.*;
import domain.web.pageobjects.components.caseSubmission.IDatePicker;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;
import helpers.EnvironmentHelper;
import utils.WaitUtils;

import java.time.Duration;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static data.enums.casesubmission.reportscheduler.AlertMessages.COMPLETE_THIS_FIELD;
import static data.enums.casesubmission.reportscheduler.AlertMessages.DUPLICATE_REPORT;
import static org.testng.Assert.fail;


public class ReportConfigurationOverlay extends AbstractOverlay implements IReportConfigurationOverlay {

    private final SelenideElement parent = $(
            "article." + EnvironmentHelper.ENV.getCSNameSpace() + "ReportsSchedulerTabLayout"), table = parent.$(
            "table"), addButton = parent.$$("button").find(Condition.exactText("Add New")), cancelButton = parent.$$(
            "button").find(Condition.exactText("Cancel")), saveButton = parent.$$("button")
            .find(Condition.exactText("Save")), caseIDField = parent.$$("label")
            .find(Condition.exactText("CSR Number"))
            .parent(), versionField = parent.$$("label").find(Condition.exactText("Version Number")).parent(),
            errorAlert = parent.$$(".slds-notify_alert").find(Condition.exactText(DUPLICATE_REPORT.getMessage()));
    ElementsCollection completeFieldAlert = parent.$$("tbody .slds-form-element .slds-form-element__help");

    public IDatePicker<ReportConfigurationOverlay> datePicker() {
        return SubmissionsPageFactory.getDatePicker(this);
    }

    private ElementsCollection getRows() {
        return table.$("tbody").$$("tr");
    }

    private ElementsCollection getColumns() {
        return table.$("thead").$$("th > div");
    }

    private SelenideElement getRow(Integer rowNumber) {
        return getRows().get(rowNumber);
    }

    private int getColumnIndex(String columnName) {
        var columns = getColumns();
        return IntStream.range(0, columns.size())
                .filter(i -> columns.get(i).getText().contains(columnName))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("There is no " + columnName + " columnName in table"));
    }

    public IReportConfigurationOverlay verifyTableValues(Map<String, String> value) {
        List<String> columns = new ArrayList<>(value.keySet());
        Collections.reverse(columns);
        List<String> values = new ArrayList<>(value.values());
        Collections.reverse(values);
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () -> {
            var columnsIndex = columns.stream().map(this::getColumnIndex).collect(Collectors.toList());
            var rows = getRows();
            for (int i = 0; i < rows.size(); i++) {
                var row = rows.get(i);
                var cells = getRowsText(row);
                for (int j = 0; j < columnsIndex.size(); j++) {
                    if (!cells.get(columnsIndex.get(j)).equals(values.get(j))) {
                        break;
                    }
                    if (j == columnsIndex.size() - 1) {
                        return;
                    }
                }
            }
            fail("There are no rows with provided set of columns: " + columns + " with values: " + values);
        });
        return SubmissionsPageFactory.getReportConfigurationOverlay();
    }

    private List<String> getRowsText(SelenideElement row) {
        var cells = row.$$("td");
        List<String> values = new ArrayList<>();
        for (int i = 0; i < cells.size() - 1; i++) {
            if (cells.get(i).$(".slds-input").exists()) {
                values.add(cells.get(i).$("input").getValue());
            } else if (cells.get(i).$("select").exists()) {
                values.add(cells.get(i).$("select").getSelectedText());
            } else if (cells.get(i).$(".slds-checkbox__label").exists()) {
                values.add(String.valueOf(cells.get(i).$("input").isSelected()));
            } else {
                values.add(cells.get(i).getText());
            }
        }
        return values;
    }

    public IReportConfigurationOverlay setCheckbox(Integer rowNumber, String columnName, boolean state) {
        SelenideElement checkbox = findInput(rowNumber, columnName).$(".slds-checkbox__label");
        if (checkbox.parent().$("input").isSelected() != state) {
            checkbox.scrollIntoView(false);
            checkbox.click();
        }
        return SubmissionsPageFactory.getReportConfigurationOverlay();
    }

    public IReportConfigurationOverlay verifyCheckbox(Integer rowNumber, String columnName, boolean state) {
        findInput(rowNumber, columnName).$("input").shouldBe(state ? selected : not(selected));
        return SubmissionsPageFactory.getReportConfigurationOverlay();
    }

    public IReportConfigurationOverlay verifyDeleteButtonStatus(Integer rowNumber, Condition condition) {
        findInput(rowNumber, "").$("button[title='Delete Report']").shouldHave(condition);
        return SubmissionsPageFactory.getReportConfigurationOverlay();
    }

    private SelenideElement findInput(Integer rowNumber, String columnName) {
        return getRow(rowNumber).$$("td").get(getColumnIndex(columnName));
    }

    @Override
    public IReportConfigurationOverlay selectValue(Integer rowNumber, String columnName, String value) {
        findInput(rowNumber, columnName).find("select").scrollIntoView(false).selectOption(value);
        return SubmissionsPageFactory.getReportConfigurationOverlay();
    }

    @Override
    public IReportConfigurationOverlay selectDate(Integer rowNumber, String columnName, LocalDate value) {
        findInput(rowNumber, columnName).find("input").scrollIntoView(false).click();
        datePicker().setDate(value);
        return SubmissionsPageFactory.getReportConfigurationOverlay();
    }

    public IReportConfigurationOverlay deleteParameter(Integer rowNumber) {
        getRow(rowNumber).$("button[title='Delete Report']").scrollIntoView(false).click();
        Selenide.switchTo().alert().accept();
        return SubmissionsPageFactory.getReportConfigurationOverlay();
    }

    @Override
    public IReportConfigurationOverlay add() {
        addButton.scrollIntoView(false).click();
        return SubmissionsPageFactory.getReportConfigurationOverlay();
    }

    @Override
    public IReportSchedulerCaseList save() {
        saveButton.scrollIntoView(false).click();
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    @Override
    public IReportSchedulerCaseList cancel() {
        cancelButton.scrollIntoView(false).click();
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    @Override
    public IReportConfigurationOverlay verifyCaseId(String caseID) {
        caseIDField.$(".uiOutputText").shouldHave(Condition.exactText(caseID));
        return SubmissionsPageFactory.getReportConfigurationOverlay();
    }

    @Override
    public IReportConfigurationOverlay verifyVersion(String version) {
        versionField.$(".uiOutputText")
                .shouldHave(Condition.exactText(version.replaceAll("\\((.*?)\\)", "$1").replaceAll("[a-zA-Z]", "")));
        return SubmissionsPageFactory.getReportConfigurationOverlay();
    }

    @Override
    public IReportConfigurationOverlay verifyDuplicateRecordAlert() {
        errorAlert.shouldHave(exist);
        return SubmissionsPageFactory.getReportConfigurationOverlay();
    }

    @Override
    public IReportConfigurationOverlay verifyAlertToFillRequiredFieldsRecords() {
        completeFieldAlert.forEach(r -> r.shouldHave(text(COMPLETE_THIS_FIELD.getMessage())));
        return SubmissionsPageFactory.getReportConfigurationOverlay();
    }

    public enum ReportConfigurationColumns {
        PRODUCT_NAME("Product Name"),
        LICENSE("License"),
        REPORT_FORM("Report Form"),
        DESTINATION("Destination"),
        REPORT_SPECIALIST("Report Specialist Group"),
        REPORT_DUE_IN("Report Due in"),
        DATE_DUE("Date Due"),
        STATUS("Report Status"),
        APPROVAL_REQUIRED("Approval Required");

        private final String column;

        ReportConfigurationColumns(String column) {
            this.column = column;
        }

        public String getColumn() {
            return column;
        }
    }
}