package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.itemcomponents.ExpandableSection;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.IGrid;
import domain.web.pageobjects.components.grid.Row;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import java.time.Duration;
import java.util.ArrayList;

import static com.codeborne.selenide.Condition.*;
import static data.enums.caseintake.Button.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class IntakePageSimilarComponent implements IIntakePageSimilarComponent, ExpandableSection {
    private final SelenideElement newButton, editButton, expandCsrSection, deleteButton;
    private final By gridParent;

    public IntakePageSimilarComponent(SelenideElement parent, String title, By gridParent) {
        this.newButton = parent.$$("h2")
                .find(text(title))
                .closest("span[contains(@class,'CSR_Grid')]")
                .$x(".//button[@title='" + NEW.getName() + "' or text()='New']");
        this.editButton = parent.$$("h2").find(matchText(title + ".*"))
                .closest("span[contains(@class,'CSR_Grid')]")
                .$$("button").findBy(attribute("name", EDIT.getName().toLowerCase()));
        this.deleteButton = parent.$$("h2").find(matchText(title + ".*"))
                .closest("span[contains(@class,'CSR_Grid')]")
                .$$("button").findBy(attribute("name", DELETE.getName().toLowerCase()));
        this.expandCsrSection = parent.$$("h2")
                .find(text(title))
                .closest("span[contains(@class,'CSR_Grid')]")
                .$x("div//button" );


        this.gridParent = gridParent;
    }

    public IGrid grid() {
        return new Grid(GridLocatorProvider.getComponentGrid(), gridParent);
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

    @Override
    public void verifyIsRowPresent(Row row) {
        grid().verifyRowPresent(row);
    }


    @Override
    public void editRow(Row row, int productNumber) {
        expandSection();
        grid().jsClickOnCellWithXPath(row, productNumber, gridParent, ".//button[@name='edit']");
        //  grid().jsClickOnElementInRow(row, new GridLocator(By.cssSelector("button[name='edit']")));
    }

    @Override
    public void editRow(Row row, String productName) {
        expandSection();
        grid().jsClickOnCellWithXPath(row, gridParent, String.format(".//button[@title='%s']//ancestor::tr//button[@name='edit']", productName));
    }

    @Override
    public void editRow(Row row) {
        editRow(row, 1);
    }

    @Override
    public void clickRowLink(Row row) {
        grid().jsClickOnCellWithXPath(row, gridParent, ".//button[@name = 'view']");
    }

    @Override
    public void clickNew() {
        waitForHTML();
        newButton.shouldBe(enabled, Duration.ofSeconds(30)).scrollIntoView(false).execute(jsClick());
    }

    @Override
    public void clickEditButton() {
        editButton.scrollIntoView(false).execute(jsClick());
    }

    @Override
    public void openRecord(SelenideElement parent, String labelName, String uniqueValue, By linkLocator) {
        ElementsCollection elements = parent.scrollIntoView(true)
                .$$x(".//tbody//tr").shouldHave(CollectionCondition.sizeGreaterThanOrEqual(1), TimeUtils.TIMEOUT_XL);
        new ArrayList<>(elements)
                .stream()
                .filter(item->item
                        .$x(String.format(".//lightning-primitive-cell-factory[@data-label=\"%s\"]", labelName))
                        .getText().equals(uniqueValue))
                .findFirst()
                .orElseThrow(()->new NoSuchElementException("Row not found "+ uniqueValue))
                .$(linkLocator)
                .execute(JavaScriptFunction.jsClick());
    }

    @Override
    public void openNewOrExistingEventOverlays(Row row) {
        try {
            editRow(row, 1);
        } catch (Exception e) {
            clickNew();
        }
    }

    @Override
    public void deleteRow(Row row) {
        expandSection();
        grid().jsClickOnCellWithXPath(row, gridParent, ".//button[@name='delete']");
    }

}