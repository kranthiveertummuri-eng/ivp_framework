package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.enums.caseintake.Button;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientProductHistoryOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IProductHistoryFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;
import utils.LocalizationUtils;
import utils.TimeUtils;

import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.NEW;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;

public class ParentProductHistoryComponent implements IParentProductHistoryComponent, ExpandableSection {

    private final SelenideElement patientParent, patientRecord, reactionAsReportedFld, expandCsrSection;

    private final IIntakePageSimilarComponent parentProductHistoryComponent;

    private By gridParent;
    private SelenideElement parent, substanceNewButton;
    private Grid grid;

    public ParentProductHistoryComponent(SelenideElement parent, By gridParent) {
        this.patientParent = parent.$x(".//span[contains(@id,'CSR_Parent_Drug_Hist__c')]");
        this.patientRecord = patientParent.$x(".//tbody//tr");
        this.parent = parent;
        this.gridParent = By.cssSelector("[id*='CSR_Parent_Drug_Hist__c'] div.slds-card");
        this.reactionAsReportedFld = $x("//span[text() = 'Reaction As Reported']/following-sibling::div/lightning-formatted-text");
        this.grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);
        this.expandCsrSection = patientParent.$x(".//h3/button");
        this.parentProductHistoryComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Parent's Product History", gridParent);
        this.substanceNewButton= parent.$x(".//span[contains(@id,'Drug_Hist_Substance__c')]//button[@title='"+ LocalizationUtils.translate(Button.NEW.getName()) +"']");
    }

    @Override
    public IPatientProductHistoryOverlay clickNewButton() {
        waitForHTML();
        getButtonByName(patientParent, NEW).shouldBe(Condition.enabled).execute(jsClick());
        return CaseIntakePageFactory.getPatientProductHistoryOverlay();
    }

    @Override
    public IParentProductHistoryComponent verifyComponentExist() {
        patientParent.scrollTo();
        patientParent.shouldBe(Condition.visible);
        return CaseIntakePageFactory.getParentProductHistoryComponent(parent, gridParent);
    }

    @Override
    public IParentProductHistoryComponent openRelatedRecord(Row row) {
        grid.jsClickOnCellWithXPath(row, gridParent, ".//button[@name = 'view']");
        return this;
    }

    @Override
    public IProductHistoryFullView openRecord(String uniqueValue) {
        expandSection();
        parentProductHistoryComponent.openRecord(patientParent, "Product Name As Reported", uniqueValue, By.xpath(".//button[@name='view']"));
        waitForHTML();
        return CaseIntakePageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryComponent verifyReactionAsReportedValue(String value) {
        waitForHTML();
        assertEquals(reactionAsReportedFld.getText(), value, "Reaction as reported has wrong value!");
        return CaseIntakePageFactory.getParentProductHistoryComponent(parent, gridParent);
    }

    @Override
    public IParentProductHistoryComponent isRowDisplayed(Row row, boolean isDisplayed) {
        if (isDisplayed) {
            grid.verifyRowPresent(row);
        } else {
            grid.verifyRowMissing(row);
        }
        return CaseIntakePageFactory.getParentProductHistoryComponent(parent, gridParent);
    }
    @Override
    public IParentProductHistoryComponent clickOnSubstanceInfoNewButton() {
        waitForHTML();
        substanceNewButton.shouldBe(Condition.enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return CaseIntakePageFactory.getParentProductHistoryComponent(parent, gridParent);
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

}
