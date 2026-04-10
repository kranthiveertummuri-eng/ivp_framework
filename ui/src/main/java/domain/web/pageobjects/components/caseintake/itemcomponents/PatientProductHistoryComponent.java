package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientProductHistoryOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IProductHistoryFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.NEW;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;

public class PatientProductHistoryComponent implements IPatientProductHistoryComponent, ExpandableSection {

    private final SelenideElement patientParent, patientRecord, reactionAsReportedFld, expandCsrSection;

    private By gridParent;
    private SelenideElement parent;
    private Grid grid;
    private final IIntakePageSimilarComponent patientParentCompnent;

    public PatientProductHistoryComponent(SelenideElement parent, By gridParent) {
        this.patientParentCompnent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Patient's Product History", gridParent);
        this.patientParent = parent.$x(".//span[contains(@id,'CSR_Patient_Drug_Hist__c')]");
        this.patientRecord = patientParent.$x(".//tbody//tr");
        this.parent = parent;
        this.gridParent = By.cssSelector("[id*='CSR_Patient_Drug_Hist__c'] div.slds-card");
        this.grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);
        this.reactionAsReportedFld = $x("//span[text() = 'Reaction As Reported']/following-sibling::div/lightning-formatted-text");
        this.expandCsrSection = patientParent.$x(".//h3/button");
    }

    @Override
    public IPatientProductHistoryOverlay clickNewButton() {
        waitForHTML();
        getButtonByName(patientParent, NEW).shouldBe(Condition.enabled).execute(jsClick());
        return CaseIntakePageFactory.getPatientProductHistoryOverlay();
    }

    @Override
    public IPatientProductHistoryOverlay editRow(int productNumber) {
        patientParentCompnent.editRow(Row.builder().build(), productNumber);
        waitForHTML();
        return CaseIntakePageFactory.getPatientProductHistoryOverlay();
    }

    @Override
    public IPatientProductHistoryComponent verifyComponentExist() {
        waitForHTML();
        patientParent.scrollTo();
        waitForHTML();
        return CaseIntakePageFactory.getPatientProductHistoryComponent(parent, gridParent);
    }

    @Override
    public IPatientProductHistoryComponent isRowDisplayed(Row row, boolean isDisplayed) {
        if (isDisplayed) {
            grid.verifyRowPresent(row);
        } else {
            grid.verifyRowMissing(row);
        }
        return CaseIntakePageFactory.getPatientProductHistoryComponent(parent, gridParent);
    }

    @Override
    public IProductHistoryFullView openRelatedRecord(String productName) {
        expandSection();
        patientParentCompnent.openRecord(patientParent, "Indication As Reported", productName, By.xpath(".//button[@name='view']"));
        waitForHTML();
        return CaseIntakePageFactory.getPatientProductHistoryFullView();
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }
}
