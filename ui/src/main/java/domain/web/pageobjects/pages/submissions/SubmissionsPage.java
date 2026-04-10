package domain.web.pageobjects.pages.submissions;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.caseintake.Button;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.SubmissionsSearchComponent;
import domain.web.pageobjects.components.caseSubmission.INewPicklist;
import domain.web.pageobjects.overlays.submissions.ISubmissionsSchedulerOverlay;
import domain.web.pageobjects.overlays.submissions.reportscheduler.IReportOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import org.openqa.selenium.By;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;
import utils.WaitUtils;

import java.time.Duration;
import java.util.Map;
import java.util.Objects;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.*;
import static utils.JavaScriptFunction.jsClick;

public class SubmissionsPage implements ISubmissionsPage {
    private SelenideElement parent = $x("//div[@aria-hidden='false']/section");
    private SelenideElement reportWasSuccessfullyCreatedMessage = $x("//div[contains(@class, 'toastContent')]//span[contains(@class, 'toastMessage') and (text()='" + LocalizationUtils.translate(UIStrings.REPORT_WAS_SUCCESSFULLY_CREATED) + "')]");

    private SelenideElement significantForIcsrReportingInput = $x(".//label[text()='"+UIStrings.SIGNIFICANT_FOR_ICSR_REPORTING+"']").parent().$x(".//input");
    private SelenideElement destinationInput = $x(".//label[text()='"+UIStrings.REPORTING_DESTINATION+"']").parent().$x(".//input");
    private SelenideElement showAllReportsToggle=$x(".//label[text()='"+UIStrings.SHOW_ALL_REPORTS+"']").parent().$x(".//input");
    private SubmissionsSearchComponent searchPagesComponent = new SubmissionsSearchComponent(parent);

    private By buttonForCaseInSearchResults(String caseNumber, String buttonText) {
        return By.xpath(".//article[contains(@class, 'CaseCardView')][contains(.//h3//text(), '" + caseNumber + "')]//button[text()='" + buttonText + "']");
    }
    @Override
    public ISubmissionsPage fillSearchFields(SubmissionsSearchParametersDto submissionsSearchParametersDto) {
        if (Objects.nonNull(submissionsSearchParametersDto.getCaseNumber())) {
            searchPagesComponent.setValueToInputField(UiSheetLabelsFromSnowflake_A_C.CASE_NUMBER__SUBMISSIONS__SUBMISSIONS_SEARCH_PARAMETERS.getLocalizedLabel(), submissionsSearchParametersDto.getCaseNumber());
        }
        if (Objects.nonNull(submissionsSearchParametersDto.getManufacturerReceiptStartDate())) {
            searchPagesComponent.setValueToInputField(UiSheetLabelsFromSnowflake_M_Z.MANUFACTURER_RECEIPT_START_DATE__SUBMISSIONS__SUBMISSIONS_SEARCH_PARAMETERS.getLocalizedLabel(), submissionsSearchParametersDto.getManufacturerReceiptStartDate());
        }
        if(Objects.nonNull(submissionsSearchParametersDto.getManufacturerReceiptEndDate())){
            searchPagesComponent.setValueToInputField(UiSheetLabelsFromSnowflake_M_Z.MANUFACTURER_RECEIPT_END_DATE__SUBMISSIONS__SUBMISSIONS_SEARCH_PARAMETERS.getLocalizedLabel(), submissionsSearchParametersDto.getManufacturerReceiptStartDate());
        }
        if(Objects.nonNull(submissionsSearchParametersDto.getSignificantForISCRReporting())){
            selectICSRSignificantReportFilter(submissionsSearchParametersDto.getSignificantForISCRReporting());
        }
        if(Objects.nonNull(submissionsSearchParametersDto.getDestination())){
            selectDestinationFilter(submissionsSearchParametersDto.getDestination());
        }
        return SubmissionsPageFactory.getSubmissionsPage();
    }
    @Override
    public ISubmissionsPage expandSearchParameters() {
        if (!searchPagesComponent.isButtonVisible(Button.SEARCH.getName())) {
            searchPagesComponent.clickButton(Button.SEARCH_PARAMETERS.getName());
        }
        return SubmissionsPageFactory.getSubmissionsPage();
    }

    @Override
    public ISubmissionsPage clickSearchButton() {
        searchPagesComponent.clickOnSearchButton();
        WaitUtils.waitForSpinnerToDisappear();
        return SubmissionsPageFactory.getSubmissionsPage();
    }

    @Override
    public ISubmissionsPage clickClearButton() {
        searchPagesComponent.clickOnClearButton();
        WaitUtils.waitForSpinnerToDisappear();
        return SubmissionsPageFactory.getSubmissionsPage();
    }

    @Override
    public ISubmissionsSchedulerOverlay clickNewButton(String caseNumber) {
        parent.$(buttonForCaseInSearchResults(caseNumber, Button.NEW.getName())).shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        JavaScriptFunction.waitForHTML();
        return SubmissionsPageFactory.getSubmissionsSchedulerOverlay();
    }

    @Override
    public IReportOverlay addNewReport(String caseNumber) {
        parent.$(buttonForCaseInSearchResults(caseNumber, Button.NEW.getName())).shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        JavaScriptFunction.waitForHTML();
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public ISubmissionsPage verifyReportWasSuccessfullyCreatedMessage() {
        reportWasSuccessfullyCreatedMessage.shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL);
        return SubmissionsPageFactory.getSubmissionsPage();
    }

    @Override
    public ISubmissionsPage selectICSRSignificantReportFilter(Map items) {
        openIcsrSigninficantPicklist().newSelectItem(items);
        SubmissionsPageFactory.getPicklist(this, parent, UIStrings.SIGNIFICANT_FOR_ICSR_REPORTING).saveSelection();
        return SubmissionsPageFactory.getSubmissionsPage();
    }

    @Override
    public INewPicklist openIcsrSigninficantPicklist() {
        significantForIcsrReportingInput.shouldBe(exist, Duration.ofSeconds(30))
                .click();
        return SubmissionsPageFactory.getPicklist(this, parent, UIStrings.SIGNIFICANT_FOR_ICSR_REPORTING);
    }

    @Override
    public ISubmissionsPage selectDestinationFilter(Map valuesToSelect) {
        openDestinationPicklist().newSelectItem(valuesToSelect);
        SubmissionsPageFactory.getPicklist(this, parent, UIStrings.REPORTING_DESTINATION).saveSelection();
        return SubmissionsPageFactory.getSubmissionsPage();
    }

    @Override
    public INewPicklist openDestinationPicklist() {
        destinationInput.shouldBe(exist, Duration.ofSeconds(30))
                .click();
        return SubmissionsPageFactory.getPicklist(this, parent, UIStrings.REPORTING_DESTINATION);
    }

    @Override
    public ISubmissionsPage switchOnShowAllToggle() {
        if(!(showAllReportsToggle.isSelected()))
            showAllReportsToggle.execute(jsClick());
        return SubmissionsPageFactory.getSubmissionsPage();
    }
}
