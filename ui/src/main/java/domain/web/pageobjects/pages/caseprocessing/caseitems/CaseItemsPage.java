package domain.web.pageobjects.pages.caseprocessing.caseitems;

import com.codeborne.selenide.*;
import com.codeborne.selenide.ex.ElementNotFound;
import data.constans.UIStrings;
import data.enums.caseintake.SortModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.BusinessUnit;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.caseintake.IPageHeader;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IChangeOwnerOverlay;
import domain.web.pageobjects.overlays.caseintake.IDeleteItemOverlay;
import domain.web.pageobjects.pages.AbstractPage;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.ICaseItemRecordPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TimeUtils;
import utils.WaitUtils;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static org.testng.Assert.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.INLINE_CENTER;

public class CaseItemsPage extends AbstractPage implements ICaseItemsPage {

    private final By gridParent = By.cssSelector("div.test-listViewManager");
    private final By changeOwnerUnderDropDown = By.xpath(".//a[@title= '" + UIStrings.CHANGE_OWNER + "'][@role='menuitem']");

    private final SelenideElement parent = $("div.test-listViewManager"),
            deleteButton = $("a[title=Delete]"),
            changeOwnerButton = $("a[title='Change Owner']"),
            archivedColumn = parent.$x(".//span[text() = 'Archived']"),
            archivedSortColumnStatus = parent.$x(".//span[text() = 'Archived']").parent().$x("./following-sibling::span[@aria-live]");
    private final Grid grid = new Grid(GridLocatorProvider.getGrid(), gridParent);

    ElementsCollection columnNameList = parent.$$x(".//th//span[text() and @class = 'slds-truncate']");
    ElementsCollection ids = parent.$$x(".//tbody/tr/th//a[@target='_self']");

    @Override
    public IPageHeader<CaseItemsPage> pageHeader() {
        return CaseIntakePageFactory.getWrappedPageHeader(parent, this);
    }

    @Override
    public ICaseItemRecordPage openCaseItem(Row row) {
        grid.waitForGridContent();
        grid.jsClickOnElementInRow(row, new GridLocator(By.cssSelector("a")));
        return CaseIntakePageFactory.getWrappedCaseItemRecord();
    }

