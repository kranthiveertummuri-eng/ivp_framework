package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import utils.LocalizationUtils;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Selenide.$;
import static utils.JavaScriptFunction.jsClick;

public class CreateNewCategaroryOverlay extends AbstractOverlay implements ICreateNewCategoryOverlay {
    private final SelenideElement parent = $(".modal-container.slds-modal__container "),
            createInputField = parent.$x(".//input[@name='title']"),
            btnSave = parent.$x(".//*[text()='" + LocalizationUtils.translate(UIStrings.SAVE) + "']"),
            listApiField = parent.$x(".//input[contains(@id,'input-')][@name='developerName']");

    @Override
    public IInboxItemsPage create( String categoryName) {
        createInputField.shouldBe(enabled).setValue(categoryName);
        btnSave.shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedInboxItems();
    }
}
