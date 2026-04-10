package domain.web.pageobjects.pages.caseintake.inboxitems;

import com.codeborne.selenide.*;
import data.constans.UIStrings;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.Button;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.FeatureContext;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.caseintake.IPageHeader;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import static helpers.EnvironmentHelper.ENV;
import domain.web.pageobjects.overlays.caseintake.IChangeOwnerOverlay;
import domain.web.pageobjects.overlays.caseintake.IDeleteItemOverlay;
import domain.web.pageobjects.pages.AbstractPage;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import lombok.extern.java.Log;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.*;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.*;
import static utils.SeleniumUtils.waitUntil;

@Log
public class InboxItemsPage extends AbstractPage implements IInboxItemsPage {

    private final By gridParent = By.cssSelector("div.test-listViewManager");
    private static final Integer itemIndex = null;
    public static String existingIntakes = "";

    private final SelenideElement parent = $("div.test-listViewManager"),
            deleteButton = $("a[title=Delete]"),
            changeOwnerActionButton = Selenide.$x(".//a[@role='menuitem'][@title='" + UIStrings.CHANGE_OWNER + "']"),
            saveButton = parent.$(".forceListViewManagerGridFooter").$$("button").find(Condition.exactText("Save")),
            intakeItemColumn = parent.$x(".//span[@title = 'Intake Item #' or @title='Inbox Item#' or @title='Case Number']"),
            firstGridColumn = parent.$x(".//table//span[@title]"),
            dateReceivedGridColumn = parent.$x(".//table//span[@title='Date Received']"),
            changeOwnerBulkButton = parent.$x(".//a/div[@title='" + Button.CHANGE_OWNER.getName() + "']"),
            showErrorButton = parent.$x(".//button[contains(normalize-space(), 'Error')]");
    private final Grid grid = new Grid(GridLocatorProvider.getGrid(), gridParent);
    ElementsCollection listViewItems = $$x("//th//a[@data-refid] | //tbody//th//a[@target='_self']");
    ElementsCollection intakeItems = $$x(".//tbody//input[@type='checkbox']/..");
    ElementsCollection columnNameList = parent.$$x(".//th//span[text() and @title]");
    ElementsCollection recordTableRows = $$x("//table[contains(@class,'slds-table forceRecordLayout')]//tbody//tr");
    ElementsCollection intakeItemsID = $$x("//table[contains(@class,'slds-table forceRecordLayout')]//tbody//tr//a[contains(@class,'slds-truncate outputLookupLink')]");
    ElementsCollection caseItemsID = $$x("//table[contains(@class,'slds-table forceRecordLayout')]//tbody//tr//span[contains(@class,'forceOutputFormulaHtml')]//a");

    @Override
    public IPageHeader<InboxItemsPage> pageHeader() {
        return CaseIntakePageFactory.getWrappedPageHeader(parent, this);
    }

