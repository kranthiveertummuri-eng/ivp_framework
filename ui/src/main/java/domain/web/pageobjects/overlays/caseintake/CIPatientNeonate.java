package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import org.openqa.selenium.Keys;
import utils.LocalizationUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class CIPatientNeonate implements ICIPatientNeonate {

    @Override
    public ICIPatientNeonate clickOnNewButton() {
        SelenideElement gridNewBtn = $x("//*[contains(text(), '" + LocalizationUtils.translate("Neonates") + "')]/ancestor::header//button[@title='"+LocalizationUtils.translate("New")+"']");
        gridNewBtn.shouldBe(visible, Duration.ofSeconds(60)).scrollIntoView(true);
        gridNewBtn.shouldBe(visible, Duration.ofSeconds(60)).execute(jsClick());
        return CaseIntakePageFactory.getPatientNeonate();
    }

    @Override
    public ICIPatientNeonate clickOnSaveButton() {
        SelenideElement saveBtn = $x("//div[contains(@class, 'modal-body')]//button[text()='" + LocalizationUtils.translate("Save") + "']");
        saveBtn.shouldBe(visible, Duration.ofSeconds(40)).click();
        Selenide.sleep(5000);
        return CaseIntakePageFactory.getPatientNeonate();
    }

    @Override
    public ICIPatientNeonate selectWeightUnit(String weightUnit) {

        SelenideElement comboUnitEle = $x(".//*[text()='" + LocalizationUtils.translate("Weight") + " [" + LocalizationUtils.translate("Unit") + "]']/parent::*//input");
        if (weightUnit.length() > 1) {
            comboUnitEle.setValue(weightUnit);
            Selenide.sleep(300);
            actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER, Keys.TAB).build().perform();
        }

        return CaseIntakePageFactory.getPatientNeonate();
    }
}