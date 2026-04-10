package domain.web.pageobjects.components.caseSubmission;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.pageobjects.components.caseintake.ILightingCombobox;
import domain.web.pageobjects.overlays.submissions.reportsubmission.ISearchOverlay;
import domain.web.pageobjects.pages.AbstractPage;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.caseprocessing.regulatoryReports.IReportListPage;
import org.assertj.core.api.Assertions;
import utils.WaitUtils;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Objects;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getLightingCombobox;
import static domain.web.pageobjects.pages.SubmissionsPageFactory.getSearch;


public class Search<T> extends AbstractPage implements ISearch<T> {

    private static final String PAGE_TITLE = "Search",
            DATE = "Select Manufacturer Date",
            STATUS = "Report Status",
            PRIMARY_COUNTRY = "Country of Incidence",
            DESTINATION = "Destination",
            PRODUCT = "Product",
            REPORT_FORM = "Report Form",
            REPORT_DESTINATION = "Reporting Destination",
            SERIOUSNESS = "Seriousness",
            REPORT_VERSION = "Report Version",
            COMPLIANCE_STATUS = "Compliance Status",
            LICENSE_TYPE = "License Type",
            CASE_STATUS = "Case Status",
            DATE_TYPE = "Date Type";
    private final SelenideElement parent, caseNumberInput, startDateDatepicker, endDateDatepicker, selectDate, reportStatusSelect,
            countrySelect, reportTypeSelect, destinationSelect, productNameSelect, reportFormSelect, searchButton, clearButton,
            expandSearchButton, hiddenSearch, searchArea, spinner,
            caseStatusSelect, complianceStatusSelect, dateTypeSelect, licenseTypeSelect, countryOfInciedenceSelect,
            reportingDestinationSelect, seriousnessSelect, reportVersionSelect, showAllReportToggleSelected, reportTypeSearchBox;
    private final ElementsCollection showAllReportToggle;
    private T page;


    public Search(T page, SelenideElement parent) {
        this.page = page;
        this.parent = parent.$$(".slds-button").find(exactText(PAGE_TITLE)).closest("article");
        this.caseNumberInput = parent.$x(".//input[@name='csr_number']");
        this.startDateDatepicker = parent.$x(".//input[@name='start_date']");
        this.endDateDatepicker = parent.$x(".//input[@name='end_date']");
        this.selectDate = parent.$("button[name='period']");
        this.reportStatusSelect = parent.$$("label").find(exactText("Report Status")).parent().$x(".//input");
        this.countrySelect = parent.$$("label").find(exactText("Country of Incidence")).parent().$x(".//input");
        this.reportTypeSelect = parent.$$x(".//label").find(exactText("Report Type")).parent().$x(".//input");
        this.destinationSelect = parent.$$("label").find(exactText("Destination")).parent().$x(".//input");
        this.productNameSelect = parent.$$("label").find(exactText("Product")).parent().$x(".//input");
        this.reportFormSelect = parent.$$("label").find(exactText("Report Form")).parent().$x(".//input");
        this.caseStatusSelect = parent.$$("label").find(exactText("Case Status")).parent().$x(".//input");
        this.complianceStatusSelect = parent.$$("label").find(exactText("Compliance Status")).parent().$x(".//input");
        this.dateTypeSelect = parent.$$("label").find(exactText("Date Type")).parent().$x(".//input");
        this.licenseTypeSelect = parent.$$("label").find(exactText("License Type")).parent().$x(".//input");
        this.countryOfInciedenceSelect = parent.$$("label").find(exactText("Country of Incidence")).parent().$x(".//input");
        this.reportingDestinationSelect = parent.$$("label").find(exactText("Reporting Destination")).parent().$x(".//input");
        this.seriousnessSelect = parent.$$("label").find(exactText("Seriousness")).parent().$x(".//input");
        this.reportVersionSelect = parent.$$("label").find(exactText("Report Version")).parent().$x(".//input");
        this.searchButton = parent.$$x(".//lightning-button-group//button").find(exactText("Search"));
        this.clearButton = parent.$$x(".//lightning-button-group//button").find(exactText("Clear"));
        this.searchArea = parent.$("article.slds-grow-none");
        this.expandSearchButton = parent.$$(".slds-custom-button").find(exactText("Search parameters"));
        this.hiddenSearch = searchArea.$(".slds-hide");
        this.spinner = parent.$(".slds-spinner_container");
        this.showAllReportToggle = $$x(".//label[text()='Show all reports for the case']/..//div//span[contains(@id,'toggle')]");
        this.showAllReportToggleSelected = $x(".//label[text()='Show all reports for the case']/..//div//input[contains(@id,'toggle')]");
        this.reportTypeSearchBox = $x(".//label[text()='Report Type']").parent().$x(".//input");
    }

