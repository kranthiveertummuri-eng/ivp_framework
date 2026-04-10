package domain.web.pageobjects.pages.submissions.reportsubmission;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseSubmission.ISearch;
import domain.web.pageobjects.overlays.submissions.reportsubmission.IICSRAttachmentSelectionConfirmationOverlay;
import domain.web.pageobjects.overlays.submissions.reportsubmission.IManualSubmissionOverlay;
import domain.web.pageobjects.overlays.submissions.reportsubmission.INoSubmissionOverlay;
import domain.web.pageobjects.overlays.submissions.reportsubmission.ISubmitJustificationOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerTableCases;
import helpers.EnvironmentHelper;
import utils.SeleniumUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.CollectionCondition.itemWithText;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static domain.web.pageobjects.pages.SubmissionsPageFactory.getReportSchedulerTableCases;
import static domain.web.pageobjects.pages.SubmissionsPageFactory.getReportSubmissionPage;


public class ReportSubmissionPage implements IReportSubmissionPage {
    private final static String CASE_NUMBER_PREF = "Case Number: ";

    private final SelenideElement parent = $(
            "section." + EnvironmentHelper.ENV.getCSNameSpace() + "SubmissionsTabLayout"),
            manualSubmissionButton =  parent.$x(".//span[contains(text(), 'Manual Submission')]").ancestor("a"),
            emailSubmissionButton =  parent.$x(".//span[contains(text(), 'Email Submission')]").ancestor("a"),

            settingsButton = parent.$x(".//span[contains(text() ,'Settings')]").closest("button"),
            submitButton = parent.$x(".//span[contains(text(), 'Electronic Submission')]").ancestor("a"),
            noSubmitButton = parent.$x(".//span[contains(text(), 'No Submission Required')]").ancestor("a"),
            resubmitButton = $x(".//span[text()='Resubmit']"),
            confirmResubmission = $x(".//h2[contains(text(),'Resubmit')]").parent().parent().$x(".//button[text()='Yes']");

    private final ElementsCollection cases = parent.$$("article." + EnvironmentHelper.ENV.getCSNameSpace() + "CaseCardView h3");
    private final ElementsCollection submissionPathwayItems = parent.$$(".slds-dropdown ul li span");

    @Override
    public ISearch<IReportSubmissionPage> search() {
        return SubmissionsPageFactory.getSearch(getReportSubmissionPage(this), parent);
    }

    @Override
    public IReportSubmissionPage verifyManualSubmissionButtonState(boolean isButtonDisabled) {
        openSettingsButton();
        manualSubmissionButton.shouldHave(isButtonDisabled ? attribute("aria-disabled", "true") : attribute("aria-disabled", "false"));
        SeleniumUtils.createScreenshot("Verify Manual Submission Button State. Expected - isButtonDisabled - " + isButtonDisabled);
        openSettingsButton();
        return getReportSubmissionPage();
    }

    @Override
    public IReportSubmissionPage verifyNoSubmitButtonState(boolean isButtonDisabled) {
        noSubmitButton.shouldHave(isButtonDisabled ? attribute("aria-disabled", "false") : attribute("aria-disabled", "true"));
        return getReportSubmissionPage();
    }

    @Override
    public IReportSubmissionPage verifyElectronicSubmitButtonState(boolean isButtonDisabled) {
        openSettingsButton();
        submitButton.shouldHave(isButtonDisabled ? attribute("aria-disabled", "true") : attribute("aria-disabled", "false"));
        SeleniumUtils.createScreenshot("Verify Electronic Submit Button State. Expected - isButtonDisabled - " + isButtonDisabled);
        openSettingsButton();
        return getReportSubmissionPage();
    }

    @Override
    public IReportSubmissionPage verifyEmailSubmissionButtonState(boolean isButtonDisabled) {
        openSettingsButton();
        emailSubmissionButton.shouldHave(isButtonDisabled ? attribute("aria-disabled", "true") : attribute("aria-disabled", "false"));
        SeleniumUtils.createScreenshot("Verify Email Submission Button State. Expected - isButtonDisabled - "+ isButtonDisabled);
        openSettingsButton();
        return getReportSubmissionPage();
    }

    @Override
    public IReportSubmissionPage verifyButtonMissed(String buttonName) {
        openSettingsButton();
        submissionPathwayItems.forEach(b -> b.shouldNotHave(exactText(buttonName)));
        return getReportSubmissionPage();
    }

    @Override
    public IReportSubmissionPage verifyButtonExist(String buttonName) {
        submissionPathwayItems.shouldHave(itemWithText(buttonName));
        return getReportSubmissionPage();
    }


    @Override
    public IManualSubmissionOverlay openSettingsButton() {
        settingsButton.shouldBe(visible).click();
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IReportSubmissionPage openSettingsButtonNew() {
        settingsButton.shouldBe(visible).click();
        return SubmissionsPageFactory.getReportSubmissionPage();
    }

    @Override
    public IManualSubmissionOverlay manualSubmit() {
        openSettingsButton();
        manualSubmissionButton.click();
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IReportSubmissionPage resubmitReport() {
        openSettingsButton();
        resubmitButton
                .shouldBe(visible, Duration.ofSeconds(30))
                .shouldBe(enabled, Duration.ofSeconds(30))
                .click();
        confirmResubmission
                .shouldBe(visible, Duration.ofSeconds(30))
                .shouldBe(enabled, Duration.ofSeconds(30))
                .click();
        Selenide.sleep(15000);
        return SubmissionsPageFactory.getReportSubmissionPage();
    }

    @Override
    public IICSRAttachmentSelectionConfirmationOverlay emailSubmission() {
        openSettingsButton();
        emailSubmissionButton.click();
        return SubmissionsPageFactory.getICSRAttachmentSelectionConfirmationOverlay();
    }

    @Override
    public ISubmitJustificationOverlay submit() {
        openSettingsButton();
        submitButton.shouldHave(enabled).click();
        return SubmissionsPageFactory.getSubmitJustificationOverlay();
    }

    @Override
    public INoSubmissionOverlay noSubmit() {
        openSettingsButton();
        noSubmitButton.click();
        return SubmissionsPageFactory.getNoSubmissionOverlay();
    }

    @Override
    public IReportSubmissionPage verifySubmitButtonDisabled() {
        openSettingsButton();
        submitButton.shouldHave(Condition.attribute("aria-disabled", "true"));
        return getReportSubmissionPage();
    }

    @Override
    public IReportSchedulerTableCases<IReportSubmissionPage> reportSubmissionTableCases() {
        return getReportSchedulerTableCases(getReportSubmissionPage(this), parent);
    }

    @Override
    public INoSubmissionOverlay getNoSubmissionOverlay() {
        return SubmissionsPageFactory.getNoSubmissionOverlay();
    }

    @Override
    public INoSubmissionOverlay verifyAlertMessage(String message) {
        $(".toastContainer .toastMessage").shouldHave(visible).shouldHave(text(message));
        return SubmissionsPageFactory.getNoSubmissionOverlay();
    }

    @Override
    public List<String> getCases() {
        List<String> casesList = new ArrayList<>();
        cases.texts().forEach(c -> casesList.add(c.replaceAll(CASE_NUMBER_PREF, "")));
        return casesList;
    }
}