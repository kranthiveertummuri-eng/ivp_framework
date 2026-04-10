package domain.web.pageobjects.components.caseSubmission;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;

import java.util.List;
import java.util.Map;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$x;


public class NewPicklist<T> implements INewPicklist<T> {

    private T page;
    private SelenideElement picklist, sourcePicklist, chosen, parent, saveButton;

    public NewPicklist(SelenideElement parent, T page) {
        this.page = page;
        this.parent = parent;
        this.picklist = parent.$x(".//lightning-dual-listbox");
        this.sourcePicklist = picklist.$x(".//ul[contains(@aria-labelledby, 'source-list-label')]");
        this.chosen = picklist.$x(".//ul[contains(@aria-labelledby, 'selected-list-label')]");
    }

    public NewPicklist(SelenideElement parent, T page, String picklistName) {
        this.page = page;
        this.parent = parent;
        this.saveButton = parent.$$x(".//header").findBy(Condition.text(picklistName)).parent().$x(".//button[text()='Save']");
        this.picklist = parent.$$x(".//header").findBy(Condition.text(picklistName)).parent().$x(".//lightning-dual-listbox");
        this.sourcePicklist = picklist.$x(".//ul[contains(@aria-labelledby, 'source-list-label')]");
        this.chosen = picklist.$x(".//ul[contains(@aria-labelledby, 'selected-list-label')]");
    }

    @Override
    public T newSelectItem(Map<String, Boolean> items) {
        items.forEach((k, v) -> {
            if (v) {
                if(!(chosen.$$x(".//li[contains(@class,'slds-listbox__item')]").find(exactText(k)).exists())) {
                    sourcePicklist.$$x(".//li[contains(@class,'slds-listbox__item')]").find(exactText(k)).click();
                    Selenide.sleep(2000);
                    picklist.$x(".//button[contains(@title, 'to Selected')]").parent().click();
                }
            } else {
                if(chosen.$$x(".//li[contains(@class,'slds-listbox__item')]").find(exactText(k)).exists()) {
                    chosen.$$x(".//li[contains(@class,'slds-listbox__item')]").find(exactText(k)).click();
                    Selenide.sleep(2000);
                    picklist.$x(".//button[contains(@title, 'to Available')]").parent().click();
                }
            }
        });
        return page;
    }

    @Override
    public T saveSelection() {
        saveButton.click();
        return page;
    }

    @Override
    public INewPicklist<T> verifyValueAccessibleToSelect(String value) {
        sourcePicklist.$$("li.slds-listbox__item").find(exactText(value)).scrollIntoView(false);
        return SubmissionsPageFactory.getPicklist(this);
    }

    @Override
    public INewPicklist<T> verifyValueSelected(String value) {
        chosen.$$("li.slds-listbox__item").find(exactText(value));
        return SubmissionsPageFactory.getPicklist(this);
    }

    @Override
    public List<String> getAssignmentGroupList() {
        return chosen.$$("li .slds-truncate").texts();
    }
}