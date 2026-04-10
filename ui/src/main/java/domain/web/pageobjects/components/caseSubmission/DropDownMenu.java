package domain.web.pageobjects.components.caseSubmission;

import com.codeborne.selenide.*;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import org.openqa.selenium.Keys;
import utils.SeleniumUtils;
import utils.WaitUtils;

import java.util.List;

import static com.codeborne.selenide.Selenide.$$x;
import static io.opentelemetry.semconv.trace.attributes.SemanticAttributes.FaasDocumentOperationValues.EDIT;
import static org.testng.AssertJUnit.fail;
import static utils.JavaScriptFunction.waitForHTML;


public class DropDownMenu<T> implements IDropDownMenu {

    private final String DELETE = "Delete", NEW = "New";
    private T page;
    private ElementsCollection menuItems, searchedItems;
    private SelenideElement dropDownMenu, searchField;

    public DropDownMenu(SelenideElement parent, T page) {
        this.page = page;
        this.dropDownMenu = parent.$x(".//lightning-button-menu[contains(@class,'slds-is-open')]");
        this.menuItems = $$x(".//*[contains(@class, 'slds-dropdown__item')]");
        this.searchField = dropDownMenu.$x(".//input[@class='slds-input']");
    }

    private void clickOnItem(String item) {
        menuItems.shouldHave(CollectionCondition.sizeGreaterThan(0)).find(Condition.text(item)).scrollIntoView(true).click();
    }

    private SelenideElement getItem(String item) {
        return menuItems.shouldHave(CollectionCondition.sizeGreaterThan(0)).find(Condition.text(item)).$x(".//a");
    }

    @Override
    public T delete() {
        clickOnItem(DELETE);
        return page;
    }

    @Override
    public IDropDownMenu<T> verifyDeleteButtonDisabled() {
        getItem(DELETE).shouldHave(Condition.attribute("aria-disabled", "true"));
        SeleniumUtils.createScreenshot("Verify button is disabled");
        Selenide.sleep(3000);
        getItem(DELETE).sendKeys(Keys.TAB);
        return SubmissionsPageFactory.getDropDownMenu(page, dropDownMenu);
    }

    @Override
    public IDropDownMenu<T> verifyEditButtonDisabled() {
        getItem(EDIT).shouldHave(Condition.attribute("aria-disabled", "true"));
        SeleniumUtils.createScreenshot("Verify button is disabled");
        Selenide.sleep(3000);
        getItem(EDIT).sendKeys(Keys.TAB);
        return SubmissionsPageFactory.getDropDownMenu(page, dropDownMenu);
    }

    @Override
    public IDropDownMenu<T> verifyEditButtonEnabled() {
        getItem(EDIT).shouldHave(Condition.attribute("aria-disabled", "false"));
        SeleniumUtils.createScreenshot("Verify button is enabled");
        Selenide.sleep(3000);
        getItem(EDIT).sendKeys(Keys.TAB);
        return SubmissionsPageFactory.getDropDownMenu(page, dropDownMenu);
    }

    @Override
    public T addNew() {
        clickOnItem(NEW);
        return page;
    }

    @Override
    public T edit() {
        clickOnItem("Edit");
        waitForHTML();
        return page;
    }

    @Override
    public T editList() {
        clickOnItem("Edit List");
        return page;
    }

    @Override
    public T exportXLSX() {
        clickOnItem("Export XLSX");
        WaitUtils.waitForSpinnerToDisappear();
        return page;
    }

    @Override
    public T exportPDF() {
        clickOnItem("Export PDF");
        WaitUtils.waitForSpinnerToDisappear();
        return page;
    }

    @Override
    public T clickOnItemByName(String itemName) {
        clickOnItem(itemName);
        WaitUtils.waitForSpinnerToDisappear();
        return page;
    }

    @Override
    public IDropDownMenu<T> verifyDeleteButtonEnabled() {
        getItem(DELETE).shouldHave(Condition.attribute("aria-disabled", "false"));
        SeleniumUtils.createScreenshot("Verify button is enabled");
        Selenide.sleep(3000);
        getItem(DELETE).sendKeys(Keys.TAB);
        return SubmissionsPageFactory.getDropDownMenu(page, dropDownMenu);
    }

    @Override
    public IDropDownMenu<T> searchWorklist(String woorklist) {
        searchField.shouldBe(Condition.interactable).hover().click();
        searchField.sendKeys(woorklist);
        waitForHTML();
        return SubmissionsPageFactory.getDropDownMenu(page, dropDownMenu);
    }

    @Override
    public void verifyItemsContainsPattern(String item) {
        waitForHTML();
        List<String> items = $$x("//lightning-menu-item//div[contains(@class,'slds-dropdown__item')]//span").shouldHave(CollectionCondition.sizeGreaterThan(0)).filter(Condition.visible).texts();
        items.forEach(itemList -> {
            if(!itemList.contains(item)){
                fail("List of searched items contains extra values" + items);
            }
        });
    }

    @Override
    public void verifyItemNotPresent(String item) {
        menuItems.shouldHave(CollectionCondition.sizeGreaterThanOrEqual(0)).find(Condition.text(item)).shouldNotHave(Condition.exist);
    }

    @Override
    public void verifyIsItemPresent(String item) {
        menuItems.shouldHave(CollectionCondition.sizeGreaterThan(0)).find(Condition.text(item)).shouldHave(Condition.exist);
    }

    @Override
    public Boolean isItemPresent(String item) {
        return menuItems.find(Condition.text(item)).exists();
    }
}
