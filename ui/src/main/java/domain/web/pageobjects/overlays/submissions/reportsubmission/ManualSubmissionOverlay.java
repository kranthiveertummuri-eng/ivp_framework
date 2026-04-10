package domain.web.pageobjects.overlays.submissions.reportsubmission;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import com.github.javafaker.Faker;
import domain.web.pageobjects.components.caseSubmission.IDatePicker;
import domain.web.pageobjects.components.caseintake.ILightingCombobox;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.reportsubmission.IReportSubmissionPage;
import helpers.EnvironmentHelper;
import org.openqa.selenium.Keys;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.io.File;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static data.SystemProperties.DRIVER_TYPE;
import static data.enums.casesubmission.reportscheduler.AlertMessages.UNSUCCESSFUL_UPLOAD_SIZE;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getLightingCombobox;

public class ManualSubmissionOverlay extends AbstractOverlay implements IManualSubmissionOverlay {
    private final Faker faker = new Faker();
    private final static String PAGE_TITLE = "Mark for Submission", TRANSMITTED_DATE = "Transmitted Date",
            SUBMISSIONS_DATE ="Submission Date (GMT)",
            SUBMITTED_DATE = "Submitted Date (GMT)", TRANSMISSION_COMMENT = "Submit Notes", SAVE = "Save", CANCEL = "Cancel",
            UPLOAD_FILE = "Upload Files Or drop files", SELECT_ATTACHMENT_TYPE = "Select Attachment Type", DESCRIPTION
            = "Description", UPLOAD_FILES = "Upload Files", UPLOAD_ATTACHMENT = "Upload Attachment", SUCCESS_UPLOAD = "was uploaded", ATTACHMENT = "Attachment", LATE_SUBMISSION = "Late Submission Justification";

    private final SelenideElement parent = $$x(".//h2").find(or("header", Condition.text(PAGE_TITLE), Condition.text(UPLOAD_ATTACHMENT))).closest(".slds-modal__container"),
            transmittedDateDatepicker = parent.$$x(".//legend").find(text(TRANSMITTED_DATE)).parent(),

    attachmentTypeSelector = parent.$$x(".//label").find(text(SELECT_ATTACHMENT_TYPE)).parent(),
            successFileUpload = parent.$$x(".//div").find(text(SUCCESS_UPLOAD)),
            attachmentTypeInput = parent.$$x(".//label").find(text(ATTACHMENT)).parent().$x(".//input"),
            descriptionInput = parent.$$x(".//label").find(text(DESCRIPTION)).parent().$x(".//textarea"),
            lateSubmissionJustification = parent.$$x(".//label").find(text("Late Submission Justification")).parent().$x(".//textarea"),
            descriptionField = parent.$$x(".//label").find(text(DESCRIPTION)).parent(),
            uploadFileInput = parent.$$x(".//label").find(text(UPLOAD_FILES)).parent().$x(".//input"),
            lateSubmissionJustificationTextarea = parent.$$x(".//label").find(text(LATE_SUBMISSION)).parent().$x(".//textarea"),
            attachmentLabel = parent.$$x(".//lightning-input").find(text(ATTACHMENT)).parent(),
            attachmentTypeDropdown = attachmentTypeSelector.$x(".//div[contains(@id,'dropdown-element')]"),
            transmittedDateInput = transmittedDateDatepicker.$("lightning-datepicker").$x(".//input"),

    transmissionCommentTextarea = parent.$$x(".//label").find(exactText(TRANSMISSION_COMMENT)).parent().$x(".//textarea"),
            saveButton = parent.$$x(".//button").find(exactText(SAVE)),
            cancelButton = parent.$$x(".//button").find(exactText(CANCEL)),
            uploadFilesButton = parent.$$x(".//label").find(exactText(UPLOAD_FILE)),
            errorFileUpload = parent.$x(".//div[@class='slds-text-color_error']");

    private final SelenideElement submittedDateDatepicker = parent.$$x(".//label").find(or("Submission",text(SUBMITTED_DATE), text(SUBMISSIONS_DATE))).parent();
    private final SelenideElement submittedDateInput = submittedDateDatepicker.$x(".//input");

    ElementsCollection attachmentTypeDropdownElements = attachmentTypeDropdown.$$x(".//lightning-base-combobox-item");

    @Override
    public IDatePicker<IManualSubmissionOverlay> datePicker() {
        return SubmissionsPageFactory.getDatePicker(this);
    }

