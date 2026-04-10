package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import static com.codeborne.selenide.Condition.ownText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class CauseOfDeathAutopsyOverlay implements ICauseOfDeathAutopsyOverlay {

    SelenideElement parent = $$x(".//h2").find(ownText("Cause of Death / Autopsy")).closest(".slds-modal__container"),
            descriptionAsReported = parent.$x(".//label[text()='Description As Reported']").parent().$x(".//input"),
            saveButton = parent.$$("button").find(Condition.exactText("Save")),
            descriptionAsReportedMedDRABrowser = parent.$x(".//label[text() = 'Description As Reported']//ancestor::div[contains(@class, 'MeddraLauncher')]//button[@title = 'MedDRA Launcher']");

    @Override
    public ICauseOfDeathAutopsyOverlay verifyPopupOpen() {
        waitForHTML();
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getCauseOfDeathAutopsyOverlay();
    }

    @Override
    public ICauseOfDeathAutopsyOverlay save() {
        saveButton.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getCauseOfDeathAutopsyOverlay();
    }

    @Override
    public ICauseOfDeathAutopsyOverlay fillDescriptionAsReported(String value) {
        descriptionAsReported.clear();
        descriptionAsReported.sendKeys(value);
        return this;
    }

    @Override
    public IMedDRABrowserOverlay openMedDRABrowser() {
        descriptionAsReportedMedDRABrowser.execute(jsClick());
        return CaseIntakePageFactory.getMedDRABrowserOverlay();
    }

    @Override
    public ICauseOfDeathAutopsyOverlay verifyDescriptionMedDRALLT(String encodedValue) {
        Selenide.sleep(1000);
        String value = parent.$x(".//label[text() = 'MedDRA LLT']/../..").getAttribute("title");
        assertEquals(value, encodedValue, "Description - MedDRA LLT has wrong value!");
        return CaseIntakePageFactory.getCauseOfDeathAutopsyOverlay();
    }

}