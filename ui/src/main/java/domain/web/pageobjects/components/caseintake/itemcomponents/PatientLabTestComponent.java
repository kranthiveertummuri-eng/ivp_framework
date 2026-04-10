package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientLabTestOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.NEW;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;

public class PatientLabTestComponent implements IPatientLabTestComponent, ExpandableSection {

    private final SelenideElement patientParent, patientRecord, reactionAsReportedFld, expandCsrSection, viewAllButton;

    private By gridParent;
    private SelenideElement parent;
    private Grid grid;

    public PatientLabTestComponent(SelenideElement parent, By gridParent) {
        this.patientParent = parent.$x(".//span[contains(@id,'CSR_Patient_Lab_Test__c')]");
        this.patientRecord = patientParent.$x(".//tbody//tr");
        this.parent = parent;
        this.gridParent = By.cssSelector("[id*='CSR_Patient_Lab_Test__c'] div.slds-card");
        this.grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);
        this.reactionAsReportedFld = $x("//span[text() = 'Reaction As Reported']/following-sibling::div/lightning-formatted-text");
        this.expandCsrSection = parent.$$("h2").find(text("Patient Lab Tests")).closest("span[contains(@class,'CSR_Grid')]").$x("div//button" );
        this.viewAllButton = parent.$$("button").find(Condition.exactText("View All"));
    }
    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

    @Override
    public IPatientLabTestOverlay clickNewButton() {
        waitForHTML();
        getButtonByName(patientParent, NEW).shouldBe(Condition.enabled).execute(jsClick());
        return CaseIntakePageFactory.getPatientLabTestOverlay();
    }

    @Override
    public IPatientLabTestComponent verifyComponentExist() {
        waitForHTML();
        patientParent.scrollTo();
        waitForHTML();
        return CaseIntakePageFactory.getPatientLabTestComponent(parent, gridParent);
    }

    @Override
    public IPatientLabTestOverlay clickViewAll() {
        expandSection();
        waitForHTML();
        if (isViewAllDisplayed()) {
            viewAllButton.execute(jsClick());
        }
        return CaseIntakePageFactory.getPatientLabTestOverlay();
    }

    @Override
    public boolean isViewAllDisplayed() {
        return viewAllButton.isDisplayed();
    }

    @Override
    public IPatientLabTestComponent isRowDisplayed(Row row, boolean isDisplayed) {
        if (isDisplayed) {
            grid.verifyRowPresent(row);
        } else {
            grid.verifyRowMissing(row);
        }
        return CaseIntakePageFactory.getPatientLabTestComponent(parent, gridParent);
    }
}
