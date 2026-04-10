package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.SelenideElement;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.GridComponent;
import utils.LocalizationUtils;

import java.util.List;

import static com.codeborne.selenide.Selenide.$x;

public class ClickOnCellButtonContainingText implements Feature {
    private final SelenideElement pageParentElement = $x("//div[contains(@class,'windowViewMode-maximized')]");
    private final GridComponent gridComponent = new GridComponent(pageParentElement);
    private final String gridHeader;
    private final String cellText;


    public ClickOnCellButtonContainingText(String gridHeader, String cellText) {
        this.gridHeader = gridHeader;
        this.cellText = cellText;

    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(gridHeader), cellText);

    }
}