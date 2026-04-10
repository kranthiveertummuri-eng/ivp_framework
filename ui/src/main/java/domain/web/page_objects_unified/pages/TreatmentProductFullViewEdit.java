package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;
import utils.JavaScriptFunction;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.actions;

public class TreatmentProductFullViewEdit implements ITreatmentProductFullViewEdit {
    private final SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]");
    private final SelenideElement treatmentProdxpath = parent.$$("label").findBy(text("Treatment Products")).parent().$x(".//input");

    @Override
    public ITreatmentProductFullViewEdit clearTreatmentProd() {
        treatmentProdxpath.shouldBe(enabled, Duration.ofSeconds(10)).clear();
        return UnifiedPageFactory.getTreatmentProductFullViewEdit();
    }

    @Override
    public ITreatmentProductFullViewEdit searchTreatmentProd(String Prod) {
        selectItem(parent, "Diagnosis", Prod);
        return UnifiedPageFactory.getTreatmentProductFullViewEdit();
    }

    public void selectItem(SelenideElement parent, String comboboxName, String item) {
        SelenideElement comboboxInput = parent.$$x(".//label").find(exactText(comboboxName)).parent().parent().parent().$x(".//input");
        comboboxInput.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        JavaScriptFunction.scrollIntoView(comboboxInput);
        comboboxInput.sendKeys(item);
        Selenide.sleep(300);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
    }
}