    private IDatePicker<Search> datePicker() {
        return SubmissionsPageFactory.getDatePicker(this);
    }
    private IDateTypeOverlay dateTypeOverlay() {
        return SubmissionsPageFactory.getDateTypeOverlay();
    }

    @Override
    public ISearch<T> setCaseId(String caseID) {
        WaitUtils.waitForSpinnerToDisappear();
        caseNumberInput.setValue(caseID);
        if(!showAllReportToggle.last().isSelected()) {
            showAllReportToggle.last().click();
        }
        return getSearch(this);
    }

    @Override
    public ISearch<T> clearCaseId() {
        caseNumberInput.shouldHave(visible).clear();
        return getSearch(this);
    }


    @Override
    public ISearch<T> setStartDateDate(LocalDate startDate) {
        startDateDatepicker.shouldHave(visible).click();
        datePicker().setDate(startDate);
        return getSearch(this);
    }

    @Override
    public ISearch<T> setEndDateDate(LocalDate endDate) {
        endDateDatepicker.click();
        datePicker().setDate(endDate);
        return getSearch(this);
    }

    public ILightingCombobox<Search> dateCombobox() {
        return getLightingCombobox(parent, DATE, this);
    }

    @Override
    public T search() {
        Selenide.sleep(4000);
        searchButton.shouldHave(visible).click();
        Selenide.sleep(2000);
        Assertions.assertThat( WaitUtils.isElementPresent(
                        $x("//div[contains(@class, 'toastTitle ')][contains(text(), 'ERROR')]"),
                        Duration.ofSeconds(5)))
                .as("Error toast should not be displayed")
                .isFalse();

        WaitUtils.waitForSpinnerToDisappear();
        return page;
    }

    @Override
    public T clear() {
        clearButton.shouldHave(visible).click();
        return page;
    }

    @Override
    public ISearchOverlay<ISearch> openStatusOverlay() {
//        verifySearchAreaOpened();
        reportStatusSelect.shouldHave(visible).click();
        return SubmissionsPageFactory.getSearchOverlay(this, parent, STATUS);
    }

    @Override
    public ISearchOverlay<ISearch> openPrimaryCountryOverlay() {
        verifySearchAreaOpened();
        countrySelect.click();
        return SubmissionsPageFactory.getSearchOverlay(this, parent, PRIMARY_COUNTRY);
    }

    @Override
    public ISearchOverlay<ISearch> openCountryOfIncidenceOverlaySMWorklist() {
        countrySelect.click();
        return SubmissionsPageFactory.getSearchOverlay(this, parent, PRIMARY_COUNTRY);
    }

    @Override
    public ISearchOverlay<ISearch> openDestinationOverlay() {
        verifySearchAreaOpened();
        destinationSelect.click();
        return SubmissionsPageFactory.getSearchOverlay(this, parent, DESTINATION);
    }

    @Override
    public ISearchOverlay<ISearch> openProductOverlay() {
        verifySearchAreaOpened();
        productNameSelect.click();
        return SubmissionsPageFactory.getSearchOverlay(this, parent, PRODUCT);
    }

    @Override
    public ISearchOverlay<ISearch> openProductOverlaySMWorkList() {
        productNameSelect.click();
        return SubmissionsPageFactory.getSearchOverlay(this, parent, PRODUCT);
    }

    @Override
    public ISearchOverlay<ISearch> openReportFormOverlay() {
        verifySearchAreaOpened();
        reportFormSelect.click();
        return SubmissionsPageFactory.getSearchOverlay(this, parent, REPORT_FORM);
    }