    @Override
    public IInboxItemRecordPage openItem(Row row) {
        grid.waitForGridContent();
        grid.jsClickOnElementInRow(row, new GridLocator(By.cssSelector("a")));
        waitForHTML();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public int getItemsCount() {
        return listViewItems.size();
    }

    @Override
    public IInboxItemRecordPage setItemStatus(Row row, String status) {
        grid.waitForGridContent();
        grid.clickOnCell(row, "Inbox Status", new GridLocator(By.cssSelector("button")));
        grid.selectItem(new GridLocator(By.cssSelector(".slds-grow.uiMenu")), new GridLocator(By.cssSelector(".select-options ul li")), status);
        saveButton.shouldHave(Condition.visible).click();
        waitForSpinner();
        waitForHTML();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemsPage selectItem(Row row) {
        grid.waitForGridContent();
        grid.jsClickOnElementInRow(row, new GridLocator(By.cssSelector("td span div")));
        return this;
    }

    @Override
    public IInboxItemsPage selectItem(String item) {
        grid.waitForGridContent();
        Selenide.$x("//tr[./th//a[@title='" + item + "']]//td[.//input]/span/div").execute(jsClick());
        return this;
    }

    @Override
    public IDeleteItemOverlay delete(Row row) {
        openItemActions(row);
        deleteButton.shouldBe(Condition.enabled).click();
        return CaseIntakePageFactory.getWrappedDeleteItemOverlay();
    }

    @Override
    public IChangeOwnerOverlay changeOwner(Row row) {
        openItemActions(row);
        clickChangeOwnerAction();
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }
    @Override
    public IChangeOwnerOverlay verifyChangeOwnerItemIsPresentInActionsMenu(String rowText) {
        String changeOwnerActionsMenuText = TestContext.getCurrentLocalization().equals(InterfaceLanguage.JAPANESE) ? "所有者を変更" : UIStrings.CHANGE_OWNER;
        $x("//tr[.//text()='" + rowText + "']//a[contains(@class, 'rowActionsPlaceHolder')]").click();
        $x(".//div[contains(@class, 'actionMenu')]//li[.//text() = '" + changeOwnerActionsMenuText + "']").shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public IInboxItemsPage verifyRecords(List<Row> rows) {
        grid.verifyAllRows(rows);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage verifyRow(Row row) {
        grid.waitForGridContent();
        grid.verifyRowPresent(row);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage verifyColumns(List<String> columns) {
        grid.verifyColumns(columns);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage verifyInboxColumns(List<String> columns) {
        waitForHTML();
        assertEquals(columnNameList.stream().map(d -> d.getText()).collect(Collectors.toList()), columns, "List of columns is wrong!");
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage verifyRowMissing(Row row) {
        grid.waitForGridContent();
        grid.verifyRowMissing(row);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    private IInboxItemsPage openItemActions(Row row) {
        grid.waitForGridContent();
        grid.clickOnElementInRow(row, new GridLocator(By.cssSelector(".forceVirtualAction")));
        return this;
    }
    private IInboxItemsPage clickChangeOwnerAction() {
        grid.waitForGridContent();
        changeOwnerActionButton.shouldBe(visible).click();
        return this;
    }

    @Override
    public IInboxItemsPage waitForItemPresent(Row row) {
        grid.waitForGridContent();
        WaitUtils.until(Duration.ofMillis(12000), Duration.ofMillis(3000), () ->
                {
                    Selenide.refresh();
                    waitForHTML();
                    grid.verifyRowPresent(row);
                }
        );
        return this;
    }

    @Override
    public boolean isItemPresent(Row row) {
        grid.waitForGridContent();
        return grid.isRowPresent(row);
    }

    @Override
    public IInboxItemsPage clickIntakeItemColumn() {
        intakeItemColumn.execute(jsClick());
        waitForSpinner();
        return this;
    }

    @Override
    public IInboxItemsPage sortFirstColumnInDescOrder() {
        if (!firstGridColumn.$x(".//ancestor::th[contains(@class, 'descending')]").exists())
            firstGridColumn.shouldBe(exist, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        waitForSpinner();
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage sortFirstColumnInAscOrder() {
        if (!firstGridColumn.$x(".//ancestor::th[contains(@class, 'ascending')]").exists())
            firstGridColumn.shouldBe(exist, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        waitForSpinner();
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage sortDateReceivedInDescOrder() {
        if (!dateReceivedGridColumn.$x(".//ancestor::th[contains(@class, 'descending')]").exists())
            dateReceivedGridColumn.shouldBe(exist, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        waitForSpinner();
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage sortDateReceivedInAscOrder() {
        if (!dateReceivedGridColumn.$x(".//ancestor::th[contains(@class, 'ascending')]").exists())
            dateReceivedGridColumn.shouldBe(exist, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        waitForSpinner();
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage clickMultipleIntakeItem(Integer numberOfItemsToClick) {
        existingIntakes = "";
        grid.waitForGridContent();
        for (int i = 1; i <= numberOfItemsToClick; i++) {
            intakeItems.get(i).execute(jsClick());
            existingIntakes = existingIntakes + intakeItems.get(i).$x("ancestor::td")
                    .$x("following-sibling::th").$x(".//a[@target='_blank']").getText() + ",";
        }
        if (numberOfItemsToClick == 0) {
            existingIntakes = "";
        } else {
            existingIntakes = existingIntakes.substring(0, existingIntakes.length() - 1);
            FeatureContext.addObjectToContext(FeatureContext.Entity.SELECTED_ITEMS, existingIntakes);
        }
        log.info("Selected intakes are:- " + existingIntakes);
        return this;
    }

    @Override
    public IInboxItemsPage clickMultipleCaseItem(Integer numberOfItemsToClick) {
        existingIntakes = "";
        grid.waitForGridContent();
        for (int i = 1; i <= numberOfItemsToClick; i++) {
            intakeItems.get(i).execute(jsClick());
            if(ENV.getIvpPteCode().contains("SITI")) {
                existingIntakes = existingIntakes + intakeItems.get(i).$x("ancestor::td")
                        .$x("following-sibling::td[1]").$x(".//a[@target='_self']").getText() + ",";
            }
            else{
                existingIntakes = existingIntakes + intakeItems.get(i).$x("ancestor::td")
                        .$x("following-sibling::th").$x(".//a[@target='_self']").getText() + ",";
            }
            //existingIntakes = existingIntakes + caseItemsID.get(i-1).getText() + ",";
        }
        existingIntakes = existingIntakes.substring(0, existingIntakes.length() - 1);
        FeatureContext.addObjectToContext(FeatureContext.Entity.SELECTED_ITEMS, existingIntakes);
        return this;
    }

    @Override
    public IInboxItemsPage clickMultipleCaseItemNew(Integer numberOfItemsToClick) {
        existingIntakes = "";
        grid.waitForGridContent();
        for (int i = 0; i < numberOfItemsToClick; i++) {
            intakeItems.get(i).execute(jsClick());
            if(ENV.getIvpPteCode().contains("SITI")) {
                existingIntakes = existingIntakes + intakeItems.get(i).$x("ancestor::td")
                        .$x("following-sibling::th").$x(".//a[@target='_self']").getText() + ",";
            }
            else{
                existingIntakes = existingIntakes + intakeItems.get(i).$x("ancestor::td")
                        .$x("following-sibling::th").$x(".//a[@target='_self']").getText() + ",";
            }
            //existingIntakes = existingIntakes + caseItemsID.get(i-1).getText() + ",";
        }
        existingIntakes = existingIntakes.substring(0, existingIntakes.length() - 1);
        FeatureContext.addObjectToContext(FeatureContext.Entity.SELECTED_ITEMS, existingIntakes);
        return this;
    }

    @Override
    public IInboxItemsPage verifyChkBoxForGivenIntakeItem(Integer numberOfRecords, boolean isChecked) {
        grid.waitForGridContent();
        if (recordTableRows.size() >= numberOfRecords) {
            for (int i = 1; i <= numberOfRecords; i++) {
                waitUntil(recordTableRows.get(i), exist);
                recordTableRows.get(i).shouldBe(Condition.enabled);
                assertEquals(recordTableRows.get(i).is(checked), isChecked);
            }
        }
        return this;
    }

    @Override
    public IInboxItemsPage verifyIntakeItemsPresentIsTheList(String intakeItem) {
        this.intakeItemsID.shouldHave(CollectionCondition.itemWithText(intakeItem));
        return this;
    }

    @Override
    public IInboxItemsPage verifyIntakeItemsNotPresentIsTheList() {
        this.intakeItemsID.shouldHave(CollectionCondition.size(0), TimeUtils.TIMEOUT_L);
        return this;
    }

    public String getItemColumnValue(String itemName, String columnName) {
        return getCellElementOfItemForColumn(itemName, columnName).scrollIntoView(false).getText();
    }

    private SelenideElement itemRow(String itemName) {
        return $x(String.format("//a[@data-refid='recordId' and @title='%s']//ancestor::tr", itemName));
    }

    private int getColumnIndex(String columnName) {
        if ($x(String.format("//span[@title='%s']", columnName)).exists()) {
            return $$x(String.format("//span[@title='%s']//ancestor::th//preceding-sibling::th", columnName)).size();
        } else {
            throw new IllegalArgumentException("No column with name '" + columnName + "'");
        }
    }

    private SelenideElement getCellElementOfItemForColumn(String itemName, String columnName) {
        return itemRow(itemName).$x(".//td[" + getColumnIndex(columnName) + "]");
    }

    @Override
    public IInboxItemsPage selectItem(String user, int items) {
        existingIntakes = "";
        ElementsCollection intakeToSelect = $$x("//tbody//*[text()='" + user + "']//ancestor::tr//div[./input[@type='checkbox']]");
        waitForHTML();
        Selenide.sleep(2000);
        intakeToSelect.last().scrollIntoView(false);
        grid.waitForGridContent();
        for (int i = 0; i < items; i++) {
            intakeToSelect.get(i).execute(jsClick());
            existingIntakes = existingIntakes + intakeToSelect.get(i).$x("ancestor::td")
                    .$x("following-sibling::th").$x(".//a[@target='_blank']").getText() + ",";
        }
        existingIntakes = existingIntakes.substring(0, existingIntakes.length() - 1);
        FeatureContext.addObjectToContext(FeatureContext.Entity.SELECTED_ITEMS, existingIntakes);
        log.info("Selected intakes are:- " + existingIntakes);
        return this;
    }

    @Override
    public IInboxItemsPage verifyJustification(String recordName, String invalidJustification) {
        TimeUtils.tryWaitUntil(() -> getItemColumnValue(recordName, UiSheetLabelsFromSnowflake_D_L.JUSTIFICATION__INTAKE_WORKLIST__INTAKE_ITEMS.getLocalizedLabel()).equals(invalidJustification));
        Assert.assertEquals(getItemColumnValue(recordName, UiSheetLabelsFromSnowflake_D_L.JUSTIFICATION__INTAKE_WORKLIST__INTAKE_ITEMS.getLocalizedLabel()), invalidJustification);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }
    @Override
    public IInboxItemsPage verifyStatus(String recordName, String status) {
        TimeUtils.tryWaitUntil(() -> getItemColumnValue(recordName, LocalizationUtils.translate(UIStrings.STATUS)).equals(status));
        Assert.assertEquals(getItemColumnValue(recordName, LocalizationUtils.translate(UIStrings.STATUS)), status);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }
    @Override
    public IInboxItemsPage verifyAssignee(String recordName, String assignee) {
        TimeUtils.tryWaitUntil(() -> getItemColumnValue(recordName, LocalizationUtils.translate(UIStrings.ASSIGNEE)).equals(assignee));
        Assert.assertEquals(getItemColumnValue(recordName, LocalizationUtils.translate(UIStrings.ASSIGNEE)), assignee);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage verifyRecordBU(String recordName, String recordBU) {
        TimeUtils.tryWaitUntil(() -> getItemColumnValue(recordName, LocalizationUtils.translate(UIStrings.RECORD_BU)).equals(recordBU));
        Assert.assertEquals(getItemColumnValue(recordName, LocalizationUtils.translate(UIStrings.RECORD_BU)), recordBU);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public IInboxItemsPage verifyColumnValue(String actualValue, String expectedValue) {
        Assert.assertTrue(actualValue.contains(expectedValue), "Column names are mismatched");
        return this;
    }
    @Override
    public IInboxItemsPage verifyIntakeItemsCheckBox() {
        intakeItems.shouldHave(CollectionCondition.sizeGreaterThan(1));
        intakeItems.get(1).isEnabled();
        return this;
    }

    @Override
    public IInboxItemsPage verifyChangeOwnerButtonPresent(boolean isPresent) {
        if (isPresent) {
            changeOwnerBulkButton.shouldHave(visible, TimeUtils.TIMEOUT_XL);
        } else {
            changeOwnerBulkButton.shouldHave(hidden, TimeUtils.TIMEOUT_XL);
        }
        return CaseIntakePageFactory.getWrappedInboxItems();
    }
    @Override
    public IInboxItemsPage verifyInboxErrorMessage(String inbox, String errorMessage) {
        parent.$x(".//th//a[text()='"+ inbox +"']//ancestor::tr//td//a[./span[contains(@class, 'error')]]").shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        $x("//span[contains(text(), '"+ errorMessage +"')]").shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getWrappedInboxItems();
    }
    @Override
    public IInboxItemsPage clickInShowErrorButton(int errorNumber) {
        parent.$x(".//button[text()='Show "+ errorNumber +" Errors']").shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItems();
    }
    @Override
    public IChangeOwnerOverlay clickOnChangeOwnerButton() {
        TimeUtils.waitABit();
        changeOwnerBulkButton.shouldHave(Condition.and("Condition", visible, enabled), TimeUtils.TIMEOUT_L).execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public void verifyShowErrorButtonIsVisible(boolean isVisible) {
        TimeUtils.waitABit();
        Condition condition = isVisible ? visible : hidden;
        showErrorButton.shouldHave(condition, TimeUtils.TIMEOUT_L);
    }
}