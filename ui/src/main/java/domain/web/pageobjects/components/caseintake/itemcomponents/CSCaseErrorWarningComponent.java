package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.SelenideElement;
import data.SystemProperties;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.exactText;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class CSCaseErrorWarningComponent implements ICSCaseErrorWarningComponent {
    private final IIntakePageSimilarComponent caseErrorWarningComponent;
    private final By gridParent = By.cssSelector("div[class$=slds-accordion__content]");
    private final Grid grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);
    private SelenideElement recalculateBtn, caseErrorWarningParent, viewAllButton;

    public CSCaseErrorWarningComponent(SelenideElement parent, By gridParent) {
        caseErrorWarningParent = parent.$x(".//" + SystemProperties.getValue("core_namespace") + "-case-error-and-warning-new[contains(@class,'CaseErrorAndWarning')]");
        caseErrorWarningComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Case Errors / Warnings", gridParent);
        recalculateBtn = caseErrorWarningParent.$$x(".//button").findBy(exactText("Recalculate"));
        viewAllButton = caseErrorWarningParent.$$x(".//button").findBy(exactText("View All"));
    }

    @Override
    public ICSCaseErrorWarningComponent verifyRecalculateBtnDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(recalculateBtn, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getCaseErrorWarningComponent();
    }

    @Override
    public ICSCaseErrorWarningComponent verifyComponentExist(boolean isDisplayed) {
        caseErrorWarningParent.scrollTo();
        verifyElementDisplayed(caseErrorWarningParent, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getCaseErrorWarningComponent();
    }

    @Override
    public ICSCaseErrorWarningComponent clickViewAllButton() {
        viewAllButton.execute(jsClick());
        waitForHTML();
        return this;
    }

    @Override
    public boolean isViewAllButtonPresent() {
        waitForHTML();
        return viewAllButton.isDisplayed();
    }

    @Override
    public ICSCaseErrorWarningComponent isRowDisplayed(Row row, boolean isDisplayed) {
        if (isDisplayed) {
            grid.verifyRowPresent(row);
        } else {
            grid.verifyRowMissing(row);
        }
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getCaseErrorWarningComponent();
    }

    @Override
    public ICSCaseErrorWarningComponent isRowDisplayedInComponent(Row row, boolean isDisplayed) {
        By gridParentComponent = By.cssSelector("div[class$=slds-accordion__content] span[id*=Case]");
        Grid gridComponent = new Grid(GridLocatorProvider.getComponentGrid(), gridParentComponent);
        if (isDisplayed) {
            gridComponent.verifyRowPresent(row);
        } else {
            gridComponent.verifyRowMissing(row);
        }
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getCaseErrorWarningComponent();
    }
}
