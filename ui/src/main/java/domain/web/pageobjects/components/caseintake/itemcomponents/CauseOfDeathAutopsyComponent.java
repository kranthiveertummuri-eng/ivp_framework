package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.ICauseOfDeathAutopsyOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.NEW;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;

public class CauseOfDeathAutopsyComponent implements ICauseOfDeathAutopsyComponent {

    private final SelenideElement patientParent, patientRecord, descriptionAsReportedFld;

    private By gridParent;
    private SelenideElement parent;
    private Grid grid;

    public CauseOfDeathAutopsyComponent(SelenideElement parent, By gridParent) {
        this.patientParent = parent.$x(".//span[contains(@id,'CSR_Patient_Death_Cause__c')]");
        this.patientRecord = patientParent.$x(".//tbody//tr");
        this.parent = parent;
        this.gridParent = By.cssSelector("[id*='CSR_Patient_Death_Cause__c'] div.slds-card");
        this.grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);
        this.descriptionAsReportedFld = $x(".//label[text() = 'Description As Reported']/following-sibling::div/input");
    }

    @Override
    public ICauseOfDeathAutopsyOverlay clickNewButton() {
        waitForHTML();
        getButtonByName(patientParent, NEW).shouldBe(Condition.enabled).execute(jsClick());
        return CaseIntakePageFactory.getCauseOfDeathAutopsyOverlay();
    }

    @Override
    public ICauseOfDeathAutopsyComponent verifyComponentExist() {
        waitForHTML();
        patientParent.scrollTo();
        waitForHTML();
        return CaseIntakePageFactory.getCauseOfDeathAutopsyComponent(parent, gridParent);
    }

    @Override
    public ICauseOfDeathAutopsyComponent isRowDisplayed(Row row, boolean isDisplayed) {
        if (isDisplayed) {
            grid.verifyRowPresent(row);
        } else {
            grid.verifyRowMissing(row);
        }
        return CaseIntakePageFactory.getCauseOfDeathAutopsyComponent(parent, gridParent);
    }

    @Override
    public ICauseOfDeathAutopsyComponent openRelatedRecord(Row row) {
        grid.jsClickOnCellWithXPath(row, gridParent, ".//button[@name = 'view']");
        return this;
    }

    @Override
    public ICauseOfDeathAutopsyComponent verifyDescriptionAsReportedValue(String value) {
        waitForHTML();
        assertEquals(descriptionAsReportedFld.getText(), value, "Description as reported has wrong value!");
        return CaseIntakePageFactory.getCauseOfDeathAutopsyComponent(parent, gridParent);
    }
}
