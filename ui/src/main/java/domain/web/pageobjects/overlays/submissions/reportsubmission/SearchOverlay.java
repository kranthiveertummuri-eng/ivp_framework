package domain.web.pageobjects.overlays.submissions.reportsubmission;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseSubmission.INewPicklist;
import domain.web.pageobjects.pages.SubmissionsPageFactory;

import java.util.Map;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static utils.JavaScriptFunction.waitForHTML;


public class SearchOverlay<T> implements ISearchOverlay<T> {

    private T page;

    private SelenideElement parent, searchField, cancelButton, saveButton;

    public SearchOverlay(T page, SelenideElement parent, String title) {
        this.page = page;
        this.parent = parent.$$x(".//h2").find(exactText(title)).closest(".slds-modal__container");
        this.searchField = this.parent.$x(".//input[@type='search']");
        this.cancelButton = this.parent.$x(".//button[@title='Cancel']");
        this.saveButton = this.parent.$x(".//button[@title='Save']");
    }

    @Override
    public INewPicklist<ISearchOverlay> pickList() {
        return SubmissionsPageFactory.getPicklist(this, parent);
    }

    @Override
    public T save() {
        saveButton.click();
        return page;
    }

    @Override
    public T cancel() {
        cancelButton.click();
        return page;
    }

    @Override
    public ISearchOverlay<T> verifySearchOverlayOpened() {
        parent.shouldBe(visible);
        return SubmissionsPageFactory.getSearchOverlay(this);
    }

    @Override
    public ISearchOverlay<T> selectValue(String value) {
        pickList()
                .newSelectItem(Map.of(value, true))
                .save();
        waitForHTML();
        return SubmissionsPageFactory.getSearchOverlay(this);
    }


    @Override
    public ISearchOverlay<T> setSearch(String value) {
        searchField.setValue(value);
        return SubmissionsPageFactory.getSearchOverlay(this);
    }
}