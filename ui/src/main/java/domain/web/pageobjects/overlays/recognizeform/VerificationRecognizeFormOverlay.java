package domain.web.pageobjects.overlays.recognizeform;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.recognizeformpage.IRecognizeFormPage;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static utils.JavaScriptFunction.jsClick;

public class VerificationRecognizeFormOverlay extends AbstractOverlay implements IVerificationRecognizeFormOverlay {

    private final SelenideElement parent = $("#rv-validation-confirmationDialog"),
            okBtn = parent.$x(".//div[text()='OK']"),
            cancelBtn = parent.$x(".//div[text()='CANCEL']");

    @Override
    public IVerificationRecognizeFormOverlay verifyPopupDisplayed() {
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedVerificationRecognizeFormOverlay();
    }

    @Override
    public IRecognizeFormPage ok() {
        okBtn.shouldBe(enabled, Duration.ofSeconds(30)).execute(jsClick());
        return CaseIntakePageFactory.getWrappedRecognizeFormPage();
    }

    @Override
    public IRecognizeFormPage cancel() {
        cancelBtn.click();
        return CaseIntakePageFactory.getWrappedRecognizeFormPage();
    }
}