    @Override
    public ISearchOverlay<ISearch> openReportFormOverlayWorklist() {
        reportFormSelect.click();
        return SubmissionsPageFactory.getSearchOverlay(this, parent, REPORT_FORM);
    }

    @Override
    public ISearchOverlay<ISearch> openLicenseTypeOverlayWorklist() {
        licenseTypeSelect.click();
        return SubmissionsPageFactory.getSearchOverlay(this, parent, LICENSE_TYPE);
    }

    @Override
    public ISearchOverlay<ISearch> openReportDestinationOverlayWorklist() {
        reportingDestinationSelect.click();
        return SubmissionsPageFactory.getSearchOverlay(this, parent, REPORT_DESTINATION);
    }

    @Override
    public ISearchOverlay<ISearch> openSeriousnessOverlayWorklist() {
        seriousnessSelect.click();
        return SubmissionsPageFactory.getSearchOverlay(this, parent, SERIOUSNESS);
    }

    @Override
    public ISearchOverlay<ISearch> openReportVersionOverlayWorklist() {
        reportVersionSelect.click();
        return SubmissionsPageFactory.getSearchOverlay(this, parent, REPORT_VERSION);
    }

    @Override
    public ISearchOverlay<ISearch> openComplianceStatusOverlayWorklist() {
        complianceStatusSelect.click();
        return SubmissionsPageFactory.getSearchOverlay(this, parent, COMPLIANCE_STATUS);
    }

    @Override
    public ISearchOverlay<ISearch> openCaseStatusOverlay() {
        caseStatusSelect.click();
        return SubmissionsPageFactory.getSearchOverlay(this, parent, CASE_STATUS);
    }

    @Override
    public IDateTypeOverlay openDataTypeOverlayWorklist() {
        dateTypeSelect.click();
        return SubmissionsPageFactory.getDateTypeOverlay();
    }


    private void verifySearchAreaOpened() {
        if (Objects.equals(expandSearchButton.$("svg").getAttribute("data-key"), "chevronright")) {
            expandSearchButton.shouldHave(visible).click();
//            if (parent.$$(".slds-hide").size() != 0) {
//                fail("Search area should be expanded.");
//            }
        }
    }

