package domain.web.pageobjects.pages.salesforce;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class ToastMessage implements IToastMessage {

    private final SelenideElement parent = $("div.toastContent");
    private final SelenideElement toastMessage = parent.$("span.toastMessage");

    @Override
    public void verifyToastMessage(String toastText){
        toastMessage.shouldBe(Condition.visible).shouldHave(Condition.exactText(toastText));
    }
}