package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.SystemProperties;
import data.picklists.CountrySnowflake;
import domain.web.pageobjects.overlays.IntakeForm.IProductSectionOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.support.ui.Select;
import utils.JavaScriptFunction;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static org.assertj.core.api.Assertions.assertThat;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class CPDBrowserOverlay implements ICPDBrowserOverlay {

    private final SelenideElement parent = $$("h1").find(exactText("Company Product Dictionary Browser")).closest(".modal-container"),
            closeButton = parent.$$x(".//button").findBy(attribute("title", "Close this window")),
            searchButton = parent.$$x(".//button").findBy(text("Search")),
            selectButton = parent.$$x(".//button").findBy(text("Select")),
            countryInput = parent.$$("input").findBy(attribute("placeholder", "Search Country")),
            nameTypeDropdown = parent.$x(".//span[text() = 'Name Type']/../..//select");
    SelenideElement executeSearch_Btn = $x("//div[contains(@id,'content_')]//button[contains(text(),'Search')]");
    SelenideElement select_Btn = $x(".//button[text()='Select']");
    SelenideElement encodeSuccessMessage = $("span.toastMessage.forceActionsText");
    SelenideElement cpdBrowserSearchSectionParent = $x("//article[@data-aura-class=\"" + SystemProperties.CORE_PACKAGE + "CPDSearchPanel " + SystemProperties.CORE_PACKAGE + "CPDBrowser\"]");
    SelenideElement selectNameType_Txt = cpdBrowserSearchSectionParent.$$("label").find(text("Name Type")).parent().$x(".//select");

    private final ElementsCollection radioButtonList = parent.$$x(".//input[@type = 'radio']");

    @Override
    public ICPDBrowserOverlay verifyCountryFilled(CountrySnowflake expectedCountry) {
        assertThat(countryInput.getValue()).isEqualTo(expectedCountry.getLabelLocalized());
        return CaseIntakePageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay clickSearchBtn(String nameType) {
        nameTypeDropdown.selectOption(nameType);
        searchButton.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay selectFirstRecord() {
        radioButtonList.get(0).execute(jsClick());
        selectButton.shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getCPDBrowserOverlay();
    }

    @Override
    public IProductOverlay closeBrowser() {
        closeButton.execute(jsClick());
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public ICPDBrowserOverlay executeBrowserSearch() {
        executeSearch_Btn.shouldBe(visible).shouldBe(enabled, Duration.ofSeconds(40)).execute(jsClick());
        return CaseIntakePageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay selectFirstProductWithName(String productName) {
        $x("(//lightning-base-formatted-text[contains(text(),'" + productName + "')]/ancestor::th)[1]/..//span[@class=\"slds-form-element__label slds-assistive-text\"]")
                .shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPDBrowserOverlay clickSelectBtn() {
        select_Btn.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        JavaScriptFunction.scrollIntoView(select_Btn);
        select_Btn.execute(jsClick());
        encodeSuccessMessage.shouldBe(visible, Duration.ofSeconds(15));
        Selenide.sleep(5000);
        return CaseIntakePageFactory.getCPDBrowserOverlay();
    }

    @Override
    public IProductSectionOverlay clickConfirmSelectionBtn() {
        // selectConfirmation_Btn.shouldBe(visible,Duration.ofSeconds(10)).shouldBe(enabled,Duration.ofSeconds(10)).execute(jsClick());
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public ICPDBrowserOverlay selectNameTypeDropdown(String nameType) {
        cpdBrowserSearchSectionParent.shouldBe(visible, Duration.ofSeconds(50));
        Select selectIntakeStatusData = new Select(selectNameType_Txt);
        selectIntakeStatusData.selectByVisibleText(nameType);
        return CaseIntakePageFactory.getCPDBrowserOverlay();
    }

}