package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static data.enums.caseintake.Button.CREATE_NEW_CASE;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.getButtonByName;
import static utils.SeleniumUtils.verifyElementEnabled;

public class PotentialDuplicatesComponent<T> implements IPotentialDuplicatesComponent<T> {
    private final T page;
    private final SelenideElement parent, potentialDuplicatesParent, notFoundDuplicatesMessage;

    public PotentialDuplicatesComponent(SelenideElement parent, T page) {
        this.page = page;
        this.parent = parent;
        this.potentialDuplicatesParent = parent.$x(".//article[contains(@class,'DuplicateSearchScreen')]");
        this.notFoundDuplicatesMessage = parent.$x(".//h1[contains(text(),'Potential duplicates are not found')]");
    }

    @Override
    public void compare() {
        getButtonByName(potentialDuplicatesParent, CREATE_NEW_CASE).shouldBe(enabled).execute(jsClick());
    }

    @Override
    public IPotentialDuplicatesComponent<T> isPotentialDuplicatesComponentDisplayed(boolean isDisplayed) {
        verifyElementEnabled(potentialDuplicatesParent, isDisplayed);
        return this;
    }

    @Override
    public IPotentialDuplicatesComponent<T> verifyDuplicatesNotFoundMessageDisplayed() {
        notFoundDuplicatesMessage.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedPotentialDuplicatesComponentComponent(parent, page);
    }
}
