package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientMedicalHistoryOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IMedicalHistoryFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.NEW;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;

public class ParentProductMedicalComponent implements IParentProductMedicalComponent, ExpandableSection {

    private final SelenideElement patientParent, patientRecord, reactionAsReportedFld, expandCsrSection;
    private final IIntakePageSimilarComponent parentMedicalHistoryComponent;

    private By gridParent;
    private SelenideElement parent;
    private Grid grid;

    public ParentProductMedicalComponent(SelenideElement parent, By gridParent) {
        this.parentMedicalHistoryComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Parent's Medical History", gridParent);
        this.patientParent = parent.$x(".//span[contains(@id,'CSR_Parent_Med_Hist__c')]");
        this.patientRecord = patientParent.$x(".//tbody//tr");
        this.parent = parent;
        this.gridParent = By.cssSelector("[id*='CSR_Parent_Med_Hist__c'] div.slds-card");
        this.grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);
        this.reactionAsReportedFld = $x("//span[text() = 'Reaction As Reported']/following-sibling::div/lightning-formatted-text");
        this.expandCsrSection = parent.$$("h2").find(text("Parent's Medical History")).closest("span[contains(@id,'CSR_Parent_Med_Hist__c')]").$x("div//button");
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

    @Override
    public IPatientMedicalHistoryOverlay clickNewButton() {
        waitForHTML();
        getButtonByName(patientParent, NEW).shouldBe(Condition.enabled).execute(jsClick());
        return CaseIntakePageFactory.getPatientMedicalHistoryOverlay();
    }

    @Override
    public IParentProductMedicalComponent verifyComponentExist() {
        waitForHTML();
        patientParent.scrollTo();
        waitForHTML();
        return CaseIntakePageFactory.getParentProductMedicalComponent(parent, gridParent);
    }

    @Override
    public IParentProductMedicalComponent isRowDisplayed(Row row, boolean isDisplayed) {
        if (isDisplayed) {
            if (!patientRecord.exists()) {
                expandSection();
            }
            grid.verifyRowPresent(row);
        } else {
            grid.verifyRowMissing(row);
        }
        return CaseIntakePageFactory.getParentProductMedicalComponent(parent, gridParent);
    }

    @Override
    public IMedicalHistoryFullView openRecord(String uniqueValue) {
        expandSection();
        parentMedicalHistoryComponent.openRecord(patientParent, "Condition As Reported", uniqueValue, By.xpath(".//button[@name='view']"));
        waitForHTML();
        return CaseIntakePageFactory.getParentMedicalHistoryFullView();
    }
}
