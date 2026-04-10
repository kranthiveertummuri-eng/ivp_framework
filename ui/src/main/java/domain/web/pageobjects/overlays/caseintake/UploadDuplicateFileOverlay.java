package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.CREATE_NEW;
import static data.enums.caseintake.Button.REPLACE;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.getButtonByName;
import static utils.SeleniumUtils.verifyElementDisplayed;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class UploadDuplicateFileOverlay extends AbstractOverlay implements IUploadDuplicateFileOverlay {
    private final static String WARNING = "Document with same name already exists. Do you wish to continue replacing the existing document?";
    private final SelenideElement parent = $x("//div[@class='c-replacement-content']//ancestor::section[@role='dialog']"),
            warningField = parent.$$x(".//div[contains(@class,'slds-theme_error')]").findBy(text(WARNING));

    @Override
    public IUploadDuplicateFileOverlay verifyReplaceBtnDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(getButtonByName(parent, REPLACE), isDisplayed);
        return CaseIntakePageFactory.getWrappedUploadDuplicateFileOverlay();
    }

    @Override
    public IUploadDuplicateFileOverlay verifyCreateNewBtnDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(getButtonByName(parent, CREATE_NEW), isDisplayed);
        return CaseIntakePageFactory.getWrappedUploadDuplicateFileOverlay();
    }

    @Override
    public IUploadDuplicateFileOverlay verifyWarningDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(warningField, isDisplayed);
        return CaseIntakePageFactory.getWrappedUploadDuplicateFileOverlay();
    }

    @Override
    public IUploadDuplicateFileOverlay verifyWarningMessage(String message) {
        warningField.shouldHave(text(message), Duration.ofSeconds(15));
        return CaseIntakePageFactory.getWrappedUploadDuplicateFileOverlay();
    }

    @Override
    public void createNew() {
        getButtonByName(parent, CREATE_NEW).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear(120000);
    }

    @Override
    public void replace() {
        getButtonByName(parent, REPLACE).shouldBe(enabled, Duration.ofSeconds(60)).execute(jsClick());
        waitForSpinnerToDisappear(120000);
    }
}
