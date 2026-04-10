package domain.web.pageobjects.components.caseSubmission;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import utils.JavaScriptFunction;
import utils.WaitUtils;

import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.disabled;


public class WorkListPagination<T> implements IWorkListPagination<T> {

    private T page;

    private SelenideElement firstButton, lastButton, nextPageButton, previousPageButton, paginationParent;

    private ElementsCollection pages;

    public WorkListPagination(T page, SelenideElement parent) {
        this.page = page;
        paginationParent = parent.$x(".//*[@data-component-id='work-list-paginator']//center");
        this.firstButton = paginationParent.$$x(".//button").find(Condition.exactText("First"));
        this.lastButton = paginationParent.$$x(".//button").find(Condition.exactText("Last"));
        this.nextPageButton = paginationParent.$x(".//*[@data-key='chevronright']").closest("button");
        this.previousPageButton = paginationParent.$x(".//*[@data-key='chevronleft']").closest("button");
        this.pages = paginationParent.$$("span.slds-p-horizontal_x-small > a");
    }

    @Override
    public IWorkListPagination<T> nextPage() {
        if (nextPageButton.exists()) {
            nextPageButton.scrollIntoView(false).click();
            WaitUtils.waitForSpinnerToDisappear();
        }
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IWorkListPagination<T> previousPage() {
        previousPageButton.scrollIntoView(false).click();
        WaitUtils.waitForSpinnerToDisappear();
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IWorkListPagination<T> firstPage() {
        firstButton.scrollIntoView(false).click();
        WaitUtils.waitForSpinnerToDisappear();
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IWorkListPagination<T> lastPage() {
        lastButton.scrollIntoView(false).click();
        WaitUtils.waitForSpinnerToDisappear();
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IWorkListPagination<T> goToPage(Integer pageNumber) {
        if (paginationParent.exists() && !findPage(pageNumber).has(cssClass("selected"))) {
            findPage(pageNumber).click();
        }
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IWorkListPagination<T> verifyPageSelected(Integer pageNumber) {
        findPage(pageNumber).shouldHave(Condition.cssClass("selected"));
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IWorkListPagination<T> verifyLastPageSelected() {
        pages.last().shouldHave(Condition.cssClass("selected"));
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IWorkListPagination<T> verifyLastPageButtonDisabled() {
        lastButton.shouldBe(disabled);
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IWorkListPagination<T> verifyNextPageButtonDisabled() {
        nextPageButton.shouldBe(disabled);
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IWorkListPagination<T> verifyFirstPageButtonDisabled() {
        firstButton.shouldBe(disabled);
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IWorkListPagination<T> verifyPreviousPageButtonDisabled() {
        previousPageButton.shouldBe(disabled);
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public Integer getLastPageText() {
        System.out.println(pages);
        return Integer.parseInt(pages.last().shouldBe(Condition.interactable).getText());

    }

    @Override
    public Integer getCountOfPages() {
        if (!paginationParent.exists()) {
            return 1;
        }
        return Integer.parseInt(pages.last().text());
    }

    private SelenideElement findPage(Integer pageNumber) {
        return pages.find(Condition.exactText(pageNumber.toString())).scrollIntoView(false);
    }

    @Override
    public boolean ifOnlyOnePageDisplayed() {
        WaitUtils.waitForSpinnerToDisappear();
        JavaScriptFunction.waitForHTML();
        return pages.size() == 1;
    }

    @Override
    public Boolean isPaginationSectionExists() {
        return paginationParent.exists();
    }
}