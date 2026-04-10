package domain.web.pageobjects.pages.caseintake.recognizeformpage;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.frames.caseintake.IRecognizeFormFrame;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import lombok.extern.java.Log;
import utils.LocalizationUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.sleep;
import static utils.JavaScriptFunction.waitForHTML;

@Log
public class RecognizeFormPage implements IRecognizeFormPage {

    private final SelenideElement parent = $x("//div[contains(@class, 'oneWorkspace active')]").parent(),
            closeEditFromBtn = parent.$$x(".//button")
                    .findBy((attribute("title", LocalizationUtils.translate("Close Edit form"))));

    @Override
    public IRecognizeFormPage verifyRecognizeFormOpened() {
        parent.shouldBe(visible, Duration.ofSeconds(30));
        return CaseIntakePageFactory.getWrappedRecognizeFormPage();
    }

    @Override
    public IRecognizeFormFrame openRecognizeFormFrame() {
        waitForHTML();
        sleep(2000);
        Selenide.switchTo().frame(Selenide.$x("//iframe"));
        return CaseIntakePageFactory.getWrappedRecognizeFormFrame();
    }

    @Override
    public IInboxItemRecordPage closeRecognizeForm() {
        Selenide.sleep(2000);
        Selenide.switchTo().defaultContent();
        closeEditFromBtn.should(enabled).click();
        log.info("Ephesoft form is closed!");
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }
}
