package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.*;
import data.picklists.PatientRelationEnum;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class PriorVaccineRelatedAdverseEventOverlay implements IPriorVaccineRelatedAdverseEventOverlay {

    SelenideElement parent = $$x(".//h2").find(exactText("New Prior Vaccine Related Adverse Event")).closest(".slds-modal__container"),
            productNameAsReported = parent.$x(".//label[text()='Product Name as Reported']").parent().$x(".//input"),
            aeAsReported = parent.$x(".//label[text()='AE as Reported']").parent().$x(".//input"),
            patientRelationDropdown = parent.$x(".//label[text()='Patient Relation']").parent().$x(".//input"),
            saveButton = parent.$$("button").find(Condition.exactText("Save")),
            whoDrugBrowserIcon = parent.$$x(".//button").findBy(attribute("title", "WHODrug Browser")),
            aeAsReportedMedDRABrowser = parent.$x(".//label[text() = 'AE as Reported']//ancestor::div[contains(@class, 'MeddraLauncher')]//button");

    private final ElementsCollection patientRelationOptions = parent.$$x(".//span[@class = 'slds-media__body']");

    @Override
    public IPriorVaccineRelatedAdverseEventOverlay verifyPopupOpen() {
        waitForHTML();
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getPriorVaccineRelatedAdverseEventOverlay();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventOverlay save() {
        saveButton.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getPriorVaccineRelatedAdverseEventOverlay();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventOverlay fillProductNameAsReported(String value) {
        productNameAsReported.clear();
        productNameAsReported.sendKeys(value);
        return this;
    }

    @Override
    public IPriorVaccineRelatedAdverseEventOverlay fillAEAsReported(String value) {
        aeAsReported.clear();
        aeAsReported.sendKeys(value);
        return this;
    }

    @Override
    public IPriorVaccineRelatedAdverseEventOverlay selectPatientRelation(PatientRelationEnum value) {
        patientRelationDropdown.shouldBe(enabled).execute(jsClick());
        patientRelationOptions.shouldHave(CollectionCondition.sizeGreaterThan(0))
                .find(Condition.exactText(value.getName()))
                .execute(jsClick());
        return this;
    }

    @Override
    public IWhoDrugBrowserOverlay openWhoDrugBrowser() {
        whoDrugBrowserIcon.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IMedDRABrowserOverlay openMedDRABrowser() {
        aeAsReportedMedDRABrowser.execute(jsClick());
        return CaseIntakePageFactory.getMedDRABrowserOverlay();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventOverlay verifyAEAsReportedMedDRALLT(String encodedValue) {
        Selenide.sleep(1000);
        String value = parent.$x(".//label[text() = 'AE - MedDRA LLT']/../..").getAttribute("title");
        assertEquals(value, encodedValue, "AE - MedDRA LLT has wrong value!");
        return CaseIntakePageFactory.getPriorVaccineRelatedAdverseEventOverlay();
    }
}