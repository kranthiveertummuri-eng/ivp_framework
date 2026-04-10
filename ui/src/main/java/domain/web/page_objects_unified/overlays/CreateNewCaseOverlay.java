package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import utils.JavaScriptFunction;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.*;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.*;

public class CreateNewCaseOverlay extends AbstractOverlay implements ICreateNewCaseOverlay {

    private final SelenideElement parent = $$("h2").find(Condition.exactText("Create New Case")).closest(".slds-modal__container"),
            toasterParent = $x("//div[@class='forceVisualMessageQueue']"),
            toasterMessage = toasterParent.$x(".//span[@class='toastMessage forceActionsText']");
    private final ElementsCollection warnings = parent.$$x(".//div[contains(@class,'warning-table-row')]");

    @Override
    public ICreateNewCaseOverlay isNoBtnDisplayed() {
        verifyElementDisplayed(getButtonByName(parent, NO), true);
        return this;
    }

    @Override
    public ICreateNewCaseOverlay verifyYesBtnDisplayed() {
        verifyElementDisplayed(getButtonByName(parent, YES), true);
        return UnifiedPageFactory.getCreateNewCaseOverlay();
    }

    @Override
    public IIntakeItemRecordPage clickNo() {
        getButtonByName(parent, NO).execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public void clickYes() {
        getButtonByName(parent, YES).execute(JavaScriptFunction.jsClick());
    }

    @Override
    public ICreateNewCaseOverlay isPopupOpen() {
        verifyElementDisplayed(parent, true);
        return this;
    }

    @Override
    public ICreateNewCaseOverlay verifyProceedBtnDisplayed() {
        verifyElementDisplayed(getButtonByName(parent, PROCEED_ANYWAY), true);
        return UnifiedPageFactory.getCreateNewCaseOverlay();
    }

    @Override
    public ICreateNewCaseOverlay verifyGoBackBtnDisplayed() {
        verifyElementDisplayed(getButtonByName(parent, GO_BACK), true);
        return UnifiedPageFactory.getCreateNewCaseOverlay();
    }

    @Override
    public IIntakeItemRecordPage proceedAnyway() {
        getButtonByName(parent, PROCEED_ANYWAY).execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage goBack() {
        getButtonByName(parent, GO_BACK).execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public ICreateNewCaseOverlay verifyMessageDisplayed(String message) {
        warnings.findBy(text(message)).shouldBe(visible);
        return UnifiedPageFactory.getCreateNewCaseOverlay();
    }

    @Override
    public ICreateNewCaseOverlay verifyErrorDisplayed(String errorMessage) {
        waitUntil(toasterMessage, visible);
        toasterMessage.shouldHave(text(errorMessage));
        return UnifiedPageFactory.getCreateNewCaseOverlay();
    }

    @Override
    public boolean isProceedAnyWayBtnDisplayed() {
        waitForHTML();
//        tryWaitUntil(getButtonByName(parent, PROCEED_ANYWAY), visible, Duration.ofSeconds(10));
        return getButtonByName(parent, PROCEED_ANYWAY).isDisplayed();
    }
}
