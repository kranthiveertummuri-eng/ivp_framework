package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.*;
import domain.web.page_objects_unified.pages.IProductIndicatorFullViewEdit;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.ProductComponentModel;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static data.enums.caseintake.Button.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;

public class ProductIndicationComponent implements IProductIndicationComponent {

    private final SelenideElement productIndicator, patientRecord, expandCsrSection;

    private By gridParent;
    private SelenideElement parent, editButton, productIndicatorRecords, cancelButton;
    private Grid grid;
    private final IIntakePageSimilarComponent productIndicatorComponent;

    public ProductIndicationComponent(SelenideElement parent, By gridParent) {
        this.productIndicator = parent.$x(".//span[contains(@id,'CSR_Prod_Indication__c')]");
        this.patientRecord = productIndicator.$x(".//tbody//tr");
        this.productIndicatorComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Product Indication", gridParent);
        this.parent = parent;
        this.gridParent = By.cssSelector("[id*='CSR_Prod_Indication__c'] div.slds-card");
        this.editButton = productIndicator.$$("h2").find(matchText("Product Indication" + ".*")).closest("span[contains(@id,'CSR_Prod_Indication__c')]").$$("button").findBy(attribute("name", EDIT.getName().toLowerCase()));
        this.grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);
        this.expandCsrSection = productIndicator.$$("h2").find(text("Product Indication")).closest("span[contains(@class,'CSR_Grid')]").$x("div//button" );
        this.productIndicatorRecords = productIndicator.$x(".//table//tbody");
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }
    @Override
    public IProductIndicatorFullViewEdit clickNewButton() {
        waitForHTML();
        getButtonByName(productIndicator, NEW).shouldBe(Condition.enabled).execute(jsClick());
        return CaseIntakePageFactory.getProductIndicatorOverlay();
    }

    @Override
    public IProductIndicationComponent verifyComponentExist() {
        productIndicator.scrollTo();
        productIndicator.shouldBe(Condition.visible);
        return CaseIntakePageFactory.getProductIndicationComponent(parent, gridParent);
    }
    @Override
    public IProductIndicatorFullViewEdit editRow(ProductComponentModel productModel) {
        productIndicatorComponent.editRow(getRow(productModel));
        return CaseIntakePageFactory.getProductIndicatorOverlay();
    }
    @Override
    public IProductIndicatorFullViewEdit verifyProductIndicationRecords(int records) {
        waitForHTML();
        if (!editButton.exists()){
            expandCsrSection.shouldBe(visible, Duration.ofSeconds(60));
            expandSection();
        }
        waitForHTML();
        List<SelenideElement> TotalRowsList = productIndicatorRecords.$$(By.tagName("tr"));
        Assert.assertEquals(TotalRowsList.size(), records, "Row Size is not same");
        return CaseIntakePageFactory.getProductIndicatorOverlay();
    }

    @Override
    public IProductIndicationComponent isRowDisplayed(Row row, boolean isDisplayed) {
        if (isDisplayed) {
            grid.verifyRowPresent(row);
        } else {
            grid.verifyRowMissing(row);
        }
        return CaseIntakePageFactory.getProductIndicationComponent(parent, gridParent);
    }
    private Row getRow(ProductComponentModel productModel) {
        Row.RowBuilder row = Row.builder();
        return row.cell(Cell.builder()
                        .columnName("Indication As Reported")
                        .type(CellType.CONTENT)
                        .value(productModel.getIndicationAsReported())
                        .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                        .build())
                .build();
    }
}
