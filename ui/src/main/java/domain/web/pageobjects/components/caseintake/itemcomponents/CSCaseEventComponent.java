package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.SelenideElement;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.page_objects_unified.pages.IEventFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.*;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseEventOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IDeleteRowOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;
import utils.LocalizationUtils;
import static data.enums.caseintake.Button.NEW;


import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static data.enums.caseintake.Button.*;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.*;

public class CSCaseEventComponent implements ICSCaseEventComponent, ExpandableSection {

    private final IIntakePageSimilarComponent caseEventComponent;
    private SelenideElement newBtn, eventParent, editBtn, deleteBtn, expandCsrSection;
    private Grid grid;
    private By gridParent;

    public CSCaseEventComponent(SelenideElement parent, By gridParent) {
        this.eventParent = parent.$x(".//span[contains(@id,'CSR_Reaction')]");
        this.caseEventComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Events", gridParent);
        this.newBtn = eventParent.$x(".//button[@title='" + NEW.getName() + "' or text()='New']");
        this.editBtn = eventParent.$$("h2").find(matchText("Events" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", EDIT.getName().toLowerCase()));
        this.deleteBtn = eventParent.$$("h2").find(matchText("Events" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", DELETE.getName().toLowerCase()));
        this.expandCsrSection = eventParent.$$("h2").find(text(LocalizationUtils.translate("Events"))).closest("span[contains(@class,'CSR_Grid')]").$x("div//button");
        this.gridParent = gridParent;
        grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);

    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

    @Override
    public ICaseEventOverlay openCaseEventOverlay() {
        caseEventComponent.clickNew();
        waitForHTML();
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public IDeleteRowOverlay deleteRow() {
        caseEventComponent.deleteRow(getRow());
        waitForHTML();
        return CaseIntakePageFactory.getDeleteRowOverlay();
    }

    @Override
    public IEventFullView openRelatedRecord() {
        expandSection();
        caseEventComponent.clickRowLink(Row.builder().build());
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public IEventFullView openRelatedRecord(Row row) {
        expandSection();
        caseEventComponent.clickRowLink(row);
        return UnifiedPageFactory.getEventFullView();
    }

    @Override
    public ICaseEventOverlay openNewOrExistingCaseEventOverlay() {
        expandSection();
        caseEventComponent.openNewOrExistingEventOverlays(getRow());
        waitForHTML();
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyIsRowPresent() {
        caseEventComponent.verifyIsRowPresent(getRow());
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay verifyIsRowPresent(Row row) {
        expandSection();
        caseEventComponent.verifyIsRowPresent(row);
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICaseEventOverlay editRecord() {
        waitForHTML();
        caseEventComponent.editRow(getRow());
        waitForHTML();
        return CaseIntakePageFactory.getCaseEventOverlay();
    }

    @Override
    public ICSCaseEventComponent verifyComponentExist() {
        waitForHTML();
        eventParent.scrollTo();
        waitForHTML();
        return this;
    }

    @Override
    public ICSCaseEventComponent verifyNewButtonDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(newBtn, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getCaseEventComponent();
    }

    @Override
    public ICSCaseEventComponent verifyEditBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(eventParent, EDIT), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getCaseEventComponent();
    }

    @Override
    public ICSCaseEventComponent verifyDeleteBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(eventParent, DELETE), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getCaseEventComponent();
    }

    @Override
    public ICSCaseEventComponent verifyTableColumns(List<String> columns) {
        expandSection();
        grid.verifyColumns(columns);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getCaseEventComponent();
    }

    @Override
    public ICSCaseEventComponent verifyCodedStatus(Row row, boolean isValid) {
        String status = isValid ? "product_encoded" : "product_not_encoded";
        String cellValue = grid.getTextFromCellElement(row, "Coded");
        assertEquals(cellValue, status, "Event has wrong coded status!");
        return this;
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        return row.cell(Cell.builder()
                        .columnName("Event As Reported")
                        .type(CellType.CONTENT)
                        .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                        .build())
                .build();
    }

    private Row getRow(String columnValue) {
        Row.RowBuilder row = Row.builder();
        return row.cell(Cell.builder()
                        .columnName("Event As Reported")
                        .value(columnValue)
                        .type(CellType.CONTENT)
                        .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                        .build())
                .build();
    }

    @Override
    public IEventFullView openRecord(String uniqueValue) {
        expandSection();
        caseEventComponent.openRecord(eventParent, UiSheetLabelsFromSnowflake_D_L.EVENT_AS_REPORTED__EVENT__EVENT_INFORMATION.getLocalizedLabel(), uniqueValue, By.xpath(".//button[@name='view']"));
        waitForHTML();
        return UnifiedPageFactory.getEventFullView();
    }
}
