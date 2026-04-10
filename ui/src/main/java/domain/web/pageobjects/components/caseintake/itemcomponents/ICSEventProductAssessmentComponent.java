package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;

public interface ICSEventProductAssessmentComponent {
    ICSEventProductAssessmentComponent verifyEditBtnDisplayed(boolean isDisplayed);

    ICSEventProductAssessmentComponent verifyDeleteBtnDisplayed(boolean isDisplayed);

    ICSEventProductAssessmentComponent verifyRowPresent(Row row);
}
