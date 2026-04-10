package domain.web.pageobjects.components.salesforce;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.AbstractPage;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.JavaScriptFunction;
import utils.WaitUtils;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class GlobalSearch extends AbstractPage implements IGlobalSearch {

    private SelenideElement globalSearchButton = $x("//div[contains(@class, 'slds-global-header')]//button[@aria-label='Search']");
    private SelenideElement globalSearchInput = $x("//div[contains(@class, 'forceSearchAssistant')]//input[@type='search']");
    private SelenideElement searchResultsParent = $("div[class='searchScrollerWrapper']");
    private ElementsCollection foundRecords = searchResultsParent.$$("a[data-refid]");

    @Override
    public boolean searchForItem(String itemName) {
        globalSearchButton.shouldBe(enabled).click();
        globalSearchInput.shouldBe(enabled).val(itemName).pressEnter();
        JavaScriptFunction.waitForHTML();
        WaitUtils.waitForSpinnerToDisappear();
        return foundRecords.find(Condition.text(itemName)).exists();
    }

    @Override
    public IInboxItemRecordPage openSearchedInbox(String itemName) {
        foundRecords.find(Condition.text(itemName)).click();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

}
