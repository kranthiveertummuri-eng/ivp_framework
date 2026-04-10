package domain.web.pageobjects.pages.vigilanceAdminApp;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import data.enums.salesforce.SfAppName;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.VigilanceAdminAppPageFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import utils.TimeUtils;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.CollectionCondition.containExactTextsCaseSensitive;
import static com.codeborne.selenide.CollectionCondition.exactTexts;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.JavaScriptFunction.jsClick;

public class AdminConsolePage implements IAdminConsolePage {

    private final SelenideElement parent = $x("//span[text()='" + SfAppName.VIGILANCE_ADMIN.getValue() + "']/following::app_flexipage-lwc-app-flexipage-internal");
    private final SelenideElement productConfigAllRecordsGrid = parent.$x(".//span[text()='Product - Config']/ancestor::div[contains(@aria-label,'All Records')]");
    private final SelenideElement licenseConfigAllRecordsGrid = parent.$x(".//span[text()='License - Config']/ancestor::div[contains(@aria-label,'All Records')]");
    private final SelenideElement codelistConfigAllRecordsGrid = parent.$x(".//span[text()='Object - Config']/ancestor::div[contains(@aria-label,'All Records')]");
    private final SelenideElement userSecurityConfigurationHeader = parent.$x(".//span[text()='IVP User Security Configuration']");
    private final SelenideElement combinationConfigAllRecordsGrid = parent.$x(".//span[text()='Combination - Config']/ancestor::div[contains(@aria-label,'All Records')]");
    private final SelenideElement partyConfigAllRecordsGrid = parent.$x(".//span[text()='Party - Config']/ancestor::div[contains(@aria-label,'All Records')]");
    private final SelenideElement projectConfigAllRecordsGrid = parent.$x(".//span[text()='Project - Config']/ancestor::div[contains(@aria-label,'All Records')]");
    private final SelenideElement studyConfigAllRecordsGrid = parent.$x(".//span[text()='Study - Config']/ancestor::div[contains(@aria-label,'All Records')]");
    private final SelenideElement newButton = parent.$x(".//div[@title='New']");
    private final SelenideElement globalSearchTextBox = $x(".//button[contains(@aria-label,'Search')]");
    private final SelenideElement globalSearchComboBox = $x(".//lightning-base-combobox");
    private final SelenideElement setupGearIcon = $(".setupGear a");
    private final SelenideElement setupDropdownOption = $x("//a[@title='Setup']");
    private final SelenideElement viewButton = parent.$x(".//table[contains(@aria-label,'All Records')]/thead//th[@title='View/Edit']//a");
    private final SelenideElement allRecordsLink = parent.$x(".//a[@title='All Records']");
    private final SelenideElement clickLocalSearchFieldProduct = parent.$x(".//input[contains(@id,'input-') and contains(@type,'search')]");
    private final SelenideElement objectConfigAllRecordsGrid = parent.$x(".//span[text()='Object - Config']/ancestor::div[contains(@aria-label,'All Records')]");
    private final SelenideElement appLauncherButton = $x("//div[@class='appLauncher slds-context-bar__icon-action']/button/div/div");

    private final SelenideElement searchAppsAndItemsField = $x("//div[@part='input-container']/input[contains(@type,'search')]");
    public String getRecordText;

