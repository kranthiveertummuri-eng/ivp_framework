package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.SelenideElement;
import domain.web.page_objects_unified.pages.IProductFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.*;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IDeleteRowOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IProductOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;
import static data.enums.caseintake.Button.NEW;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static data.enums.caseintake.Button.*;
import static helpers.EnvironmentHelper.ENV;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.*;

public class CSProductComponent implements ICSProductComponent, ExpandableSection {

    private final IIntakePageSimilarComponent productComponent;
    private final SelenideElement productParent, newBtn, editBtn, deleteBtn, expandCsrSection;
    private By parentGrid;
    private Grid grid;

    public CSProductComponent(SelenideElement parent, By parentGrid) {
        this.parentGrid = parentGrid;
        this.productParent = parent.$x(".//span[contains(@id,'CSR_Product')]");
        this.productComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Products", parentGrid);
        this.newBtn = productParent.$x(".//button[@title='" + NEW.getName() + "' or text()='New']");
        this.editBtn = productParent.$$("h2").find(matchText("Products" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", EDIT.getName().toLowerCase()));
        this.deleteBtn = productParent.$$("h2").find(matchText("Products" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", DELETE.getName().toLowerCase()));
        this.expandCsrSection = productParent.$x(".//button[@aria-expanded]");
        grid = new Grid(GridLocatorProvider.getComponentGrid(), parentGrid);
        this.parentGrid = parentGrid;
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

    @Override
    public IProductOverlay openProductOverlay() {
        waitForHTML();
        productComponent.clickNew();
        waitForHTML();
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IDeleteRowOverlay deleteRow() {
        productComponent.deleteRow(getRow());
        waitForHTML();
        return CaseIntakePageFactory.getDeleteRowOverlay();
    }

    @Override
    public domain.web.page_objects_unified.pages.IProductFullView openRelatedRecord(Row row) {
        expandSection();
        productComponent.clickRowLink(row);
        waitForHTML();
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductOverlay openProductInformationSubTask(Row row) {
        productComponent.grid().jsClickOnCellWithXPath(row, parentGrid, ".//button[@class='slds-button']");
        return CaseIntakePageFactory.getProductOverlay();
    }
    @Override
    public IProductOverlay openProductSection(Row row) {
        waitForHTML();
        if (!editBtn.exists()){
            expandCsrSection.shouldBe(visible, Duration.ofSeconds(60));
            expandSection();
        }
        waitForHTML();
        productComponent.grid().jsClickOnCellWithXPath(row, parentGrid, ".//button[@title='"+row.getCells().get(0).getValue()+"']");
        waitForHTML();
        return CaseIntakePageFactory.getProductOverlay();
    }


    @Override
    public IProductOverlay editRow() {
        productComponent.editRow(getRow(), 1);
        waitForHTML();
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay editRow(int productNumber) {
        productComponent.editRow(getRow(), productNumber);
        waitForHTML();
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public IProductOverlay editRow(String productName) {
        productComponent.editRow(getRow(), productName);
        waitForHTML();
        return CaseIntakePageFactory.getProductOverlay();
    }

    @Override
    public ICSProductComponent verifyNewButtonDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(newBtn, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getProductComponent();
    }

    @Override
    public ICSProductComponent verifyEditBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(productParent, EDIT), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getProductComponent();
    }

    @Override
    public ICSProductComponent verifyDeleteBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(productParent, DELETE), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getProductComponent();
    }

    @Override
    public ICSProductComponent verifyTableColumns(List<String> columns) {
        expandSection();
        grid.verifyColumns(columns);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getProductComponent();
    }

    @Override
    public ICSProductComponent verifyCodedStatus(Row row, boolean isValid) {
        String status = isValid ? "product_encoded" : "product_not_encoded";
        String cellValue = null;
        if (isValid) {
            cellValue = grid.getTextFromCellElement(row, "Coded");
        } else {
            cellValue = $(parentGrid).$x(".//lightning-base-formatted-text").getText();
        }
        assertEquals(cellValue, status, "Event has wrong coded status!");
        return this;
    }

    @Override
    public IProductFullView openRecord(String uniqueValue) {
        expandSection();
        productComponent.openRecord(productParent, "Product Name As Reported", uniqueValue, By.xpath(".//button[@name='view']"));
        waitForHTML();
        return UnifiedPageFactory.getProductFullView();
    }

    private Row getRow() {
        String productName = ENV.getRelease().equalsIgnoreCase("V6") || ENV.getRelease().equalsIgnoreCase("V7") ? "Product Name As Reported" : "Product Name";
        Row.RowBuilder row = Row.builder();
        return row.cell(Cell.builder()
                .columnName(productName)
                .type(CellType.CONTENT)
                .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                .build())
                .build();
    }
}
