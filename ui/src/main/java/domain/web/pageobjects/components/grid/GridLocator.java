package domain.web.pageobjects.components.grid;

import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.openqa.selenium.By;

import static org.assertj.core.api.Assertions.assertThat;

@EqualsAndHashCode
@ToString
public class GridLocator {
    private final By locator;

    public GridLocator(By locator) {
        assertThat(locator)
                .describedAs("Provided locator is not CSS")
                .isInstanceOf(By.ByCssSelector.class);
        this.locator = locator;
    }

    String getLocator() {
        String label = "cssSelector: ";
        return locator.toString().split(label)[1];
    }
}