package domain.web.pageobjects.components.caseSubmission;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import helpers.EnvironmentHelper;

import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.disabled;
import static utils.JavaScriptFunction.waitForHTML;

public class Pagination<T> implements IPagination<T> {

    private T page;

    private SelenideElement firstButton, lastButton, nextPageButton, previousPageButton, paginationParent;

    private ElementsCollection pages;

    public Pagination(T page, SelenideElement parent) {
        this.page = page;
        paginationParent = parent.$("center." + EnvironmentHelper.ENV.getCSNameSpace() + "Paginator");
        this.firstButton = paginationParent.$$("button").find(Condition.exactText("First"));
        this.lastButton = paginationParent.$$("button").find(Condition.exactText("Last"));
        this.nextPageButton = paginationParent.$("svg[data-key='chevronright']").closest("button");
        this.previousPageButton = paginationParent.$("svg[data-key='chevronleft']").closest("button");
        this.pages = paginationParent.$$("span.slds-p-horizontal_x-small > a");
    }

    @Override
    public IPagination<T> nextPage() {
        if (nextPageButton.exists()) {
            nextPageButton.scrollIntoView(false).click();
            waitForHTML();
        }
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IPagination<T> previousPage() {
        previousPageButton.scrollIntoView(false).click();
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IPagination<T> firstPage() {
        firstButton.scrollIntoView(false).click();
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IPagination<T> lastPage() {
        lastButton.scrollIntoView(false).click();
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IPagination<T> goToPage(Integer pageNumber) {
        if (paginationParent.exists() && !findPage(pageNumber).has(cssClass("selected"))) {
            findPage(pageNumber).click();
        }
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IPagination<T> verifyPageSelected(Integer pageNumber) {
        findPage(pageNumber).shouldHave(Condition.cssClass("selected"));
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IPagination<T> verifyLastPageSelected() {
        pages.last().shouldHave(Condition.cssClass("selected"));
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IPagination<T> verifyLastPageButtonDisabled() {
        lastButton.shouldBe(disabled);
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IPagination<T> verifyNextPageButtonDisabled() {
        nextPageButton.shouldBe(disabled);
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IPagination<T> verifyFirstPageButtonDisabled() {
        firstButton.shouldBe(disabled);
        return SubmissionsPageFactory.getPagination(this);
    }

    @Override
    public IPagination<T> verifyPreviousPageButtonDisabled() {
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
    public Boolean isPaginationSectionExists() {
        return paginationParent.exists();
    }
}