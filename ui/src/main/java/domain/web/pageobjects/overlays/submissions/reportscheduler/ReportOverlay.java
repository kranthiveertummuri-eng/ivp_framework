package domain.web.pageobjects.overlays.submissions.reportscheduler;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.enums.casesubmission.ReportFields;
import data.models.caseSubmission.ReportModel;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;
import helpers.EnvironmentHelper;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.time.Duration;
import java.util.Objects;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class ReportOverlay implements IReportOverlay {

    SelenideElement parent = $("article." + EnvironmentHelper.ENV.getCSNameSpace() + "ReportsSchedulerModal").closest(".modal-container");
    SelenideElement reportingDestinationDropDown = parent.$$("label").find(Condition.text(ReportFields.REPORTING_DESTINATION.getReportFields())).parent().$x(".//select");
    SelenideElement reportFormDropDown = parent.$$("label").find(Condition.text(ReportFields.REPORT_FORM.getReportFields())).parent().$x(".//select");
    SelenideElement productDropDown = parent.$$("label").find(Condition.text(ReportFields.PRODUCT.getReportFields())).parent().$x(".//select");
    SelenideElement licenseDropDown = parent.$$("label").find(Condition.text(ReportFields.LICENSE_COUNTRY_NUMBER_CATEGORY.getReportFields())).parent().$x(".//select");
    SelenideElement reportTimelineDropDown = parent.$$("label").find(Condition.text(ReportFields.REPORT_TIMELINE.getReportFields())).parent().$x(".//select");
    SelenideElement reportTypeDropDown = parent.$$("label").find(Condition.text(ReportFields.REPORT_TYPE.getReportFields())).parent().$x(".//select");
    SelenideElement approvalRequiredChkBox = parent.$$("label").find(Condition.text(ReportFields.APPROVAL_REQUIRED.getReportFields())).parent().$x(".//input");
    SelenideElement protectConfidentialityChkBox = parent.$$("label").find(Condition.text(ReportFields.PROTECT_CONFIDENTIALITY.getReportFields())).parent().$x(".//input");
    SelenideElement protectBlindedInformationChkBox = parent.$$("label").find(Condition.text(ReportFields.PROTECT_UNBLINDED_INFORMATION.getReportFields())).parent().$x(".//input");
    SelenideElement mrdDateText = parent.$$("div").find(Condition.text(ReportFields.MRD.getReportFields())).parent().$x(".//lightning-formatted-text");
    SelenideElement csrNumberText = parent.$$("label").find(Condition.text(ReportFields.CSR_NUMBER.getReportFields())).parent().$x(".//input");
    SelenideElement versionNumberText = parent.$$("label").find(Condition.text(ReportFields.VERSION_NUMBER.getReportFields())).parent().$x(".//input");
    SelenideElement alertMessage = parent.$x(".//div[@role='alert']");
    SelenideElement saveButton = parent.$$("button").findBy(exactText("Save"));
    SelenideElement saveAndNewButton = parent.$$("button").findBy(exactText("Save & New"));
    SelenideElement cancelButton = parent.$$("button").findBy(exactText("Cancel"));

    SelenideElement errorPopUpCloseButton = $x(".//h2[contains(text(), 'Sorry')]/../..//button[@title='OK']");

    @Override
    public IReportOverlay setReportingDestination(String reportingDestinationToSelect) {
        return selectValue(reportingDestinationDropDown, reportingDestinationToSelect);
    }

    @Override
    public IReportOverlay setReportForm(String reportFormToSelect) {
        return selectValue(reportFormDropDown, reportFormToSelect);
    }

    @Override
    public IReportOverlay setProduct(String productToSelect) {
        return selectValue(productDropDown, productToSelect);
    }

    @Override
    public IReportOverlay selectProductByIndex(int index) {
        return selectValueByIndex(productDropDown, index);
    }

    @Override
    public IReportOverlay setLicenseName(String licenseNameToSelect) {
        return selectValue(licenseDropDown, licenseNameToSelect);
    }

    @Override
    public IReportOverlay selectLicenseByIndex(int index) {
        return selectValueByIndex(licenseDropDown, index);
    }

    @Override
    public IReportOverlay setReportTimeline(String reportTimelineToSelect) {
        return selectValue(reportTimelineDropDown, reportTimelineToSelect);
    }

    @Override
    public IReportOverlay setReportType(String reportTypeToSelect) {
        return selectValue(reportTypeDropDown, reportTypeToSelect);
    }

    @Override
    public IReportOverlay selectApprovalRequired(boolean approvalRequiredState) {
        if (approvalRequiredState && !(approvalRequiredChkBox.isSelected()))
            approvalRequiredChkBox.click(ClickOptions.usingJavaScript());
        else if (!approvalRequiredState && approvalRequiredChkBox.isSelected())
            approvalRequiredChkBox.click(ClickOptions.usingJavaScript());
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay selectProtectConfidentiality(boolean protectConfidentialityState) {
        if (protectConfidentialityState && !(protectConfidentialityChkBox.isSelected()))
            protectConfidentialityChkBox.click(ClickOptions.usingJavaScript());
        else if (!protectConfidentialityState && protectConfidentialityChkBox.isSelected())
            protectConfidentialityChkBox.click(ClickOptions.usingJavaScript());
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportSchedulerCaseList save() {
        saveButton
                .shouldBe(visible, Duration.ofSeconds(30))
                .shouldBe(enabled, Duration.ofSeconds(30))
                .click();
        Selenide.sleep(10000);
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    @Override
    public IReportSchedulerCaseList cancel() {
        cancelButton
                .shouldBe(visible,Duration.ofSeconds(30))
                .click();
        return SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    private IReportOverlay selectValue(SelenideElement element, String value) {
        Select select = new Select(element);
        select.selectByVisibleText(value);
        Selenide.sleep(3000);
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    private String getselectedValue(SelenideElement element) {
        Select select = new Select(element);
        return select.getFirstSelectedOption().getText();
    }

    private IReportOverlay selectValueByIndex(SelenideElement element, int index) {
        Select select = new Select(element);
        select.selectByIndex(index);
        Selenide.sleep(3000);
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay fillReportDetails(ReportModel reportModel) {
        if (Objects.nonNull(reportModel.getDestination()))
            setReportingDestination(reportModel.getDestination());

        if (Objects.nonNull(reportModel.getReportForm()))
            setReportForm(reportModel.getReportForm());

        if (Objects.nonNull(reportModel.getProduct()))
            setProduct(reportModel.getProduct());

        if (Objects.nonNull(reportModel.getLicense()))
            setLicenseName(reportModel.getLicense());
        else
            selectLicenseByIndex(1);

        if (Objects.nonNull(reportModel.getTimeline()))
            setReportTimeline(reportModel.getTimeline());

        if (Objects.nonNull(reportModel.getReportType()))
            setReportType(reportModel.getReportType());

        if (Objects.nonNull(reportModel.getApprovalRequirement()))
            selectApprovalRequired(reportModel.getApprovalRequirement());

        if (Objects.nonNull(reportModel.getProtectConfidentiality()))
            selectProtectConfidentiality(reportModel.getProtectConfidentiality());

        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay verifyFieldValuesInReportModal(ReportModel reportModel) {
        if (Objects.nonNull(reportModel.getDestination()))
            Assert.assertEquals(reportModel.getDestination(), getselectedValue(reportingDestinationDropDown));

        if (Objects.nonNull(reportModel.getReportForm()))
            Assert.assertEquals(reportModel.getReportForm(), getselectedValue(reportFormDropDown));

        if (Objects.nonNull(reportModel.getProduct()))
            Assert.assertEquals(reportModel.getProduct(), getselectedValue(productDropDown));

        if (Objects.nonNull(reportModel.getLicense()))
            Assert.assertEquals(reportModel.getLicense(), getselectedValue(licenseDropDown));

        if (Objects.nonNull(reportModel.getTimeline()))
            Assert.assertEquals(reportModel.getTimeline(), getselectedValue(reportTimelineDropDown));

        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay verifyMrdDate(String expectedMrdDate) {
        mrdDateText
                .shouldBe(visible, Duration.ofSeconds(30))
                .shouldHave(text(expectedMrdDate));
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay verifyCsrNumber(String expectedCsrNumber) {
        csrNumberText
                .shouldBe(visible, Duration.ofSeconds(30))
                .shouldHave(attribute("value", expectedCsrNumber));
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay verifyVersionNumber(String expectedVersionNumber) {
        versionNumberText
                .shouldBe(visible, Duration.ofSeconds(30))
                .shouldHave(attribute("value", expectedVersionNumber));
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay verifyProtectConfidentiality(Boolean expectedState) {
        if (expectedState) {
            protectConfidentialityChkBox.shouldBe(selected);
        } else {
            protectConfidentialityChkBox.shouldNotBe(selected);
        }
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay verifyApprovalRequired(Boolean expectedState) {
        if (expectedState) {
            approvalRequiredChkBox.shouldBe(selected);
        } else {
            approvalRequiredChkBox.shouldNotBe(selected);
        }
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay verifyProtectConfidentialityEnabled(Boolean expectedEnableState) {
        if (expectedEnableState) {
            protectConfidentialityChkBox.shouldBe(enabled);
        } else {
            protectConfidentialityChkBox.shouldNotBe(enabled);
        }
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay verifySaveButtonState(Boolean expectedButtonState) {
        if(expectedButtonState)
            saveButton.shouldBe(enabled);
        else
            saveButton.shouldNotBe(enabled);
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public String getMrd() {
        return mrdDateText
                .shouldBe(visible, Duration.ofSeconds(30))
                .getText();
    }

    @Override
    public IReportOverlay verifyWarningAlert(String expectedAlert) {
        alertMessage
                .shouldBe(visible, Duration.ofSeconds(30))
                .shouldHave(text(expectedAlert));
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay verifyWarningAlert() {
        alertMessage
                .shouldBe(visible, Duration.ofSeconds(30));
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay verifyWarningAlertNotExists() {
        alertMessage
                .shouldNotBe(visible, Duration.ofSeconds(30));
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay verifySaveButtonExists() {
        saveButton.shouldBe(exist,Duration.ofSeconds(30));
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay verifyCancelButtonExists() {
        cancelButton.shouldBe(exist,Duration.ofSeconds(30));
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay verifyProtectBlindedInformationEnabled(Boolean expectedEnableState) {
        if (expectedEnableState) {
            protectBlindedInformationChkBox.shouldBe(enabled);
        } else {
            protectBlindedInformationChkBox.shouldNotBe(enabled);
        }
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }

    @Override
    public IReportOverlay verifyProtectBlindedInformation(Boolean expectedState) {
        if (expectedState) {
            protectBlindedInformationChkBox.shouldBe(selected);
        } else {
            protectBlindedInformationChkBox.shouldNotBe(selected);
        }
        return SubmissionsPageFactory.getWrappedReportOverlay();
    }
}
