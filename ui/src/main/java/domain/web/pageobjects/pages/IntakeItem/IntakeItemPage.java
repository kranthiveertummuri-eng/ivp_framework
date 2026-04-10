package domain.web.pageobjects.pages.IntakeItem;

import com.codeborne.selenide.*;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import domain.web.pageobjects.components.caseintake.IPageHeader;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IEventProductAssessmentFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static utils.JavaScriptFunction.waitForPageLoad;

public class IntakeItemPage implements IIntakeItemPage {

    private final SelenideElement parent = $x("//*[@role='tabpanel'][@aria-expanded='true']//section[contains(@class, 'tabContent active')]");
    private final SelenideElement workListParent = $("div.listViewPickerPanel");
    private final SelenideElement worklistTable = $x("//div[contains(@class,'active')and @aria-expanded=\"true\"]//table");
    private final SelenideElement listDropDown = parent.$x(".//h1//div//a");
    private final SelenideElement selectALLCheckbox = parent.$x(".//thead//th//label");
    private final SelenideElement changeOwnerSuccessMessage = $x(".//span[contains(text(),'owner has been changed')]");
    private final SelenideElement changedOwnerName = parent.$x(".//td[3]//span[contains(@class,'uiOutputTextArea')]");
    private final ElementsCollection listOFColumns = parent.$$x(".//a[contains(@class,'toggle slds-th__action')]//span[@class='slds-truncate']");
    SelenideElement noSearchResult = parent.$x(".//p[text()='No items to display.']");
    private final SelenideElement displayAsButton = $x(".//div[contains(@title,'Display as')]//button");
    private final SelenideElement kanbanView = parent.$("div#kanbanView");
    private final SelenideElement splitView = $("div#split-left");
    private final SelenideElement tableView = parent.$x(".//div[contains(@class,'slds-grid listDisplays')]");
    private final SelenideElement firstIntakeItem = $x(".//tbody//th//a");
    private final ElementsCollection listOFRows = $$("tbody tr");
    private final SelenideElement selectCheckbox = parent.$x(".//td[2]//input/following-sibling::span[1]");
    private final ElementsCollection listOfColumnName = parent.$$x(".//a[contains(@class,'toggle slds-th__action slds-text-link--reset ')]/span[2]");
    private final SelenideElement intakeItem = parent.$x(".//tbody//th//a");
    private final GridComponent gridComponent = new GridComponent(parent);
    ElementsCollection ids = $$x(".//tbody/tr/th//a");

    @Override
    public IPageHeader<IntakeItemPage> pageHeader() {
        parent.shouldBe(Condition.visible, Duration.ofSeconds(30));
        return CaseIntakePageFactory.getWrappedPageHeader(parent, this);
    }

