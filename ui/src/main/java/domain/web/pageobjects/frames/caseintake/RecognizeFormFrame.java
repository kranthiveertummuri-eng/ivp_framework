package domain.web.pageobjects.frames.caseintake;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.frames.AbstractFrame;
import domain.web.pageobjects.overlays.recognizeform.IVerificationRecognizeFormOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;
import utils.TimeUtils;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Selenide.$;
import static utils.JavaScriptFunction.jsClick;

public class RecognizeFormFrame extends AbstractFrame implements IRecognizeFormFrame {

    private final SelenideElement parent = $("body"),
            popup = parent.$("#rv-validation-confirmationDialog"),
            validateBtn = parent.$("#rv-Review-Validate-Batch"),
            documentType = parent.$x(".//input[@id='rv-documentType-comboBox-input']");
    private final SelenideElement reviewButton = parent.$x(".//td[@title='Review']");


    @Override
    public IVerificationRecognizeFormOverlay validate() {
        for (int i = 0; i < 200; i++) {
            Selenide.sleep(1000);
            if (!popup.exists())
                clickValidate();
            else
                break;
        }
        return CaseIntakePageFactory.getWrappedVerificationRecognizeFormOverlay();
    }
    @Override
    public IRecognizeFormFrame selectDocumentType(String formType){
        Selenide.sleep(1000);
        documentType.click();
        Selenide.sleep(1000);
        documentType.setValue(formType);
     return CaseIntakePageFactory.getWrappedRecognizeFormFrame();
    }

    private void clickValidate() {
        validateBtn.should(Condition.enabled).click(ClickOptions.usingJavaScript());
        Selenide.sleep(100);
    }
    @Override
    public IVerificationRecognizeFormOverlay validateAllFields() {
        while (!popup.exists()) {
            validate();
        }
        return CaseIntakePageFactory.getWrappedVerificationRecognizeFormOverlay();
    }
    @Override
    public IVerificationRecognizeFormOverlay clickReview() {
        reviewButton.shouldBe(Condition.visible, TimeUtils.TIMEOUT_XXL).shouldBe(enabled, TimeUtils.TIMEOUT_XXL);
        for (int i = 0; i < 10; i++) {
            if (reviewButton.exists()) {
                reviewButton.click();
            }
        }
        return CaseIntakePageFactory.getWrappedVerificationRecognizeFormOverlay();
    }

}