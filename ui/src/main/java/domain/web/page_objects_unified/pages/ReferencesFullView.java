package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class ReferencesFullView implements IReferencesFullView {

    private final SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]");

    @Override
    public IReferencesFullView verifyReferenceIdText(String referenceIdText) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Reference Id", referenceIdText);
        return UnifiedPageFactory.getReferencesFullView();
    }

    @Override
    public IReferencesFullView closeReferenceFullViewTab() {
        $$x("//div[contains(@class, 'wsTabset')]//ul[contains(@class, 'tabBarItems')]//li[contains(@class, " +
                "'oneConsoleTabItem tabItem')]//button[contains(@title, 'Close')]")
                .find(Condition.visible)
                .click();
        return UnifiedPageFactory.getReferencesFullView();
    }

    @Override
    public IReferencesFullView verifyInternalText(String internalText) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Internal / External", internalText);
        return UnifiedPageFactory.getReferencesFullView();
    }

    @Override
    public IReferencesFullView verifyTypeText(String typeText) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Type", typeText);
        return UnifiedPageFactory.getReferencesFullView();
    }

    @Override
    public IReferencesFullView verifyNoteText(String noteText) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Note", noteText);
        return UnifiedPageFactory.getReferencesFullView();
    }
}