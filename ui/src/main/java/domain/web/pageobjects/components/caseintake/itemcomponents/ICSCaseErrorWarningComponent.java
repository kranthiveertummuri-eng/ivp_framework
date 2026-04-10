package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;

public interface ICSCaseErrorWarningComponent {

    ICSCaseErrorWarningComponent verifyRecalculateBtnDisplayed(boolean isDisplayed);

    ICSCaseErrorWarningComponent isRowDisplayed(Row row, boolean isDisplayed);

    ICSCaseErrorWarningComponent verifyComponentExist(boolean isDisplayed);

    ICSCaseErrorWarningComponent clickViewAllButton();

    ICSCaseErrorWarningComponent isRowDisplayedInComponent(Row row, boolean isDisplayed);

    boolean isViewAllButtonPresent();
}
