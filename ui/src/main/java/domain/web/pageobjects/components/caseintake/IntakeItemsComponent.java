package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Point;
import org.testng.Assert;

public class IntakeItemsComponent<T> implements IIntakeItemsComponent<T>{

    private final T page;
    private SelenideElement parent;
    private SelenideElement getIntakeItemsContainer;

    public IntakeItemsComponent(SelenideElement parent, T page) {
        this.page = page;
        this.parent = parent;
        this.getIntakeItemsContainer = this.parent.$("c-intake-items");
    }

    @Override
    public Point getComponentLocation() {
        return getIntakeItemsContainer.getLocation();
    }

    @Override
    public void verifyComponentIsBelowThePoint(Point point) {
        Assert.assertTrue(getComponentLocation().getY() > point.getY());
    }
}