    @Override
    public IIntakeItemPage selectWorkList(String worklistType) {
        parent.shouldBe(Condition.visible, Duration.ofSeconds(30));
        listDropDown.click();
        SelenideElement workListElement = workListParent.$x(".//span[text()='" + worklistType + "']");
        workListElement.click();
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IUserMenu navigateTopageUserMenu() {
        parent.shouldBe(Condition.visible, Duration.ofSeconds(30));
        return CaseIntakePageFactory.getWrappedUserMenu();
    }

    @Override
    public IIntakeItemPage selectAllItems() {
        parent.shouldBe(Condition.visible, Duration.ofSeconds(30));
        selectALLCheckbox.click();
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage verifyChangeOwnerSuccessMessage(String message) {
        waitForPageLoad();
        changeOwnerSuccessMessage.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(message));
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage verifyChangedOwnerInItemList(String ownerName) {
        changedOwnerName.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(ownerName));
        System.out.println(changedOwnerName.getText());
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage checkIntakeNumberOFAllVisibleRows(String expectedIntakeNumber) {
        for (SelenideElement row : listOFRows) {
            $x(".//a[contains(@title,'IT')]").shouldHave(text(expectedIntakeNumber));
        }
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage verifyListColumnsInIntakeTable(List<String> expectedColumnValue) {

        List<String> actualColumnValue = new ArrayList<>();
        Selenide.sleep(20000);
        for (SelenideElement columnElement : listOFColumns) {
            actualColumnValue.add(columnElement.getText());
        }

        Collections.sort(actualColumnValue);
        Collections.sort(expectedColumnValue);
        System.out.println("actualColumnValue" + actualColumnValue);
        System.out.println("expectedColumnValue" + expectedColumnValue);
        Assert.assertTrue(expectedColumnValue.equals(actualColumnValue));

        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage selectDisplayAsOption(String displayToSelect) {
        Selenide.sleep(5000);

        displayAsButton.shouldBe(visible, Duration.ofSeconds(50)).click();

        parent.shouldBe(visible, Duration.ofSeconds(80)).$x(".//li[@title='" + displayToSelect + "']//a").click();
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage verifyKanbanDisplayIsVisible() {
        kanbanView.shouldBe(visible);
        return CaseIntakePageFactory.getIntakeItemPage();

    }

    @Override
    public IIntakeItemPage verifySplitDisplayIsVisible() {

        splitView.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return CaseIntakePageFactory.getIntakeItemPage();

    }

    @Override
    public IIntakeItemPage verifyTableDisplayIsVisible() {
        tableView.shouldBe(visible, Duration.ofSeconds(50)).shouldBe(visible);
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemScreen openSearchedIntakeItem() {
        firstIntakeItem.shouldBe(visible, Duration.ofSeconds(20)).click();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemPage selectCheckBoxShouldDisplay() {
        selectCheckbox.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage verifyIntakeItemShouldDisplay() {
        intakeItem.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage VerifyArchivedIconShouldDisplay() {
        int count = 0;
        for (int i = 0; i < listOfColumnName.size(); i++) {
            if (listOfColumnName.get(i).getText().trim().equals("Archived")) {
                count = i;
                count = count + 2;
                break;
            }
        }
        parent.$x(".//td[" + count + "]//img").shouldBe(visible);
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage verifyOwnerNameShouldDisplay(String OwnerName) {
        int count = 0;

        for (int i = 0; i < listOfColumnName.size(); i++) {
            if (listOfColumnName.get(i).getText().trim().equals("Owner (Full Name)")) {
                count = i;
                count = count + 2;
                break;
            }
        }
        parent.$x(".//td[" + count + "]//span[contains(@class,'slds-truncate')]").shouldHave(Condition.exactTextCaseSensitive(OwnerName));
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage verifyCreatedDateShouldDisplay() {
        int count = 0;
        for (int i = 0; i < listOfColumnName.size(); i++) {
            if (listOfColumnName.get(i).getText().trim().equals("Created Date")) {
                count = i;
                count = count + 2;
                break;
            }
        }
        parent.$x(".//td[" + count + "]//span[contains(@class,'slds-truncate')]").shouldBe(visible);
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage verifyDateArchivedShouldDisplay() {
        int count = 0;
        for (int i = 0; i < listOfColumnName.size(); i++) {
            if (listOfColumnName.get(i).getText().trim().equals("Date Archived")) {
                count = i;
                count = count + 2;
                break;
            }
        }
        parent.$x(".//td[" + count + "]//span[contains(@class,'slds-truncate')]").shouldBe(visible);
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage verifyArchiveJustificationShouldDisplay() {
        int count = 0;
        for (int i = 0; i < listOfColumnName.size(); i++) {
            if (listOfColumnName.get(i).getText().trim().equals("Archive Justification")) {
                count = i;
                count = count + 2;
                break;
            }
        }
        parent.$x(".//td[" + count + "]//span[contains(@class,'slds-truncate')]").shouldBe(visible);
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage verifyArchiveJustificationOtherShouldDisplay() {
        int count = 0;
        for (int i = 0; i <= listOfColumnName.size(); i++) {
            if (listOfColumnName.get(i).getText().trim().equals("Archive Justification Other")) {
                count = i;
                count = count + 2;
                break;
            }
        }
        parent.$x(".//td[" + count + "]//span[contains(@class,'slds-truncate')]").shouldBe(visible);
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage verifySourceOfCase(String source) {
        int count = 0;

        for (int i = 0; i < listOfColumnName.size(); i++) {
            if (listOfColumnName.get(i).getText().trim().equals("Source of Case")) {
                count = i;
                count = count + 2;
                break;
            }
        }
        parent.$x(".//td[" + count + "]//span[contains(@class,'slds-truncate')]").shouldHave(Condition.exactTextCaseSensitive(source));
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage verifyRecordBU(String recordBU) {
        int count = 0;

        for (int i = 0; i < listOfColumnName.size(); i++) {
            if (listOfColumnName.get(i).getText().trim().equals("Record BU")) {
                count = i;
                count = count + 2;
                break;
            }
        }
        parent.$x(".//td[" + count + "]//span[contains(@class,'slds-truncate')]").shouldHave(Condition.exactTextCaseSensitive(recordBU));
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage verifyNoSearchResultFound() {
        noSearchResult.shouldBe(Condition.visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage verifyWorklistDisplayed() {
        worklistTable.shouldBe(Condition.visible, Duration.ofSeconds(30));
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage verifyListviewWithNameDisplayed(String listviewName) {
        $x("//span[contains(@class,'selectedListView')]").shouldBe(visible, Duration.ofSeconds(30)).shouldHave(text(listviewName));
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemPage waitUntilLoaded() {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfGridIsDisplayed(RelatedList.PRODUCTS.getText()), TimeUtils.TIMEOUT_XXXL);
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IEventProductAssessmentFullView clickOnEventProductAssessmentInGrid(String eventProductAssessmentName) {
        gridComponent.clickOnCellButtonThatContainsText(RelatedList.EVENT_PRODUCT_ASSESSMENT.getText(), eventProductAssessmentName);
        return CaseIntakePageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public List<String> extractIntakeIDs() {
        JavaScriptFunction.waitForHTML();
        return ids.shouldHave(CollectionCondition.sizeGreaterThanOrEqual(1)).texts();
    }

}
