package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$;
import static data.enums.caseintake.Button.CANCEL;
import static data.enums.caseintake.Button.DELETE;

public class DeleteItemOverlay extends AbstractOverlay implements IDeleteItemOverlay {
    private final SelenideElement parent = $(".modal-container.slds-modal__container "),
            deleteButton = parent.$$("button").find(exactText(DELETE.getName())),
            cancelButton = parent.$$("button").find(exactText(CANCEL.getName()));

    @Override
    public IInboxItemsPage delete() {
        deleteButton.shouldBe(enabled).click();
        return CaseIntakePageFactory.getWrappedInboxItems();
    }
}