    @Override
    public IManualSubmissionOverlay setTransmittedDate(LocalDate transmittedDateValue) {
        transmittedDateInput.click();
        datePicker().setDate(transmittedDateValue);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay setTransmittedDateManually(LocalDate transmittedDateValue) {
        transmittedDateInput.setValue(transmittedDateValue.format(DateTimeFormatter.ofPattern("MMM d, yyyy")));
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay clearTransmittedDate() {
        clearField(transmittedDateInput);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifyMarkForSubmissionOverlayIsAppeared() {
        parent.shouldHave(visible);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifyTransmittedDateRedBorder() {
        verifyRedBorder(transmittedDateDatepicker);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifyTransmittedDateError(String errorMessage) {
        verifyErrorMessage(transmittedDateDatepicker, errorMessage);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay setSubmittedDate(LocalDate submittedDateValue) {
        submittedDateInput.click();
        datePicker().setDateInInputFieldFormatMMMddYYYY(submittedDateInput,submittedDateValue);
        submittedDateInput.sendKeys(Keys.TAB);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay setLateSubmissionJustification(String lateSubmissionJustificationValue) {
        if(lateSubmissionJustification.exists()){
            lateSubmissionJustification.setValue(lateSubmissionJustificationValue);
        }
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifyLateSubmissionJustificationRequired() {
        lateSubmissionJustification.click();
        attachmentTypeSelector.click();
        verifyError(lateSubmissionJustification);

        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay setSubmittedDateManually(LocalDate submittedDateValue) {
        submittedDateInput.setValue(submittedDateValue.format(DateTimeFormatter.ofPattern("MMM d, yyyy")));
        submittedDateInput.sendKeys(Keys.TAB);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public Boolean isLateSubmissionJustificationExist() {
        return lateSubmissionJustification.exists();
    }

    @Override
    public IManualSubmissionOverlay clearSubmittedDate() {
        clearField(submittedDateInput);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifySubmittedDateError(String message) {
        verifyErrorMessage(submittedDateDatepicker, message);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifySubmittedDateRedBorder() {
        verifyRedBorder(submittedDateDatepicker);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay setTransmissionComment(String transmissionCommentValue) {
        transmissionCommentTextarea.setValue(transmissionCommentValue);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IReportSubmissionPage cancel() {
        cancelButton.click();
        return SubmissionsPageFactory.getReportSubmissionPage();
    }

    @Override
    public IReportSubmissionPage save() {
        saveButton.click();
        parent.shouldHave(disappear, Duration.ofSeconds(60));
        return SubmissionsPageFactory.getReportSubmissionPage();
    }

    @Override
    public IManualSubmissionOverlay verifyAddAttachmentSectionExist() {
        uploadFilesButton.shouldHave(exist);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifyUploadAttachmentSectionExist() {
        attachmentTypeSelector.shouldHave(exist);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifyAttachmentTypeIsSelected(String attachmentType) {
        attachmentTypeCombobox().verifySelectedItem(attachmentType);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay selectAttachmentType(String attachmentType) {
        attachmentTypeCombobox().selectItem(attachmentType);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay fillDescription() {
        descriptionInput.setValue(faker.address().cityName());
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay clearDescription() {
        descriptionInput.clear();
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifyDescriptionIsEmpty() {
        descriptionInput.shouldBe(empty);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifySubmittedDateIsEmpty() {
        submittedDateInput.shouldBe(empty);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifySaveButtonState(Boolean isSaveButtonEnable) {
        saveButton.shouldBe(isSaveButtonEnable ? enabled : disabled);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifyAttachmentMarkedAsRequired() {
        attachmentLabel.$x(".//abbr").shouldHave(attribute("title", "required"));
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifySubmittedDateMarkedAsRequired() {
        submittedDateDatepicker.$x(".//abbr").shouldHave(attribute("title", "required"));
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay setAttachmentType(String attachmentType) {
        attachmentTypeCombobox().selectItem(attachmentType);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay uploadFile(File file) {
        if(DRIVER_TYPE.equals("REMOTE")) {
            ((RemoteWebDriver) WebDriverRunner.getWebDriver()).setFileDetector(new LocalFileDetector());
        }
        uploadFileInput.uploadFile(file);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifySuccessUploadFile(File file) {
        successFileUpload.shouldHave(text(file.getName() + " " + SUCCESS_UPLOAD));
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifySubmittedDateDisabled() {
        submittedDateDatepicker.$x(".//input").shouldBe(disabled);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifySubmittedDateVisible() {
        submittedDateDatepicker.shouldHave(Condition.visible);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifyAttachmentTypeDropdownItems(List<String> attachmentTypes) {
        attachmentTypeCombobox().verifyItemsExist(attachmentTypes);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifySubmittedDateIsExist() {
        submittedDateInput.shouldBe(exist);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifyDescriptionFieldIsExist() {
        descriptionField.shouldHave(exist);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifyDescriptionFieldNotExist() {
        descriptionField.shouldNotHave(visible);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifyUploadFieldIsExist() {
        uploadFilesButton.shouldBe(exist);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifyUploadFieldNotExist() {
        uploadFilesButton.shouldNotHave(visible);
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    @Override
    public IManualSubmissionOverlay verifyFileCantBeLoaded() {
        errorFileUpload.shouldHave(text(UNSUCCESSFUL_UPLOAD_SIZE.getMessage()));
        return SubmissionsPageFactory.getManualSubmissionOverlay();
    }

    private ILightingCombobox<IManualSubmissionOverlay> attachmentTypeCombobox() {
        return getLightingCombobox(parent.$x(".//lightning-combobox"), SELECT_ATTACHMENT_TYPE, this);
    }
}