    @Override
    public ISearch<T> verifyCaseIdValue(String caseId) {
        caseNumberInput.shouldHave(exactValue(caseId));
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifySelectDate(String selectDateValue) {
        selectDate.shouldHave(text(selectDateValue));
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyStartDate(LocalDate startDate) {
        startDateDatepicker.shouldHave(value(startDate.format(DateTimeFormatter.ofPattern("MMM d, yyyy"))));
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyStartDateEmpty() {
        startDateDatepicker.shouldHave(value(""));
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyEndDate(LocalDate endDate) {
        endDateDatepicker.shouldHave(value(endDate.format(DateTimeFormatter.ofPattern("MMM d, yyyy"))));
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyEndDateEmpty() {
        endDateDatepicker.shouldHave(value(""));
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyStatusValue(String status) {
        verifyField(reportStatusSelect, status);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyComplianceStatusValue(String status) {
        verifyField(complianceStatusSelect, status);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyDateTypeValue(String dateType) {
        verifyField(dateTypeSelect, dateType);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyCountryValue(String country) {
        verifyField(countrySelect, country);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyReportTypeValue(String reportType) {
        verifyField(reportTypeSelect, reportType);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyDestinationValue(String destination) {
        verifyField(destinationSelect, destination);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyReportStatusValue(String reportStatus) {
        verifyField(reportStatusSelect, reportStatus);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyProductValue(String product) {
        verifyField(productNameSelect, product);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyLicenseTypeValue(String licenseType) {
        verifyField(licenseTypeSelect, licenseType);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyReportFormValue(String reportForm) {
        verifyField(reportFormSelect, reportForm);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyStatusFieldDisabled() {
        reportStatusSelect.shouldHave(disabled);
        reportStatusSelect.shouldHave(value("Ready for review"));
        return getSearch(this);
    }

    private void verifyField(SelenideElement fieldLocator, String value){
        if (value.isEmpty()){
            fieldLocator.shouldHave(exactValue(value));
        } else {
            fieldLocator.shouldHave(value(value));
        }
    }

    @Override
    public ISearch<T> expandSearchArea() {
        WaitUtils.waitForSpinnerToDisappear();
        WaitUtils.until(Duration.ofMillis(10000), Duration.ofMillis(500), () -> {
            if (Objects.equals(expandSearchButton.$("svg").getAttribute("data-key"), "chevronright")) {
//            if (hiddenSearch.exists()) {
                expandSearchButton.shouldHave(visible).click();
//                if (parent.$$(".slds-hide").size() != 0) {
//                    fail("Search area should be expanded.");
//                }
            }
        });
        return getSearch(this);
    }

    @Override
    public ISearch<T> collapseSearchArea() {
        if (Objects.equals(expandSearchButton.$("svg").getAttribute("data-key"), "chevrondown")) {
            expandSearchButton.click();
//            if (parent.$$(".slds-hide").size() == 0) {
//                fail("Search area should be expanded.");
//            }
        }
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifySearchAreaExpandCollapse(Boolean state) {
        expandSearchButton.$("svg").shouldHave(attribute("data-key", state ? "chevrondown" : "chevronright"));
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyExpandButtonExist() {
        WaitUtils.until(Duration.ofMillis(5000), Duration.ofMillis(500), () -> {
            searchArea.shouldHave(visible);
        });
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyCaseStatusSearchFieldExist(){
        caseStatusSelect.shouldHave(visible);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyCaseStatusSearchSelectedValue(String complianceStatus){
        caseStatusSelect.shouldHave(visible).shouldHave(exactValue(complianceStatus));
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyComplianceStatusSearchFieldExist(){
        complianceStatusSelect.shouldHave(visible);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyReportStatusSearchFieldExist(){
        reportStatusSelect.shouldHave(visible);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifydateTypeSearchFieldExist(){
        dateTypeSelect.shouldHave(visible);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyProductSearchFieldExist(){
        productNameSelect.shouldHave(visible);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyLicenseTypeSearchFieldExist(){
        licenseTypeSelect.shouldHave(visible);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyReportFormSearchFieldExist(){
        reportFormSelect.shouldHave(visible);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyCountryOfInciedenceSearchFieldExist(){
        countryOfInciedenceSelect.shouldHave(visible);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyReportingDestinationSearchFieldExist(){
        reportingDestinationSelect.shouldHave(visible);
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyReportingDestinationValue(String reportingDestination){
        reportingDestinationSelect.shouldHave(visible).shouldHave(exactValue(reportingDestination));
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyReportingVersionValue(String reportVersion) {
        reportVersionSelect.shouldHave(visible).shouldHave(exactValue(reportVersion));
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifySeriousnessValue(String seriousness) {
        seriousnessSelect.shouldHave(visible).shouldHave(exactValue(seriousness));
        return getSearch(this);
    }

    @Override
    public ISearch<T> verifyShowAllReportsToggleSelected(boolean isSelected) {
        if(isSelected){
            showAllReportToggleSelected.shouldBe(Condition.selected);
        }else{
            showAllReportToggleSelected.shouldNotBe(Condition.selected);
        }
        return getSearch(this);
    }

    @Override
    public ISearch<T> turnOnShowAllReportsToggle() {
        if(!(showAllReportToggleSelected.is(Condition.selected))){
            showAllReportToggle.last().click();
        }
        return getSearch(this);
    }

    @Override
    public ISearch<T> turnOFFShowAllReportsToggle() {

        if(showAllReportToggleSelected.is(Condition.selected)){
            showAllReportToggle.last().click();
        }
        return getSearch(this);
    }

    @Override
    public ISearch<T> clickShowAllReportsToggle() {
        showAllReportToggle.last().shouldBe(visible, Duration.ofSeconds(10)).click();
        return getSearch(this);
    }

    @Override
    public INewPicklist openReportTypeSearchBox() {
        reportTypeSearchBox.shouldBe(exist,Duration.ofSeconds(30))
                .click();
        return SubmissionsPageFactory.getPicklist(this, parent, UIStrings.REPORT_TYPE);
    }

    @Override
    public ISearch selectReportTypeFilter(Map items) {
        openReportTypeSearchBox().newSelectItem(items);
        SubmissionsPageFactory.getPicklist(this, parent, UIStrings.REPORT_TYPE).saveSelection();
        return getSearch(this);
    }

}