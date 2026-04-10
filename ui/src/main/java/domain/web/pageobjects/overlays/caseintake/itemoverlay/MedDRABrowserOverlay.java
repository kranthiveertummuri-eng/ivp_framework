package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class MedDRABrowserOverlay implements IMedDRABrowserOverlay {

    private final SelenideElement parent = $$("h2").find(exactText("MedDRA Browser")).closest(".modal-container"),
            closeButton = parent.$$x(".//button").findBy(attribute("title", "Close this window")),
            searchButton = parent.$$x(".//button").findBy(attribute("name", "search")),
            selectButton = parent.$$x(".//button").findBy(text("Select")),
            confirmButton = $$("h1").find(ownText("Hierarchy")).closest(".modal-container").$$x(".//button").find(text("Confirm")),
            searchTerm = parent.$x(".//label[text() = 'Search Term']/..//input"),
            hierarchyNameDropdown = parent.$x(".//span[text() = 'Hierarchy Name']/../..//select"),
            encodedSuccess=$x("//span[text()='Encoded successfully.']");


    private final ElementsCollection synonymList = parent.$$x(".//h2[text() = 'SYNONYMS']/..//a");

    @Override
    public IMedDRABrowserOverlay populateSearchTerm(String searchTermValue) {
        searchTerm.setValue(searchTermValue);
        return this;
    }

    public IMedDRABrowserOverlay clickSearchButton() {
        hierarchyNameDropdown.selectOption("ALL");
        searchButton.shouldNotBe(disabled).execute(jsClick());
        waitForHTML();
        return this;
    }

    @Override
    public IMedDRABrowserOverlay selectRecordByID(int i) {
        synonymList.get(i).execute(jsClick());
        selectButton.shouldBe(enabled).execute(jsClick());
        return this;
    }

    @Override
    public String getRecordByID(int i) {
        synonymList.get(i).shouldBe(visible, Duration.ofSeconds(30));
        return synonymList.get(i).getText();
    }

    @Override
    public IMedDRABrowserOverlay clickConfirmButton() {
        confirmButton.shouldBe(visible).execute(jsClick());
        return this;
    }
    @Override
    public IMedDRABrowserOverlay verifyEncodeSuccess() {
        TimeUtils.tryWaitUntil(() -> encodedSuccess.exists(), TimeUtils.TIMEOUT_XXL);
        Assert.assertTrue(encodedSuccess.exists());
        return CaseIntakePageFactory.getMedDRABrowserOverlay();
    }
    @Override
    public IMedDRABrowserOverlay closeBrowser() {
        closeButton.execute(jsClick());
        return this;
    }
}