    @Override
    public ICaseItemsPage selectItem(Row row) {
        grid.waitForGridContent();
        grid.jsClickOnElementInRow(row, new GridLocator(By.cssSelector("td span label")));
        return this;
    }
    @Override
    public ICaseItemsPage clickAdditionalActionsInRowByCaseNumber(String caseNumber) {
        parent.$(rowForCaseNumber(caseNumber))
                .shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL)
                .$x(".//a[@role='button']")
                .click();
        return UnifiedPageFactory.getCaseItemsPage();
    }
    @Override
    public IChangeOwnerOverlay clickChangeOwnerUnderDropDown() {
        $(changeOwnerUnderDropDown)
                .shouldBe(enabled, TimeUtils.TIMEOUT_XL)
                .click(ClickOptions.usingJavaScript());
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public IDeleteItemOverlay delete(Row row) {
        openItemActions(row);
        deleteButton.shouldBe(Condition.enabled).click();
        return CaseIntakePageFactory.getWrappedDeleteItemOverlay();
    }

    @Override
    public IChangeOwnerOverlay changeOwner() {
        changeOwnerButton.shouldBe(Condition.enabled).click();
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public ICaseItemsPage verifyRecords(List<Row> rows) {
        grid.verifyAllRows(rows);
        return this;
    }

    @Override
    public ICaseItemsPage verifyRow(Row row) {
        grid.waitForGridContent();
        grid.verifyRowPresent(row);
        return CaseIntakePageFactory.getWrappedCPItems();
    }

    @Override
    public ICaseItemsPage verifyArchivedColumns(List<String> columns) {
        waitForHTML();
        columnNameList.get(columnNameList.size() - 1).scrollIntoView(true);
        List<String> columnTableList = columnNameList.stream().map(d -> d.getText()).collect(Collectors.toList());
        IntStream.range(0, columns.size()).forEach(d -> {
            assertTrue(columnTableList.contains(columns.get(d)), String.format("Column '%s' is not present!", columns.get(d)));
        });
        return CaseIntakePageFactory.getWrappedCPItems();
    }

    @Override
    public ICaseItemsPage verifyRowMissing(Row row) {
        grid.waitForGridContent();
        grid.verifyRowMissing(row);
        return CaseIntakePageFactory.getWrappedCPItems();
    }

    private ICaseItemsPage openItemActions(Row row) {
        grid.waitForGridContent();
        grid.jsClickOnElementInRow(row, new GridLocator(By.cssSelector(".forceVirtualAction")));
        return CaseIntakePageFactory.getWrappedCPItems();
    }

    @Override
    public ICaseItemsPage waitForItemPresent(Row row) {
        grid.waitForGridContent();
        WaitUtils.until(Duration.ofMillis(12000), Duration.ofMillis(3000), () ->
                {
                    Selenide.refresh();
                    waitForHTML();
                    grid.verifyRowPresent(row);
                }
        );
        return CaseIntakePageFactory.getWrappedCPItems();
    }

    @Override
    public boolean isItemPresent(Row row) {
        grid.waitForGridContent();
        return grid.isRowPresent(row);
    }

    @Override
    public void verifyArchivedCPColumns(Row row, boolean isArchived) {
        String archiveJustification = grid.getCellElement(row, "Archive Justification").getText();
        String archiveDate = grid.getCellElement(row, "Archive Date").getText();
        String archiveJustificationOther = grid.getCellElement(row, "Archive Justification Other").getText();

        if (isArchived) {
            assertTrue(archiveJustification.length() > 1, "Archive Justification is not populated!");
            assertTrue(archiveDate.length() > 1, "Archive Date is not populated!");
            assertTrue(archiveJustificationOther.length() > 1, "Archive Justification Other is not populated!");
            String archiveStatus = grid.getCellElement(row, "Archived").$x(".//img").getAttribute("src");
            assertTrue(archiveStatus.length() > 1, "Archive Flag is absent!");
        } else {
            assertFalse(archiveJustification.length() > 1, "Archive Justification is populated!");
            assertFalse(archiveDate.length() > 1, "Archive Date is populated!");
            assertFalse(archiveJustificationOther.length() > 1, "Archive Justification Other is populated!");
            try {
                grid.getCellElement(row, "Archived").$x(".//img").getAttribute("src");
                fail("Archive Flag is present!");
            } catch (ElementNotFound e) {
                //do nothing
            }
        }
    }

    @Override
    public ICaseItemsPage sortArchive(SortModel sort) {
        int i = 0;
        while (!archivedSortColumnStatus.getText().equals(sort.getName()) && i < 3) {
            archivedColumn.execute(jsClick());
            i++;
            waitForHTML();
        }
        return this;
    }

    @Override
    public ICaseItemsPage verifyCaseOwner(String owner) {
        SelenideElement caseOwnerName = parent.$x(".//table/tbody/tr/td/span/span[text()='" + owner + "']");
        caseOwnerName.shouldHave(visible, Duration.ofSeconds(60));
        return this;
    }
    @Override
    public ICaseItemsPage verifyRecordBU(String caseNumber, BusinessUnit businessUnit) {
        TimeUtils.tryWaitUntil(() -> getColumnValueForRowByCaseNumber(caseNumber, UIStrings.RECORD_BU).equals(businessUnit.getName()));
        Assert.assertEquals(getColumnValueForRowByCaseNumber(caseNumber, UIStrings.RECORD_BU), businessUnit.getName());
        return UnifiedPageFactory.getCaseItemsPage();
    }
    @Override
    public ICaseItemsPage verifyCaseOwnerName(String caseNumber, String caseOwnerName) {
        TimeUtils.tryWaitUntil(() -> getColumnValueForRowByCaseNumber(caseNumber, UIStrings.CASE_OWNER_NAME).equals(caseOwnerName));
        Assert.assertEquals(getColumnValueForRowByCaseNumber(caseNumber, UIStrings.CASE_OWNER_NAME), caseOwnerName);
        return UnifiedPageFactory.getCaseItemsPage();
    }
    @Override
    public ICaseItemsPage verifyIfCaseIsPresentInAllCasesWorklist(String caseNumber, boolean shouldBePresent) {
        InboxComponentModel model = InboxComponentModel.builder().caseNumber(caseNumber).build();
        TableFeature tableFeature = new TableFeature(model);
        tableFeature.searchRecord(model.getCaseNumber());
        Assert.assertEquals(tableFeature.isItemPresent(), shouldBePresent);
        return this;
    }

    private By rowForCaseNumber(String caseNumber) {
        return By.xpath(".//tr[th[.//text()='" + caseNumber + "']]");
    }

    private String getColumnValueForRowByCaseNumber(String caseNumber, String columnName) {
        return $(rowForCaseNumber(caseNumber))
                .$x(".//td[" + getColumnIndex(columnName) + "]")
                .scrollIntoView(INLINE_CENTER).getText();
    }

    private int getColumnIndex(String columnName) {
        if ($x(String.format("//span[@title='%s']", columnName)).exists()) {
            return $$x(String.format("//span[@title='%s']//ancestor::th//preceding-sibling::th", columnName)).size();
        } else {
            throw new IllegalArgumentException("No column with name '" + columnName + "'");
        }
    }

    @Override
    public List<String> extractCaseIDs() {
        JavaScriptFunction.waitForHTML();
        return ids.shouldHave(CollectionCondition.sizeGreaterThanOrEqual(1)).texts();
    }
}