package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static data.enums.caseintake.Button.CANCEL;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class ProductIndicatorFullViewEdit implements IProductIndicatorFullViewEdit {

    SelenideElement parent = $$x(".//h2").find(ownText("Product Indication")).closest(".slds-modal__container"),
            indicationAsReported = parent.$x(".//label[text()='Indication As Reported']").parent().$x(".//input"),
            saveButton = parent.$$("button").find(Condition.exactText("Save")),
            medDRABrowserIcon = parent.$$x(".//button").findBy(attribute("title", "MedDRA Launcher")),
            cancelButton = parent.$$("button").find(Condition.exactText(CANCEL.getName()));

    @Override
    public IProductIndicatorFullViewEdit verifyPopupOpen() {
        waitForHTML();
        parent.shouldBe(visible);
        return UnifiedPageFactory.getProductIndicatorFullViewEdit();
    }

    @Override
    public IProductIndicatorFullViewEdit save() {
        saveButton.execute(jsClick());
        waitForHTML();
        return UnifiedPageFactory.getProductIndicatorFullViewEdit();
    }

    @Override
    public IProductIndicatorFullViewEdit verifyIndicationMedDRALLT(String encodedValue) {
        String value = parent.$x(".//label[text() = 'Indication - MedDRA LLT']/../..").getAttribute("title");
        assertEquals(value, encodedValue, "Indication - MedDRA LLT has wrong value!");
        return UnifiedPageFactory.getProductIndicatorFullViewEdit();
    }

    @Override
    public IProductIndicatorFullViewEdit fillProductIndicator(String value) {
        indicationAsReported.clear();
        indicationAsReported.sendKeys(value);
        return this;
    }

    @Override
    public IMedDRABrowserOverlay openMedDRABrowser() {
        medDRABrowserIcon.execute(jsClick());
        return CaseIntakePageFactory.getMedDRABrowserOverlay();
    }

    @Override
    public IProductIndicatorFullViewEdit cancel() {
        cancelButton.execute(jsClick());
        waitForHTML();
        return UnifiedPageFactory.getProductIndicatorFullViewEdit();
    }
}