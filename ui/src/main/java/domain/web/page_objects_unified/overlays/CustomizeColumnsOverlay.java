package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import utils.LocalizationUtils;

import java.util.List;

import static com.codeborne.selenide.Selenide.$x;

public class CustomizeColumnsOverlay implements ICustomizeColumnsOverlay {
    private final SelenideElement modalParent = $x(".//div[contains(@class, 'open active')]//div[@class='modal-container slds-modal__container']");

    private final ElementsCollection availableList = modalParent.$$x(".//div[./span[text()='" + LocalizationUtils.translate(UIStrings.AVAILABLE) + "']]//li//span[@title]");
    private final ElementsCollection selectedList = modalParent.$$x(".//div[./span[text()='" + LocalizationUtils.translate(UIStrings.SELECTED) + "']]//li//span[@title]");

    private final OverlaysComponent overlaysComponent = new OverlaysComponent(modalParent);

    @Override
    public ICustomizeColumnsOverlay verifyAvailableValues(final List<String> availableValues) {
        availableList.shouldHave(CollectionCondition.texts(availableValues).because("Wrong available options"));
        return UnifiedPageFactory.getCustomizeColumnsDialog();
    }

    @Override
    public void clickSave() {
        overlaysComponent.clickButton(LocalizationUtils.translate(UIStrings.SAVE));
    }

    @Override
    public ICustomizeColumnsOverlay selectValues(final List<String> values) {
        values.forEach(this::selectValue);
        return UnifiedPageFactory.getCustomizeColumnsDialog();
    }

    @Override
    public ICustomizeColumnsOverlay selectValue(final String value) {
        availableList.findBy(Condition.text(value)).click();
        overlaysComponent.clickButton(LocalizationUtils.translate(UIStrings.MOVE_SELECTION_TO_SELECTED));
        return UnifiedPageFactory.getCustomizeColumnsDialog();
    }
    @Override
    public ICustomizeColumnsOverlay moveToAvailable(final String value) {
        selectedList.findBy(Condition.text(value)).click();
        overlaysComponent.clickButton(LocalizationUtils.translate(UIStrings.MOVE_SELECTION_TO_AVAILABLE));
        return UnifiedPageFactory.getCustomizeColumnsDialog();
    }
}
