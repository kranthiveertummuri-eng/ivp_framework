package domain.web.pageobjects.pages.caseintake.redactformpage.recognizeformpage;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.page_objects_unified.pages.IDocumentViewerPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.IRedactOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import lombok.extern.java.Log;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

@Log
public class RedactFormPage implements IRedactFormPage {

    private final SelenideElement parent = $x("//div[contains(@class, 'oneWorkspace active')]").parent(),
            closeEditFromBtn = parent.$$x(".//button").findBy((attribute("title", "Close Edit form"))),
            redactFrame = $x("//iframe[contains(@title, 'Canvas IFrame') and contains(@id,'Redact')]"),
            canvasFrame = $x("//iframe[@title ='Redaction App' and contains(@id,'Redact')]"),
            redactButton = $x("//button[text() = 'Redact' and not(@type)]"),
            canvas = $x("//canvas");


    @Override
    public IRedactFormPage verifyRedactionFormOpened() {
        parent.shouldBe(visible, Duration.ofSeconds(30));
        return CaseIntakePageFactory.getWrappedRedactFormPage();
    }

    @Override
    public IRedactFormPage redactCanvas() {
        waitForHTML();
        Selenide.sleep(60000);
        canvas.shouldBe(visible, Duration.ofSeconds(60));
        actions().moveByOffset(200, 200).clickAndHold().moveByOffset(250, 250).release().build().perform();
        return this;
    }

    @Override
    public IRedactFormPage switchToFrame() {
        switchTo().frame(redactFrame.shouldBe(visible, Duration.ofSeconds(30)));
        switchTo().frame(canvasFrame.shouldBe(visible, Duration.ofSeconds(30)));
        return this;
    }

    @Override
    public IDocumentViewerPage switchOutOfFrame() {
        switchTo().defaultContent();
        switchTo().defaultContent();
        return UnifiedPageFactory.getDocumentViewerPage();
    }

    @Override
    public IRedactOverlay clickRedactButton() {
        redactButton.shouldBe(enabled, Duration.ofSeconds(10)).execute(jsClick());
        return CaseIntakePageFactory.getRedactOverlay();
    }
}
