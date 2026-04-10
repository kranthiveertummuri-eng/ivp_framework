package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.TimeUtils;

import java.io.File;
import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.switchTo;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.verifyElementDisplayed;
import static utils.SeleniumUtils.verifyElementEnabled;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class UploadOverlay implements IUploadOverlay {
    private final SelenideElement parent = $x("//div[@class ='slds-modal__container ' and .//h2[text()='" + UIStrings.UPLOAD_FILE + "']]"),
            filePlaceholder = $x(".//input[@type='file']"),
            frame = $x(".//iframe"),
            cancelButton = $x(".//button/span[text()='" + UIStrings.CANCEL + "']"),
            closeButton = $x(".//button[@title='" + UIStrings.CLOSE + "']"),
            cancelThisUploadButton = $x(".//button[@aria-label='" + UIStrings.CANCEL_THIS_UPLOAD + "']"),
            uploadButton = $x(".//button/span[text()='" + UIStrings.UPLOAD + "']");

    @Override
    public IUploadOverlay upload(File file) {
        switchTo().frame(frame);
        filePlaceholder.uploadFile(file);
        switchTo().defaultContent();
        return CaseIntakePageFactory.getUploadOverlay();
    }

    @Override
    public IInboxItemRecordPage clickUpload() {
        switchTo().frame(frame);
        uploadButton.shouldBe(enabled, Duration.ofSeconds(30)).click();
        waitForSpinnerToDisappear();
        switchTo().defaultContent();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }
    @Override
    public IUploadOverlay verifyUploadButtonEnabled(boolean isEnabled) {
        switchTo().frame(frame);
        verifyElementEnabled(uploadButton, isEnabled);
        switchTo().defaultContent();
        return CaseIntakePageFactory.getUploadOverlay();
    }

    @Override
    public IUploadOverlay clickOnCancelButton() {
        switchTo().frame(frame);
        cancelButton.shouldBe(enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        switchTo().defaultContent();
        return CaseIntakePageFactory.getUploadOverlay();
    }

    @Override
    public IUploadOverlay clickOnCancelThisUploadButton() {
        switchTo().frame(frame);
        cancelThisUploadButton.shouldBe(enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        switchTo().defaultContent();
        return CaseIntakePageFactory.getUploadOverlay();
    }

    @Override
    public IUploadOverlay clickOnCloseButton() {
        closeButton.shouldBe(enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return CaseIntakePageFactory.getUploadOverlay();
    }

    @Override
    public IUploadOverlay verifyPopupOpen() {
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getUploadOverlay();
    }

    @Override
    public IUploadOverlay verifyIsFileDisplayed(String filename, boolean isDisplayed) {
        switchTo().frame(frame);
        SelenideElement file = $x("//div[contains(@class, 'Table__rowColumn')]//div/span[text()='"+filename+"']");
        verifyElementDisplayed(file, isDisplayed);
        switchTo().defaultContent();
        return CaseIntakePageFactory.getUploadOverlay();
    }
}
