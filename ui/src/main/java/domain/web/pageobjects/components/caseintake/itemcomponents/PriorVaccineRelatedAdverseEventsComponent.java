package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPriorVaccineRelatedAdverseEventOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import static data.enums.caseintake.Button.NEW;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;

public class PriorVaccineRelatedAdverseEventsComponent implements IPriorVaccineRelatedAdverseEventsComponent {

    private final SelenideElement patientParent, patientRecord;

    private By gridParent;
    private SelenideElement parent;
    private Grid grid;

    public PriorVaccineRelatedAdverseEventsComponent(SelenideElement parent, By gridParent) {
        this.patientParent = parent.$x(".//span[contains(@id,'CSR_Patient_Vaccine_Hist_Reaction__c')]");
        this.patientRecord = patientParent.$x(".//tbody//tr");
        this.parent = parent;
        this.gridParent = By.cssSelector("[id*='CSR_Patient_Vaccine_Hist_Reaction__c'] div.slds-card");
        this.grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);

    }

    @Override
    public IPriorVaccineRelatedAdverseEventOverlay clickNewButton() {
        waitForHTML();
        getButtonByName(patientParent, NEW).shouldBe(Condition.enabled).execute(jsClick());
        return CaseIntakePageFactory.getPriorVaccineRelatedAdverseEventOverlay();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventsComponent verifyComponentExist() {
        waitForHTML();
        patientParent.scrollTo();
        return CaseIntakePageFactory.getPriorVaccineRelatedAdverseEventsComponent(parent, gridParent);
    }

    @Override
    public IPriorVaccineRelatedAdverseEventsComponent isRowDisplayed(Row row, boolean isDisplayed) {
        if (isDisplayed) {
            grid.verifyRowPresent(row);
        } else {
            grid.verifyRowMissing(row);
        }
        return CaseIntakePageFactory.getPriorVaccineRelatedAdverseEventsComponent(parent, gridParent);
    }
}
