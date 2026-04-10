package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.*;
import data.constans.UIStrings;
import data.enums.caseintake.Button;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.TimeUtils;

import static utils.JavaScriptFunction.jsClick;

public class QuickActionsErrorOverlay implements IQuickActionsErrorOverlay{
    private final SelenideElement parent = Selenide.$x("//div[contains(@class, 'forceDockingPanel--massError')]/div");
    private final SelenideElement close=parent.$x(".//button//span[text()='"+ Button.CLOSE.getName()+"']");
    private final SelenideElement selectAllCheckbox=parent.$x(".//span[text()='"+ UIStrings.SELECT_ALL +"']//parent::label");
    private final SelenideElement dismiss=parent.$x(".//button[text()='"+Button.DISMISS.getName()+"']");
    private final SelenideElement dismissAndClose=parent.$x(".//button[text()='"+Button.DISMISS_AND_CLOSE.getName()+"']");
    private final ElementsCollection tableRows = parent.$$x(".//table/tbody/tr");
    @Override
    public void verifyDialogIsNotShown() {
        parent.shouldNot(Condition.visible, TimeUtils.TIMEOUT_XL);
    }
    @Override
    public IQuickActionsErrorOverlay verifyDialogIsShown() {
        parent.shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getQuickActionsErrorOverlay();
    }
    @Override
    public IQuickActionsErrorOverlay verifyRecordErrorMessage(String record, String errorMessage) {
        parent.$x(".//table//th[.//lightning-base-formatted-text[text()='"+ record +"']]//following-sibling::td//lightning-base-formatted-text")
                .shouldBe(Condition.exactText(errorMessage), TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getQuickActionsErrorOverlay();
    }
    @Override
    public IQuickActionsErrorOverlay clickOnClose() {
        close.shouldBe(Condition.visible).execute(jsClick());
        return UnifiedPageFactory.getQuickActionsErrorOverlay();
    }
    @Override
    public IQuickActionsErrorOverlay clickOnSelectAll() {
        selectAllCheckbox.shouldBe(Condition.visible).execute(jsClick());
        return UnifiedPageFactory.getQuickActionsErrorOverlay();
    }
    @Override
    public IQuickActionsErrorOverlay verifyDismissDisabled() {
        dismiss.shouldNotBe(Condition.enabled, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getQuickActionsErrorOverlay();
    }
    @Override
    public IQuickActionsErrorOverlay clickOnDismissAndCloseButton() {
        dismissAndClose.shouldBe(Condition.enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return UnifiedPageFactory.getQuickActionsErrorOverlay();
    }
    @Override
    public IQuickActionsErrorOverlay verifyTableSize(int size) {
        tableRows.shouldHave().shouldHave(CollectionCondition.size(size));
        return UnifiedPageFactory.getQuickActionsErrorOverlay();
    }
}
