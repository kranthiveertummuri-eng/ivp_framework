package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static utils.JavaScriptFunction.jsClick;

public interface ExpandableSection {

    SelenideElement expandSectionButton();
    default void expandSection() {
        if (expandSectionButton().getAttribute("aria-expanded") == null || expandSectionButton().getAttribute("aria-expanded").isEmpty()) return;
        boolean isExpanded = Boolean.parseBoolean(expandSectionButton().getAttribute("aria-expanded"));
        if (!isExpanded) {
            expandSectionButton().execute(jsClick());
            expandSectionButton().shouldHave(Condition.attribute("aria-expanded", "true"));
        }
    }

}
