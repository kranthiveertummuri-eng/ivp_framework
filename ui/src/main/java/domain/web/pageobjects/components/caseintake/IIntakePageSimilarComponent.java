package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.grid.IGrid;
import domain.web.pageobjects.components.grid.Row;
import org.openqa.selenium.By;

public interface IIntakePageSimilarComponent {
    IGrid grid();

    void verifyIsRowPresent(Row row);

    void editRow(Row row, int productNumber);
    void editRow(Row row, String productName);

    void editRow(Row row);

    void clickNew();

    void deleteRow(Row row);

    void openNewOrExistingEventOverlays(Row row);

    void clickRowLink(Row row);

    void clickEditButton();
    void openRecord(SelenideElement parent, String labelName, String uniqueValue, By linkLocator);
}
