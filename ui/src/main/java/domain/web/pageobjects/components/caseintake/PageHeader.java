package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.Button;
import data.enums.caseintake.ItemsCategory;
import domain.web.pageobjects.overlays.caseintake.*;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IBulkPrintOverlay;
import domain.web.pageobjects.overlays.caseprocessing.IArchiveCPWorklistOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakemanualcreation.IIntakeManualCreationPage;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TestContext;
import utils.TimeUtils;

import java.time.Duration;
import java.util.List;
import java.util.Objects;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.JavaScriptFunction.*;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class PageHeader<T> implements IPageHeader<T> {
    private final SelenideElement headerParent, headerTitleMenu, headerTitleMenuIcon, search,
            changeOwnerBtn, refreshBtn, selectedCategory, listViewButton, deleteListViewButton,
            searchClear, newIntakeButton, selectFieldsBtn, archiveButton, bulkPrintButton, selectedListView,
            intakeItemColumn,intakeItemText, newListViewButton, caseNumberText, caseNumberColumn, btnDeleteOnDeletePopup, markAsValidButton, invalidatedByText, selectListView,
            table, kanban;
    private final ElementsCollection menuItems;
    private final ElementsCollection SelectedListViewGeneric;
    private T page;

    public PageHeader(SelenideElement parent, T page) {
        this.page = page;
        this.headerParent = parent.$("div.slds-page-header--object-home");
        this.headerTitleMenu = headerParent.$("h1.slds-page-header__title");
        this.headerTitleMenuIcon = headerParent.$("div.triggerLinkTextAndIconWrapper");
        this.selectedCategory = headerTitleMenuIcon.$(".selectedListView");
        this.menuItems = $(".listContent").$$("li  .virtualAutocompleteOptionText");
        this.search = headerParent.$x(".//*[contains(@aria-label,'" + UIStrings.SEARCH +"')]");
        this.changeOwnerBtn = headerParent.$x(".//li[contains(@data-target-selection-name, 'MassChangeOwner')]//*[text()='" + ((TestContext.getCurrentLocalization()!=null && TestContext.getCurrentLocalization().equals(InterfaceLanguage.JAPANESE)) ? "所有者の変更" : UIStrings.CHANGE_OWNER) + "']");
        this.listViewButton = headerParent.$("[title='List View Controls']");
        this.deleteListViewButton = headerParent.$("li.listViewSettingsMenuDelete a");
        this.refreshBtn = headerParent.$$x(".//button").findBy(attribute("title", "Refresh"));
        this.searchClear = headerParent.$x(".//button[@data-element-id='searchClear']");
        this.newIntakeButton = headerParent.$x(".//div[contains(text(),'New') or contains(text(), '新規')]");
        this.bulkPrintButton = headerParent.$x(".//div[contains(text(),'Bulk Print') or contains(text(),'一括印刷') or contains(text(), 'Bulk print')]");
        this.archiveButton = headerParent.$x(".//div[contains(text(),'Archive') or contains(text(), 'アーカイブ')]");
        this.selectFieldsBtn = headerParent.$x(".//span[text() = '" + LocalizationUtils.translate(UIStrings.SELECT_FIELDS_TO_DISPLAY) + "']");
        this.intakeItemColumn = $x("//*[text()='Intake Item #' or text()='インテイクアイテム番号']/../following-sibling::span[1]");
        this.selectedListView = headerParent.$x("//*[(text()='Recently Viewed') or contains(text(), '最近参照したデータ')]");
        this.intakeItemText = $x("//*[text()='Intake Item #' or text()='インテイクアイテム番号']");
        this.newListViewButton = headerParent.$("li.listViewSettingsMenuNew a");
        this.caseNumberText = $x("//*[text()='Case Number' or text()='ケース番号']");
        this.caseNumberColumn = $x("//th[@title='Case Number' or @title ='ケース番号']");
        this.btnDeleteOnDeletePopup = $x("//*[text()='" + LocalizationUtils.translate(Button.DELETE.getName()) + "'][@class=' label bBody']");
        this.SelectedListViewGeneric = $$x("//*[text()='TEST_CATEGORY_AUTOMATION'][contains(@class,'triggerLinkText selectedListView')]");
        this.markAsValidButton=headerParent.$x(".//div[contains(text(),'" + LocalizationUtils.translate(UIStrings.MARK_AS_VALID) + "') or contains(text(), '有効としてマーク')]");
        this.invalidatedByText=$x("//*[text()='Invalidated By']");
        this.selectListView=headerParent.$x(".//div[@title='"+LocalizationUtils.translate("Select list display")+"']/button");
        this.table=headerParent.$x(".//span[text()='"+LocalizationUtils.translate("Table")+"']");
        this.kanban=headerParent.$x(".//span[text()='Kanban']");
    }

    private IPageHeader<T> openTitleMenu() {
        headerTitleMenuIcon.click();
        return this;
    }

    @Override
    public IInboxItemsPage openAll() {
        openTitleMenu();
        menuItems.shouldHave(CollectionCondition.sizeGreaterThan(0))
                .find(exactText("All"))
                .shouldBe(visible)
                .click();
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage openCategory(String category) {
            openTitleMenu();
            menuItems.shouldHave(CollectionCondition.sizeGreaterThan(0))
                    .find(exactText(category))
                    .shouldBe(visible)
                    .click();
        Selenide.sleep(3000);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public List<String> getBuCategory() {
        openTitleMenu();
        return menuItems.filter(text("Business")).texts();
    }

    @Override
    public IDeleteItemOverlay deleteCategory() {
        waitForHTML();
        listViewButton.click();
        deleteListViewButton.click();
        btnDeleteOnDeletePopup.shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedDeleteItemOverlay();
    }

    @Override
    public ISelectFieldsToDisplayOverlay openSelectedFieldsOverlay() {
        listViewButton.click();
        selectFieldsBtn.click();
        return CaseIntakePageFactory.getSelectFieldsToDisplayOverlay();
    }

    @Override
    public void search(String item) {
        search.setValue(item);
        search.pressEnter();
        JavaScriptFunction.waitForSpinner();
    }

    @Override
    public IChangeOwnerOverlay openChangeOwner() {
        changeOwnerBtn.should(enabled).click();
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }
    @Override
    public IChangeOwnerOverlay verifyChangeOwnerButtonIsDisplayed() {
        changeOwnerBtn.should(visible, TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public IInboxItemsPage refresh() {
        refreshBtn.shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IIntakeManualCreationPage clickNewIntake() {
        newIntakeButton.shouldBe(enabled).click();
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeManualCreationPage();
    }

    @Override
    public IBulkPrintOverlay clickBulkPrint() {
        bulkPrintButton.shouldBe(enabled).click();
        waitForHTML();
        return CaseIntakePageFactory.getWrappedWarningOverlay();
    }

    @Override
    public PageHeader<T> verifyBulkPrintBtnDisplayed(boolean isDisplayed) {
        bulkPrintButton.shouldBe(enabled);
        verifyElementDisplayed(bulkPrintButton, isDisplayed);
        return this;
    }

    @Override
    public IArchiveCPWorklistOverlay clickArchiveBtn() {
        archiveButton.shouldBe(enabled).click();
        return CaseIntakePageFactory.getWrappedArchiveCPOverlay();
    }

    @Override
    public IInboxItemsPage verifySelectedListView(String category, boolean isDisplayed) {
        Selenide.sleep(3000);
        boolean visibility = false;
        if (selectedCategory.is(exactText(category))) {
            visibility = true;
        }
        Assert.assertEquals(visibility, isDisplayed);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage sortIntakeItemColumnInDescOrder() {
        intakeItemText.shouldBe(visible);
        int attempts = 4;
        while (!Objects.requireNonNull(intakeItemColumn.$x(".//ancestor::th").getAttribute("class")).contains("descending") && attempts > 0) {
            intakeItemText.hover().execute(jsClick());
            Selenide.sleep(1500);
            attempts--;
        }
        waitForHTML();
        waitForSpinner();
        return CaseIntakePageFactory.getWrappedInboxItems();
    }
    @Override
    public IInboxItemsPage sortInvalidatedByColumn(String user) {
        ElementsCollection intakeToSelect = $$x("//div[./input[@type='checkbox']]//ancestor::tbody//td[4]");
        waitForHTML();
        Selenide.sleep(2000);
        intakeToSelect.last().scrollIntoView(false);
        if(intakeToSelect.size()==0){
            invalidatedByText.hover().execute(jsClick());
            intakeToSelect.last().scrollIntoView(false);
        }
        waitForHTML();
        waitForSpinner();
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage sortCaseItemColumnInDescOrder() {
        caseNumberText.shouldBe(visible);
        if (!caseNumberColumn.getAttribute("class").contains("descending")) {
            caseNumberText.hover().execute(jsClick());
        }
        waitForHTML();
        waitForSpinner();
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage sortCaseItemColumnInAscOrder() {
        caseNumberText.shouldBe(visible);
        if (caseNumberColumn.getAttribute("class").contains("descending")) {
            caseNumberText.hover().execute(jsClick());
        }
        waitForHTML();
        waitForSpinner();
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public ICreateNewCategoryOverlay createCategory() {
        listViewButton.click();
        newListViewButton.click();
        return CaseIntakePageFactory.getWrappedCreateCategoryItemOverlay();
    }

    @Override
    public PageHeader<T> verifyIfMarkAsValidButtonIsDisplayed(boolean isDisplayed) {
        markAsValidButton.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return this;
    }
    @Override
    public IMarkAsValidOverlay clickMarkAsValid() {
        markAsValidButton.shouldBe(enabled, Duration.ofSeconds(10)).click();
        waitForHTML();
        return CaseIntakePageFactory.getWrappedMarkAsValidOverlay();
    }
    @Override
    public IPageHeader<T> clickSelectListView() {
        selectListView.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return this;
    }
    @Override
    public IPageHeader<T> verifyTableText() {
        table.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return this;
    }
    @Override
    public IPageHeader<T> verifyKanbanText() {
        kanban.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return this;
    }
}