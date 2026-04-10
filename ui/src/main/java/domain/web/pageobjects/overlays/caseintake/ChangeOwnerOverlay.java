package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.*;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.SeleniumUtils.*;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class ChangeOwnerOverlay extends AbstractOverlay implements IChangeOwnerOverlay {

    private final SelenideElement parent = $$x("//h1 | //h2").find(Condition.partialText(LocalizationUtils.translate("Change"))).closest(".slds-modal__container"),
            parentOwner = $x(".//*[contains(@class,'slds-modal__container')]"),
            searchOwner = parent.$("input[type='text']"),
            submitBtn = parentOwner.$$("button").find(or("submitOrSave", exactText("Submit"), exactText(LocalizationUtils.translate("Change Owner")))),
            searchResult = parent.$("div.slds-dropdown"),
            ownerTypeIcon = parent.$("div.entityMenu"),
            cancelBtn = parentOwner.$$("button").find(exactText(LocalizationUtils.translate("Cancel"))),
            sendNotificationEmail = parent.$x(".//div[./label[normalize-space()='Send notification email']]//input"),
            warningMessage = parent.$("div.slds-theme_error li"),
            closeBtn = parent.$$("button").findBy(Condition.or("Condition", attribute("title", LocalizationUtils.translate("Close this window")), attribute("title", LocalizationUtils.translate("Close")))),
            numberOfSelectedRecordsMessage = parent.$x(".//div[@class='colorBorder']//div[contains(@class, 'slds-p-around--x-small')]"),
            dvrErrorMassage = parentOwner.$x(".//force-change-owner-error/div/span"),
            warningMessageCP = parent.$x(".//div[contains(@class,slds-theme_error)]/span"),
            submit = parentOwner.$x(".//button[@title='Submit']");

    private final ElementsCollection selectedOwner = parent.$("div[role='listbox']").$$("li"),
            searchResults = searchResult.$$("span.slds-listbox__option-text");

    @Override
    public IChangeOwnerOverlay searchOwner(String owner) {
        searchOwner.click();
        searchOwner.sendKeys(owner);
        Selenide.sleep(3000);
//        WaitUtils.waitForSpinnerToDisappear();
        return this;
    }

    @Override
    public IChangeOwnerOverlay selectOwner(String owner) {
        waitUntil(sendNotificationEmail, enabled);
        sendNotificationEmail.execute(JavaScriptFunction.jsClick());
        searchOwner(owner);
        SelenideElement selectOwner = parent.$x(".//*[text()='" +owner +"'] | .//div[@title='"+owner+"']");
        selectOwner.shouldBe(Condition.visible,TimeUtils.TIMEOUT_L).click();
//        selectedOwner.findBy(text(owner)).click();
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }
    @Override
    public IChangeOwnerOverlay selectOwnerType(String ownerType) {
        waitUntil(sendNotificationEmail, enabled);
        ownerTypeIcon.click();
        Selenide.$x(". //a[@role='menuitem'][@title='" + ownerType + "']").click();
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public IInboxItemRecordPage save() {
        submitBtn.shouldBe(enabled, visible).execute(JavaScriptFunction.jsClick());
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage cancel() {
        cancelBtn.shouldBe(enabled).execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IChangeOwnerOverlay verifyUsers(List<String> users) {
        searchOwner.click();
        searchResults.shouldHave(CollectionCondition.exactTexts(users));
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public IChangeOwnerOverlay verifyAbilityToChangeOwner(boolean state) {
        $(".slds-notify li").shouldHave(exist);
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public IChangeOwnerOverlay verifyWarningMessage(String message) {
        warningMessage.shouldHave(text(message));
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public IChangeOwnerOverlay verifyChangeOwnerPopupDisplayed() {
        verifyElementDisplayed(parent, true);
        return this;
    }

    @Override
    public IChangeOwnerOverlay verifyChangeOwnerPopupTitle(String expectedTitle) {
        $x(".//div[contains(@class, 'ChangeOwner')]//*[@role='dialog']//header")
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .shouldHave(text(expectedTitle));
        return this;
    }

    @Override
    public IChangeOwnerOverlay clickSave() {
        submitBtn.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(JavaScriptFunction.jsClick());
        return this;
    }

    @Override
    public IInboxItemRecordPage close() {
        cancelBtn.shouldBe(enabled).execute(JavaScriptFunction.jsClick());
        JavaScriptFunction.waitForHTML();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IChangeOwnerOverlay verifySendNotificationChecked(boolean isChecked) {
        verifyCheckboxChecked(sendNotificationEmail, isChecked);
        return this;
    }

    @Override
    public IChangeOwnerOverlay verifyCloseBtnDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(closeBtn, isDisplayed);
        return this;
    }

    @Override
    public IChangeOwnerOverlay verifyCancelBtnDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(cancelBtn, isDisplayed);
        return this;
    }

    @Override
    public IChangeOwnerOverlay verifyChangeOwnerBtnDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(submitBtn, isDisplayed);
        return this;
    }

    @Override
    public IChangeOwnerOverlay verifySearchPeopleFieldDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(searchOwner, isDisplayed);
        return this;
    }

    @Override
    public IChangeOwnerOverlay verifySendNotificationCheckboxDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(sendNotificationEmail, isDisplayed);
        return this;
    }

    @Override
    public IChangeOwnerOverlay verifyNumberOfSelectedRecords(int count) {
        numberOfSelectedRecordsMessage.shouldHave(text(String.format("You've selected %s record", count)));
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public void clickCloseButton() {
        closeBtn.click();
    }

    @Override
    public void clickCancelButton() {
        cancelBtn.click();
        TimeUtils.waitABit();
    }

    @Override
    public IChangeOwnerOverlay verifyDVRErrorMessage(String message) {
        dvrErrorMassage.shouldHave(exactText(message));
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public IChangeOwnerOverlay clickSubmit() {
        submitBtn.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(JavaScriptFunction.jsClick());
        return this;
    }

    @Override
    public IChangeOwnerOverlay verifyWarningMessageCp(String message) {
        warningMessageCP.shouldHave(text(message));
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }
}
