package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IDosageOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.DosageComponentModel;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static data.enums.caseintake.Button.EDIT;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class DosageInformationComponent implements IDosageInformationComponent {

    private final SelenideElement dosageInformation, dosageInformationRecords, expandCsrSection, editButton, parent;
    private By gridParent;
    private final IIntakePageSimilarComponent dosageInformationComponent;
    private final GridComponent gridComponent = new GridComponent(GlobalHeader.ACTIVE_WINDOW_PARENT);

    public DosageInformationComponent(SelenideElement parent, By gridParent) {
        this.dosageInformation = parent.$x(".//span[contains(@id,'CSR_Prod_Drug_Dosage__c')]");
        this.parent = parent;
        this.dosageInformationComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Dosage Information", gridParent);
        this.gridParent = By.cssSelector("[id*='CSR_Prod_Drug_Dosage__c'] div.slds-card");
        this.editButton = dosageInformation.$$("h2").find(matchText("Dosage Information" + ".*")).closest("span[contains(@id,'CSR_Prod_Drug_Dosage__c')]").$$("button").findBy(attribute("name", EDIT.getName().toLowerCase()));
        this.expandCsrSection = dosageInformation.$$("h2").find(text("Dosage Information")).closest("span[contains(@class,'CSR_Grid')]").$x("div//button" );
        this.dosageInformationRecords = dosageInformation.$x(".//table//tbody");
    }
    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

   @Override
    public IDosageInformationComponent verifyDosageInformationRecords(int records) {
    waitForHTML();
    if (!editButton.exists()){
        expandCsrSection.shouldBe(visible, Duration.ofSeconds(60));
        expandSection();
    }
    waitForHTML();
    List<SelenideElement> TotalRowsList = dosageInformationRecords.$$(By.tagName("tr"));
    Assert.assertEquals(TotalRowsList.size(), records, "Row Size is not same");
    return CaseIntakePageFactory.getDosageInformationComponent(parent, gridParent);
}
    @Override
    public IDosageOverlay editRow(DosageComponentModel dosageModel) {
        dosageInformationComponent.editRow(getRow(dosageModel));
        return CaseIntakePageFactory.getDosageOverlay();
    }
    @Override
    public IDosageOverlay clickOnRecord(String record) {
        gridComponent.clickOnEditButtonInRowThatContainsText(RelatedList.DOSAGE_INFORMATION.getText(), record);
        return CaseIntakePageFactory.getDosageOverlay();
    }
    @Override
    public IDosageOverlay clickOnRecord(int record){
        waitForHTML();
        if (!editButton.isDisplayed()){
            expandCsrSection.shouldBe(visible, Duration.ofSeconds(60));
            expandSection();
        }
        SelenideElement openRecord= dosageInformation.$x(".//table/tbody/tr["+ record +"]//button[@name='view']");
        openRecord.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        return CaseIntakePageFactory.getDosageOverlay();
    }
    private Row getRow(DosageComponentModel dosageModel) {
        Row.RowBuilder row = Row.builder();
        return row.cell(Cell.builder()
                        .columnName("Route of Administration")
                        .type(CellType.CONTENT)
                        .value(dosageModel.getRouteOfAdministration())
                        .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                        .build())
                .build();
    }
}
