package domain.web.pageobjects.components;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.Keys;

public abstract class AbstractComponent {

    protected void verifyErrorMessage(SelenideElement element, String message) {
        Assertions.assertThat(element.$x(".//div[@class='slds-form-element__help']").getText())
                .describedAs("Value is not equal")
                .isEqualToIgnoringCase(message);
    }

    protected void verifyRedBorder(SelenideElement element) {
        Assertions.assertThat(element.$x(".//input").getCssValue("border-color"))
                .describedAs("Input should be red")
                .isEqualTo("rgb(194, 57, 52)");
    }

    protected void clearField(SelenideElement element) {
        element.click();
        int length = element.getValue().length();
        for (int i = 0; i < length; i++) {
            Selenide.sleep(100);
            element.sendKeys(Keys.BACK_SPACE);
        }
    }
}