package domain.web.pageobjects.overlays.submissions.reportscheduler;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.report.IReportPageBoxPreviewLayoutFrame;
import helpers.EnvironmentHelper;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.waitForHTML;


public class ValidationErrorOverlay implements IValidationErrorOverlay {

    private final SelenideElement parent = $x(".//h1[text()='E2B Validation Report' or text()='Report Preview']")
            .closest(".slds-modal__container"),
            clickHere_Btn=parent.$x(".//a[contains(text(),'Click Here')]");


    @Override
    public IReportPageBoxPreviewLayoutFrame getReportPageBoxPreviewLayoutFrame() {
        waitForHTML();
        return SubmissionsPageFactory.getReportPageBoxPreviewLayoutFrame();
    }

    @Override
    public void ClickButtonInValidationWindow() {
        clickHere_Btn
                .shouldBe(Condition.exist, Duration.ofSeconds(100))
                .click();
    }

}
