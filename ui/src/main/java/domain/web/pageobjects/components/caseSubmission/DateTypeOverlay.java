package domain.web.pageobjects.components.caseSubmission;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import org.openqa.selenium.Keys;

import java.time.LocalDate;

import static com.codeborne.selenide.Selenide.$$x;
import static utils.JavaScriptFunction.jsClick;


public class DateTypeOverlay implements IDateTypeOverlay {

    private final static String DATE_INPUT = ".//input[@type='search']";
    private final static String START_DATE_INPUT = ".//input[@name='work_list_start_date']";
    private final static String END_DATE_INPUT = ".//input[@name='work_list_end_date']";
    private final static String SAVE_BUTTON = ".//button[@title='Save']";
    private final SelenideElement parent = $$x(".//h2").find(Condition.exactText("Date Type")).closest(".slds-modal__container");
    private final SelenideElement localReceiptContainer = parent.$x(".//c-date-type-range-modal[@data-component-id='localReceiptDateRangeModalId']");
    private final SelenideElement localReceiptInput = localReceiptContainer.$x(DATE_INPUT);
    private final SelenideElement localReceiptStartDate = localReceiptContainer.$x(START_DATE_INPUT);
    private final SelenideElement localReceiptEndDate = localReceiptContainer.$x(END_DATE_INPUT);
    private final SelenideElement saveLocalReceipt = localReceiptContainer.$x(SAVE_BUTTON);
    private final SelenideElement centralReceiptContainer = parent.$x(".//c-date-type-range-modal[@data-component-id='centralReceiptDateRangeModalId']");
    private final SelenideElement centralReceiptInput = centralReceiptContainer.$x(DATE_INPUT);
    private final SelenideElement centralReceiptStartDate = centralReceiptContainer.$x(START_DATE_INPUT);
    private final SelenideElement centralReceiptEndDate = centralReceiptContainer.$x(END_DATE_INPUT);
    private final SelenideElement saveCentralReceiptButton = centralReceiptContainer.$x(SAVE_BUTTON);
    private final SelenideElement submissionDateContainer = parent.$x(".//c-date-type-range-modal[@data-component-id='dateSubmittedRangeModalId']");
    private final SelenideElement submissionInput = submissionDateContainer.$x(DATE_INPUT);
    private final SelenideElement submissionStartDate = submissionDateContainer.$x(START_DATE_INPUT);
    private final SelenideElement submissionEndDate = submissionDateContainer.$x(END_DATE_INPUT);
    private final SelenideElement saveSubmissionButton = submissionDateContainer.$x(SAVE_BUTTON);
    private final SelenideElement mdnReceivedDateContainer = parent.$x(".//c-date-type-range-modal[@data-component-id='mdmReceivedDateRangeModalId']");
    private final SelenideElement mdnReceivedInput = mdnReceivedDateContainer.$x(DATE_INPUT);
    private final SelenideElement mdnReceivedStartDate = mdnReceivedDateContainer.$x(START_DATE_INPUT);
    private final SelenideElement mdnReceivedEndDate = mdnReceivedDateContainer.$x(END_DATE_INPUT);
    private final SelenideElement saveMdnReceivedEndButton = mdnReceivedDateContainer.$x(SAVE_BUTTON);
    private final SelenideElement manufacturerReceiptDateContainer = parent.$x(".//c-date-type-range-modal[@data-component-id='manufacturerDateRangeModalId']");
    private final SelenideElement manufacturerReceiptInput = manufacturerReceiptDateContainer.$x(DATE_INPUT);
    private final SelenideElement manufacturerReceiptStartDate = manufacturerReceiptDateContainer.$x(START_DATE_INPUT);
    private final SelenideElement manufacturerReceiptEndDate = manufacturerReceiptDateContainer.$x(END_DATE_INPUT);
    private final SelenideElement saveManufacturerButton = manufacturerReceiptDateContainer.$x(SAVE_BUTTON);
    private final SelenideElement dueDateContainer = parent.$x(".//c-date-type-range-modal[@data-component-id='dueDateRangeModalId']");
    private final SelenideElement dueDateInput = dueDateContainer.$x(DATE_INPUT);
    private final SelenideElement dueDateStartDate = dueDateContainer.$x(START_DATE_INPUT);
    private final SelenideElement dueDateEndDate = dueDateContainer.$x(END_DATE_INPUT);
    private final SelenideElement saveDueDateButton = dueDateContainer.$x(SAVE_BUTTON);
    private final SelenideElement transmittedDateContainer = parent.$x(".//c-date-type-range-modal[@data-component-id='dateTransmittedRangeModalId']");
    private final SelenideElement transmittedInput = transmittedDateContainer.$x(DATE_INPUT);
    private final SelenideElement transmittedStartDate = transmittedDateContainer.$x(START_DATE_INPUT);
    private final SelenideElement transmittedEndDate = transmittedDateContainer.$x(END_DATE_INPUT);
    private final SelenideElement saveTransmittedButton = transmittedDateContainer.$x(SAVE_BUTTON);

