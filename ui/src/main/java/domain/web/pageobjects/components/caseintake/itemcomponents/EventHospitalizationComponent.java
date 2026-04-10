package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IEventHospitalizationsOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.NEW;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;

public class EventHospitalizationComponent implements IEventHospitalizationComponent {

    private final SelenideElement patientParent, patientRecord;

    private By gridParent;
    private SelenideElement parent;
    private Grid grid;

    public EventHospitalizationComponent(SelenideElement parent, By gridParent) {
        this.patientParent =$x(".//span[contains(@id,'CSR_Reaction_Hospitalization__c')]");
        this.patientRecord = patientParent.$x(".//tbody//tr");
        this.parent = parent;
        this.gridParent = By.cssSelector("[id*='CSR_Reaction_Hospitalization__c'] div.slds-card");
        this.grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);

    }

    @Override
    public IEventHospitalizationsOverlay clickNewButton() {
        waitForHTML();
        getButtonByName(patientParent, NEW).shouldBe(Condition.enabled).execute(jsClick());
        return CaseIntakePageFactory.getEventHospitalizationOverlay();
    }

    @Override
    public IEventHospitalizationComponent verifyComponentExist() {
        waitForHTML();
        patientParent.scrollTo();
        return CaseIntakePageFactory.getEventHospitalizationComponent(parent, gridParent);
    }

    @Override
    public IEventHospitalizationComponent isRowDisplayed(Row row, boolean isDisplayed) {
        if (isDisplayed) {
            grid.verifyRowPresent(row);
        } else {
            grid.verifyRowMissing(row);
        }
        return CaseIntakePageFactory.getEventHospitalizationComponent(parent, gridParent);
    }

    @Override
    public IEventHospitalizationsOverlay openRelatedRecord(Row row) {
        grid.jsClickOnCellWithXPath(row, gridParent, ".//button[@name = 'view']");
        return CaseIntakePageFactory.getEventHospitalizationOverlay();
    }

    @Override
    public IEventHospitalizationsOverlay editRecord(Row row) {
        grid.jsClickOnCellWithXPath(row, gridParent, ".//button[@name='edit']");
        return CaseIntakePageFactory.getEventHospitalizationOverlay();
    }
}
