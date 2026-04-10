package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICPDBrowserOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class ParentProductHistoryOverlay implements IParentProductHistoryOverlay {

    SelenideElement parent = $$x(".//h2").find(ownText("Product History")).closest(".slds-modal__container"),
            productNameAsReported = parent.$x(".//label[text()='Product Name As Reported']").parent().$x(".//input"),
            saveButton = parent.$$("button").find(Condition.exactText("Save")),
            cpdBrowserIcon = parent.$$x(".//button").findBy(attribute("title", "Company Product Browser")),
            whoDrugBrowserIcon = parent.$$x(".//button").findBy(attribute("title", "WHODrug Browser"));

    @Override
    public IParentProductHistoryOverlay verifyPopupOpen() {
        waitForHTML();
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getParentProductHistoryOverlay();
    }

    @Override
    public IParentProductHistoryOverlay save() {
        saveButton.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getParentProductHistoryOverlay();
    }

    @Override
    public IParentProductHistoryOverlay fillStartDate(String startDate) {
        return null;
    }

    @Override
    public IParentProductHistoryOverlay fillEndDate(String endDate) {
        return null;
    }

    @Override
    public IParentProductHistoryOverlay fillReactionAsReported(String reactionAsReported) {
        return null;
    }

    @Override
    public IParentProductHistoryOverlay fillIndicationAsReported(String indicationAsReported) {
        return null;
    }

    @Override
    public IParentProductHistoryOverlay fillProductNameAsReported(String value) {
        productNameAsReported.clear();
        productNameAsReported.sendKeys(value);
        return this;
    }

    @Override
    public ICPDBrowserOverlay openCPDBrowser() {
        cpdBrowserIcon.execute(jsClick());
        return CaseIntakePageFactory.getCPDBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay openWhoDrugBrowser() {
        whoDrugBrowserIcon.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWhoDrugBrowserOverlay();
    }
}