    @Override
    public IDateTypeOverlay setLocalReceiptDate(LocalDate startDate, LocalDate endDate){
        localReceiptInput.shouldBe(Condition.visible).click();

        localReceiptStartDate.shouldBe(Condition.visible).execute(jsClick());
        datePicker().setDateInInputFieldFormatMMMddYYYY(localReceiptStartDate, startDate);
        localReceiptStartDate.sendKeys(Keys.TAB);

        localReceiptEndDate.shouldBe(Condition.visible).execute(jsClick());
        datePicker().setDateInInputFieldFormatMMMddYYYY(localReceiptEndDate, endDate);
        localReceiptEndDate.sendKeys(Keys.TAB);

        saveLocalReceipt.shouldBe(Condition.visible).execute(jsClick());
        save();
        return SubmissionsPageFactory.getDateTypeOverlay();
    }

    @Override
    public IDateTypeOverlay setManufacturerReceiptDate(LocalDate startDate, LocalDate endDate){
        manufacturerReceiptInput.shouldBe(Condition.interactable).click();
        manufacturerReceiptStartDate.shouldBe(Condition.interactable).click();
        datePicker().setDate(startDate);
        manufacturerReceiptEndDate.shouldBe(Condition.interactable).click();
        datePicker().setDate(endDate);
        saveManufacturerButton.shouldBe(Condition.interactable).click();
        save();
        return SubmissionsPageFactory.getDateTypeOverlay();
    }

    @Override
    public IDateTypeOverlay setDueDate(LocalDate startDate, LocalDate endDate){
        dueDateInput.shouldBe(Condition.interactable).click();
        dueDateStartDate.shouldBe(Condition.interactable).click();
        datePicker().setDate(startDate);
        dueDateEndDate.shouldBe(Condition.interactable).click();
        datePicker().setDate(endDate);
        saveDueDateButton.shouldBe(Condition.interactable).click();
        save();
        return SubmissionsPageFactory.getDateTypeOverlay();
    }

    @Override
    public IDateTypeOverlay setSubmissionDate(LocalDate startDate, LocalDate endDate){
        submissionInput.shouldBe(Condition.interactable).click();
        submissionStartDate.shouldBe(Condition.interactable).click();
        datePicker().setDate(startDate);
        submissionEndDate.shouldBe(Condition.interactable).click();
        datePicker().setDate(endDate);
        saveSubmissionButton.shouldBe(Condition.interactable).click();
        save();
        return SubmissionsPageFactory.getDateTypeOverlay();
    }

    @Override
    public IDateTypeOverlay setMDNReceivedDate(LocalDate startDate, LocalDate endDate){
        mdnReceivedInput.shouldBe(Condition.interactable).click();
        mdnReceivedStartDate.shouldBe(Condition.interactable).click();
        datePicker().setDate(startDate);
        mdnReceivedEndDate.shouldBe(Condition.interactable).click();
        datePicker().setDate(endDate);
        saveMdnReceivedEndButton.shouldBe(Condition.interactable).click();
        save();
        return SubmissionsPageFactory.getDateTypeOverlay();
    }

    @Override
    public IDateTypeOverlay setTransmittedDate(LocalDate startDate, LocalDate endDate){
        transmittedInput.shouldBe(Condition.interactable).click();
        transmittedStartDate.shouldBe(Condition.interactable).click();
        datePicker().setDate(startDate);
        transmittedEndDate.shouldBe(Condition.interactable).click();
        datePicker().setDate(endDate);
        saveTransmittedButton.shouldBe(Condition.interactable).click();
        save();
        return SubmissionsPageFactory.getDateTypeOverlay();
    }

    @Override
    public IDateTypeOverlay setCentralDate(LocalDate startDate, LocalDate endDate){
        centralReceiptInput.shouldBe(Condition.interactable).click();
        centralReceiptStartDate.shouldBe(Condition.interactable).click();
        datePicker().setDate(startDate);
        centralReceiptEndDate.shouldBe(Condition.interactable).click();
        datePicker().setDate(endDate);
        saveCentralReceiptButton.shouldBe(Condition.interactable).click();
        save();
        return SubmissionsPageFactory.getDateTypeOverlay();
    }


    @Override
    public void save(){
        parent.$$x(".//button[@title='Save']").find(Condition.visible).click();
    }

    private IDatePicker<DateTypeOverlay> datePicker() {
        return SubmissionsPageFactory.getDatePicker(this);
    }
}