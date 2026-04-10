package domain.web.pageobjects.components.caseSubmission;

import com.codeborne.selenide.SelenideElement;

import java.time.LocalDate;


public interface IDatePicker<T> {

    void setDay(LocalDate dateTime);

    T setDate(LocalDate date);

    T setDateInInputField(SelenideElement element , LocalDate date);
    T setDateInInputFieldFormatMMMddYYYY(SelenideElement element , LocalDate date);
}
