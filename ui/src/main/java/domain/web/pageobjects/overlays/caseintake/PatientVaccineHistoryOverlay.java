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

public class PatientVaccineHistoryOverlay implements IPatientVaccineHistoryOverlay {

    SelenideElement parent = $$x(".//h2").find(ownText("Patient's Vaccine History")).closest(".slds-modal__container"),
            productNameAsReported = parent.$x(".//label[text()='Product Name as Reported']").parent().$x(".//input"),
            saveButton = parent.$$("button").find(Condition.exactText("Save")),
            cpdBrowserIcon = parent.$$x(".//button").findBy(attribute("title", "Company Product Browser")),
            whoDrugBrowserIcon = parent.$$x(".//button").findBy(attribute("title", "WHODrug Browser"));

    @Override
    public IPatientVaccineHistoryOverlay verifyPopupOpen() {
        waitForHTML();
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getPatientVaccineHistoryOverlay();
    }

    @Override
    public IPatientVaccineHistoryOverlay save() {
        saveButton.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getPatientVaccineHistoryOverlay();
    }

    @Override
    public IPatientVaccineHistoryOverlay fillProductNameAsReported(String value) {
        productNameAsReported.clear();
        productNameAsReported.sendKeys(value);
        return this;
    }

    @Override
    public ICPDBrowserOverlay openCPDBrowser() {
        cpdBrowserIcon.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getCPDBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay openWhoDrugBrowser() {
        whoDrugBrowserIcon.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWhoDrugBrowserOverlay();
    }
}