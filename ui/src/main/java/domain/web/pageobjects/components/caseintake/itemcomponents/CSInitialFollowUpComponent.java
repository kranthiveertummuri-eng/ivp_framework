package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.caseintake.IntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IInitialFollowUpOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;
import utils.WaitUtils;

import static com.codeborne.selenide.Condition.*;
import static data.enums.caseintake.Button.DELETE;
import static data.enums.caseintake.Button.EDIT;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByAttributeName;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class CSInitialFollowUpComponent implements ICSInitialFollowUpComponent, ExpandableSection {

    private final IIntakePageSimilarComponent initialFollowUpComponent;
    private final SelenideElement initialFollowUpParent;
    private final SelenideElement editButton;
    private final SelenideElement deleteButton;
    private final SelenideElement expandCsrSection;

    public CSInitialFollowUpComponent(SelenideElement parent, By gridParent) {
        this.initialFollowUpParent = parent.$x(".//span[contains(@id,'CSR_Version')]");
        this.initialFollowUpComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Initial", gridParent);
        this.editButton = initialFollowUpParent.$$("h2").find(matchText("Initial" + ".*"))
                .closest("span[contains(@class,'CSR_Grid')]")
                .$$("button").findBy(attribute("name", EDIT.getName().toLowerCase()));
        this.deleteButton = initialFollowUpParent.$$("h2").find(matchText("Initial" + ".*"))
                .closest("span[contains(@class,'CSR_Grid')]")
                .$$("button").findBy(attribute("name", DELETE.getName().toLowerCase()));
        this.expandCsrSection = initialFollowUpParent.$$("h2")
                .find(text("Initial"))
                .closest("span[contains(@class,'CSR_Grid')]")
                .$x("div//button" );
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

    @Override
    public IInitialFollowUpOverlay openInitialFollowUpOverlay() {
        waitForHTML();
        initialFollowUpComponent.clickNew();
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay editRow() {
        waitForHTML();
       // initialFollowUpComponent.
        initialFollowUpComponent.editRow(getRow());
        waitForHTML();
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public ICSInitialFollowUpComponent verifyEditBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(initialFollowUpParent, EDIT), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getInitialFollowUpComponent();
    }

    @Override
    public ICSInitialFollowUpComponent verifyDeleteBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(initialFollowUpParent, DELETE), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getInitialFollowUpComponent();
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        return row.cell(Cell.builder()
                .columnName("Local Receipt Date")
                .type(CellType.CONTENT)
                .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                .build())
                .build();
    }
}
