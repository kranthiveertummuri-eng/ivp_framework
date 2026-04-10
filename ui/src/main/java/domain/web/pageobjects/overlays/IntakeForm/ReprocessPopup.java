package domain.web.pageobjects.overlays.IntakeForm;

import com.codeborne.selenide.*;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.LocalizationUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;

public class ReprocessPopup implements IReprocessPopup {
    SelenideElement parent = $x(".//div[@class='slds-modal__container ']");
    SelenideElement okButton = parent.$x(".//button[text()='"+ LocalizationUtils.translate("OK") +"']");


    @Override
    public IReprocessPopup clickOnOKButton() {
        okButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20));
        okButton.execute(jsClick());
        return CaseIntakePageFactory.getReprocessPopup();    }
}