    @Override
    public IAdminConsolePage openDropdownList(String dropdownName) {
        SelenideElement dropdownArrow = $x("//lightning-tree-item[@aria-label='" + dropdownName + "']/div/button");
        dropdownArrow.shouldBe(visible, Duration.ofSeconds(20)).click();
        dropdownArrow.shouldHave(Condition.attribute("title", "Collapse Tree Branch"));
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage clickOnDropdownOption(String optionName) {
        SelenideElement dropdownOption = $x("//span[@title='" + optionName + "']");
        dropdownOption.scrollIntoView(true).click();
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage verifyThatProductConfigAllRecordsGridDisplayed() {
        productConfigAllRecordsGrid.shouldBe(visible);
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }


    @Override
    public IAdminConsolePage verifyThatLicenseConfigAllRecordsGridDisplayed() {
        licenseConfigAllRecordsGrid.shouldBe(visible, Duration.ofSeconds(15));
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage verifyThatUserSecurityConfigurationPageDisplayed() {
        userSecurityConfigurationHeader.shouldBe(visible, Duration.ofSeconds(15));
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage verifyThatCodelistConfigAllRecordsGridDisplayed() {
        codelistConfigAllRecordsGrid.shouldBe(visible, Duration.ofSeconds(15));
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage verifyThatPartyConfigAllRecordsGridDisplayed() {
        partyConfigAllRecordsGrid.shouldBe(visible, Duration.ofSeconds(20));
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage verifyThatCombinationConfigAllRecordsGridDisplayed() {
        combinationConfigAllRecordsGrid.shouldBe(visible);
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }


    @Override
    public IAdminConsolePage verifyThatProjectConfigAllRecordsGridDisplayed() {
        projectConfigAllRecordsGrid.shouldBe(visible);
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage verifyThatStudyConfigAllRecordsGridDisplayed() {
        studyConfigAllRecordsGrid.shouldBe(visible);
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage openConfigRecord(String configName) {
        SelenideElement configRecord = parent.$x(".//a[@title='" + configName + "']");
        TimeUtils.tryWaitUntil(configRecord::isDisplayed, TimeUtils.TIMEOUT_XL);
        if (!configRecord.isDisplayed()) {
            parent.$x(".//span[@title='View/Edit']/ancestor::a").execute(jsClick());
        }
        parent.$x(".//a[@title='" + configName + "']").shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage verifyGlobalSearchTextBoxPresence() {
        globalSearchTextBox.shouldBe(visible);
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage clickGlobalSearchTextBox() {
        SelenideElement sorryToInterruptPopUpOkButton = $x("//h2[text()='Sorry to interrupt']/parent::div/following-sibling::div[2]/button");
        if (sorryToInterruptPopUpOkButton.isDisplayed()) {
            sorryToInterruptPopUpOkButton.click();
        }
        globalSearchTextBox.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        verifyGlobalSearchComboBoxIsDisplayed();
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage verifyGlobalSearchComboBoxIsDisplayed() {
        globalSearchComboBox.shouldBe(visible);
        System.out.println(globalSearchComboBox.getText());
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }


    @Override
    public IAdminConsolePage searchSearchableFieldAndVerifyRecordVisibility(String type, String fieldValue) {
        SelenideElement globalSearchInputField = $x(".//div[@class='slds-combobox_object-switcher slds-combobox-addon_start forceSearchInputEntitySelector']/following-sibling::lightning-input//input");
        globalSearchInputField.execute(jsClick());
        SelenideElement globalSearchRecordTypeInputField = $x(".//div[@class='slds-combobox_object-switcher slds-combobox-addon_start forceSearchInputEntitySelector']//input");
        globalSearchRecordTypeInputField.execute(jsClick());
        actions().sendKeys(Keys.DELETE).perform();
        Selenide.sleep(1000);
        globalSearchRecordTypeInputField.setValue(type);
        Selenide.sleep(1000);
        SelenideElement dropdownOption = $x("//lightning-base-combobox-item//lightning-base-combobox-formatted-text[@title='" + type + "']");
        dropdownOption.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        globalSearchRecordTypeInputField.shouldHave(value(type));
        globalSearchInputField.setValue(fieldValue);
        SelenideElement foundRecord = $("search_dialog-instant-results-list");
        foundRecord.shouldBe(visible, Duration.ofSeconds(10));
        actions().sendKeys(Keys.ENTER).perform();
        SelenideElement expectedSection = $x("//div[@aria-label='" + type + "||List View']");
        if (!expectedSection.isDisplayed()) {
            $x("//div[@data-aura-class=\"forceSearchAssistant\"]/button").shouldBe(visible).click();
            Selenide.sleep(1000);
            actions().sendKeys(Keys.ENTER).perform();
        }
        expectedSection.shouldBe(visible, Duration.ofSeconds(20));
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage searchNonSearchableFieldAndVerifyRecordNonVisiblity(String type, String fieldValue) {
        SelenideElement globalSearch = $x(".//div[@class='slds-combobox_object-switcher slds-combobox-addon_start forceSearchInputEntitySelector']/following-sibling::lightning-input//input");
        globalSearch.setValue(fieldValue);
        actions().sendKeys(Keys.ENTER).perform();
        $x("//div[@aria-label='" + type + "||List View']").shouldNotBe(visible, Duration.ofSeconds(20));
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    public IAdminConsolePage verifyOptionsInDropdown(String dropdownName, String... optionNames) {
        Selenide.sleep(8000);
        parent.$$x(".//lightning-tree-item[@aria-label='" + dropdownName + "']//a/span[not(contains(text(),'" + dropdownName + "'))]")
                .filter(visible).shouldHave(containExactTextsCaseSensitive(optionNames));
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    public IAdminConsolePage verifyAllColumnNamesForRecord(String recordName, String... columnNames) {
        parent.$$x(".//span[contains(text(),'" + recordName + "')]/ancestor::div[contains(@aria-label,'" + recordName + "')]//a[contains(@class,'toggle')]/span[@title]")
                .filter(visible).shouldHave(exactTexts(columnNames));
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    public IAdminConsolePage verifyDescriptionColumnPresenceForStudyConfig() {
        parent.$x(".//span[contains(text(),'Study - Config')]/ancestor::div[contains(@aria-label,'Study - Config')]//th//span[text()='Description']").shouldBe(visible);
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    public IAdminConsolePage verifyApprovalNameColumnPresenceForStudyLicenseConfig() {
        $x(".//h1[contains(text(),'Study License - Config')]/ancestor::div[contains(@aria-label,'Study License - Config')]//span[text()='Approval Name']").shouldBe(visible);
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage verifyAndClickGlobalSearchComboBox() {
        SelenideElement globalSearchComboBoxText_Box = $x("//lightning-base-combobox//input");
        Selenide.sleep(10000);
        globalSearchComboBoxText_Box.shouldBe(visible);
        actions().click(globalSearchComboBoxText_Box).perform();
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public String getRecordName(int row) {
        SelenideElement recordName = parent.$x(".//table[contains(@aria-label,'All Records')]/tbody/tr[" + row + "]/th[1]");
        return recordName.getText();
    }

    @Override
    public IAdminConsolePage clickOnViewButton() {
        viewButton.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public int getTableCount() {
        List<SelenideElement> numberOfRows = parent.$$x(".//div[@aria-label='All Records|License - Config|List View']//table[@aria-label='All Records']/tbody/tr/td[1]");
        return numberOfRows.size();
    }

    @Override
    public IAdminConsolePage searchForRecordInLocalSearchField(String Value) {
        clickLocalSearchFieldProduct.shouldBe(visible, Duration.ofSeconds(5));
        clickLocalSearchFieldProduct.click();
        clickLocalSearchFieldProduct.clear();
        clickLocalSearchFieldProduct.setValue(Value);
        clickLocalSearchFieldProduct.sendKeys(Keys.ENTER);
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage openRecordByName(String colName, String value) {
        Selenide.sleep(5000);
        var headers = $$x("//thead/tr//th");
        int i = -1;
        for (var header : headers) {
            var headerName = header.lastChild().text();
            i++;
            if (headerName.contains(colName)) {
                break;
            }
        }

        var recordNames = $$x("//tbody/tr/th[" + i + "]/span/span//a");

        for (var recordName : recordNames) {
            var actualRecordName = recordName.text();
            if (actualRecordName.equalsIgnoreCase(value)) {
                recordName.sendKeys(Keys.ENTER);
            }
        }
        return this;
    }


    public IAdminConsolePage clearLocalSearch() {
        var spnSelectedView = $x("//span[contains(@class, 'selectedListView')]").text();
        Assert.assertTrue(spnSelectedView != "");
        var txtSearchBox = $x(".//input[contains(@aria-label,'Search " + spnSelectedView + " list view.') and contains(@type,'search')]");
        txtSearchBox.shouldBe(visible, Duration.ofSeconds(5));
        txtSearchBox.clear();
        txtSearchBox.sendKeys(Keys.ENTER);
        return this;
    }

    public IAdminConsolePage refreshLocalSearch() {

        return this;
    }

    public IAdminConsolePage localSearch(String value) {
        var spnSelectedView = $x("//span[contains(@class, 'selectedListView')]").text();
        Assert.assertTrue(spnSelectedView != "");
        var txtSearchBox = $x(".//input[contains(@aria-label,'Search " + spnSelectedView + " list view.') and contains(@type,'search')]");
        txtSearchBox.shouldBe(visible, Duration.ofSeconds(5));
        txtSearchBox.clear();
        txtSearchBox.sendKeys(value);
        txtSearchBox.sendKeys(Keys.ENTER);
        return this;
    }

    @Override
    public IAdminConsolePage selectListview(String listviewName) {
        JavascriptExecutor js = (JavascriptExecutor) WebDriverRunner.getWebDriver();
        var spnSelectedView = $x("//span[contains(@class, 'selectedListView')]").text();
        if (spnSelectedView.equalsIgnoreCase(listviewName)) {
            return this;
        }
        var btnSelectView = $x("//span[contains(@class,'triggerLinkText selectedListView')]/../../..//button");
        btnSelectView.sendKeys(Keys.ENTER);
        var view = $x("//div[contains(@class, 'listViewPickerPanel')]//a//span[text()='All']");
        view.click();
        var selectedListView = $x("//span[contains(@class, 'selectedListView')]").should(appear);
        Assert.assertTrue(selectedListView.text().equalsIgnoreCase(listviewName));
        return this;
    }

    @Override
    public String selectProductAndClick(int row) {
        Selenide.sleep(5000);
        SelenideElement recordName = $x("//tbody/tr[" + row + "]/td/following-sibling::th/span/a[contains(text(),'PRD')]");
        recordName.shouldBe(visible, Duration.ofSeconds(10));
        this.getRecordText = recordName.getText();
        System.out.println(getRecordText);
        recordName.sendKeys(Keys.ENTER);
        return getRecordText;
    }

    @Override
    public IAdminConsolePage selectLicenceRecordForClick(int row) {
        Selenide.sleep(5000);
        SelenideElement recordName = $x("//tbody/tr[" + row + "]/td/following-sibling::th/span/a[contains(text(),'LIC')]");
        recordName.shouldBe(visible, Duration.ofSeconds(10));
        recordName.sendKeys(Keys.ENTER);
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public String getNameOfLicenseConfigRecordWithType(String licenseConfigRecordType) {
        SelenideElement recordName = parent.$x(".//span[text()='" + licenseConfigRecordType + "']/ancestor::tr//a[contains(@title,'LIC')]");
        while (!recordName.isDisplayed()) {
            parent.$x(".//span[text()='License Type Name']/..").shouldBe(visible).execute(jsClick());
            Selenide.sleep(2000);
            parent.$x(".//a[text()='Load More']").shouldBe(visible).execute(jsClick());
        }
        recordName.shouldBe(visible);
        return recordName.getText();
    }

    @Override
    public String selectStudyAndClick(int row) {
        Selenide.sleep(5000);
        SelenideElement recordName = $x("//tbody/tr[" + row + "]/td/following-sibling::th/span/a[contains(text(),'STN')]");
        recordName.shouldBe(visible, Duration.ofSeconds(10));
        this.getRecordText = recordName.getText();
        System.out.println(getRecordText);
        recordName.sendKeys(Keys.ENTER);
        return getRecordText;
    }

    @Override
    public IAdminConsolePage verifyStudyName(String studyName) {
        String actualStudyName = $x("(.//table[contains(@aria-label,'All Records')]/tbody/tr/th/following-sibling::*)[2]").getText();
        Assert.assertEquals(actualStudyName, studyName);
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage clickOnTheRecordProjectConfig(int row) {
        SelenideElement record = $x("//tbody/tr[" + row + "]/th/span/a");
        record.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true).execute(jsClick());
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage clickOnNewLicensePartnerButton() {
        newButton.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage verifyThatObjectConfigAllRecordsGridDisplayed() {
        objectConfigAllRecordsGrid.shouldBe(visible);
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage clickOnRecordLink(String codelist) {
        SelenideElement record = $x("//a[text()='" + codelist + "']");
        record.shouldBe(visible).execute(jsClick());
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage clickOnAppLauncher() {
        appLauncherButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }

    @Override
    public IAdminConsolePage enterSearchAppsAndItemsField(String value) {
        searchAppsAndItemsField.shouldBe(visible, Duration.ofSeconds(20)).setValue(value);
        Selenide.sleep(5000);
        searchAppsAndItemsField.sendKeys(Keys.ENTER);
        Selenide.sleep(5000);
        Actions actions = new Actions(WebDriverRunner.getWebDriver());
        actions.click().build().perform();
        return VigilanceAdminAppPageFactory.getAdminConsolePage();
    }
}