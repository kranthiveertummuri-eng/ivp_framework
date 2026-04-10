package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientMedicalHistoryOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IMedicalHistoryFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.NEW;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;

public class PatientProductMedicalComponent implements IPatientProductMedicalComponent, ExpandableSection {

    private final SelenideElement patientParent, patientRecord, reactionAsReportedFld, expandCsrSection;
    private final IIntakePageSimilarComponent patientMedicalComponentComponent;

    private By gridParent;
    private SelenideElement parent;
    private Grid grid;

    public PatientProductMedicalComponent(SelenideElement parent, By gridParent) {
        this.patientMedicalComponentComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Patient's Medical History", gridParent);
        this.patientParent = parent.$x(".//span[contains(@id,'CSR_Patient_Med_Hist__c')]");
        this.patientRecord = patientParent.$x(".//tbody//tr");
        this.parent = parent;
        this.gridParent = By.cssSelector("[id*='CSR_Patient_Med_Hist__c'] div.slds-card");
        this.grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);
        this.reactionAsReportedFld = $x("//span[text() = 'Reaction As Reported']/following-sibling::div/lightning-formatted-text");
        this.expandCsrSection = patientParent.$x(".//h3/button");
    }

    @Override
    public IPatientMedicalHistoryOverlay clickNewButton() {
        waitForHTML();
        getButtonByName(patientParent, NEW).shouldBe(Condition.enabled).execute(jsClick());
        return CaseIntakePageFactory.getPatientMedicalHistoryOverlay();
    }

    @Override
    public IPatientProductMedicalComponent verifyComponentExist() {
        waitForHTML();
        patientParent.scrollTo();
        waitForHTML();
        return CaseIntakePageFactory.getPatientProductMedicalComponent(parent, gridParent);
    }

    @Override
    public IMedicalHistoryFullView openRecord(Row row) {
        expandSection();
        grid.jsClickOnElementInRow(row, new GridLocator(By.cssSelector(".slds-truncate")));
        patientMedicalComponentComponent.clickRowLink(row);
        waitForHTML();
        return CaseIntakePageFactory.getPatientMedicalHistoryFullView();
    }

    @Override
    public IMedicalHistoryFullView openRecord(String uniqueValue) {
        expandSection();
        patientMedicalComponentComponent.openRecord(patientParent, "Condition As Reported", uniqueValue, By.xpath(".//button[@name='view']"));
        waitForHTML();
        return CaseIntakePageFactory.getPatientMedicalHistoryFullView();
    }

    @Override
    public IPatientProductMedicalComponent isRowDisplayed(Row row, boolean isDisplayed) {
        if (isDisplayed) {
            grid.verifyRowPresent(row);
        } else {
            grid.verifyRowMissing(row);
        }
        return CaseIntakePageFactory.getPatientProductMedicalComponent(parent, gridParent);
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }
}
