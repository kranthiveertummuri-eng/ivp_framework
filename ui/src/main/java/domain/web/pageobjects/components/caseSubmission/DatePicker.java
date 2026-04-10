package domain.web.pageobjects.components.caseSubmission;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.AbstractComponent;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.FormatStyle;
import java.util.Locale;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$x;
import static org.assertj.core.api.Assertions.assertThat;
import static utils.JavaScriptFunction.jsClick;


public class DatePicker<T> extends AbstractComponent implements IDatePicker {

    private T page;
    private SelenideElement parent = $x(".//*[@class='slds-datepicker slds-dropdown slds-dropdown_left']"),
            nextMonthButton = parent.$x(".//button[@title='Next Month']"), previousMonthButton = parent.$x(
            ".//button[@title='Previous Month']"), currentMonthLabel = parent.$("h2.slds-align-middle"), yearSelect
            = parent.$x(".//select[@class='slds-select']");
    private ElementsCollection dayCells = parent.$$("td"), option = yearSelect.$$("option");

    public DatePicker(T page) {
        this.page = page;
    }

    public T setDate(LocalDate date) {
        setYear(date);
        setMonth(date);
        setDay(date);
        return page;
    }

    @Override
    public Object setDateInInputField(SelenideElement element, LocalDate date) {
        String inputDate = date.format(new DateTimeFormatterBuilder().parseCaseInsensitive().appendPattern("dd-MMM-uuuu").toFormatter(Locale.US))
                .replaceAll("-","")
                .replaceAll(":","")
                .replaceAll(" ","");

        element.clear();
        element.sendKeys(inputDate);

        return page;
    }

    @Override
    public Object setDateInInputFieldFormatMMMddYYYY(SelenideElement element, LocalDate date) {
        String inputDate = date.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));

        element.clear();
        element.sendKeys(inputDate);

        return page;
    }

    private void setYear(LocalDate dateTime) {
        yearSelect.execute(jsClick());
        option.find(exactText(Integer.toString(dateTime.getYear()))).click();
//        yearSelect.click()Integer.toString(dateTime.getYear());
    }

    private void setMonth(LocalDate dateTime) {
        String currentMonth = currentMonthLabel.getText().toUpperCase();
        int monthToSelect = dateTime.getMonthValue();
        var difference = Month.valueOf(currentMonth).getValue() - monthToSelect;
        if (difference > 0) {
            for (int i = 0; i < difference; i++) {
                previousMonthButton.execute(jsClick());
            }
        }
        if (difference < 0) {
            for (int i = difference; i < 0; i++) {
                nextMonthButton.execute(jsClick());
            }
        }
        assertThat(monthToSelect).describedAs("Month should be set to datapicker")
                .isEqualTo(Month.valueOf(currentMonthLabel.getText().toUpperCase()).getValue());
    }

    public void setDay(LocalDate dateTime) {
        dayCells.find(attribute("data-value", dateTime.format(DateTimeFormatter.ISO_LOCAL_DATE))).execute(jsClick());
    }

    public void verifyCellDisabled(LocalDate dateTime) {
        dayCells.find(attribute("data-value", dateTime.format(DateTimeFormatter.ISO_LOCAL_DATE)))
                .shouldHave(attribute("aria-disabled", "true"));
    }
}