package domain.web.pageobjects.components.caseintake;

import org.openqa.selenium.Point;

public interface IIntakeItemsComponent<T> {

    Point getComponentLocation();

    void verifyComponentIsBelowThePoint(Point point);
}
