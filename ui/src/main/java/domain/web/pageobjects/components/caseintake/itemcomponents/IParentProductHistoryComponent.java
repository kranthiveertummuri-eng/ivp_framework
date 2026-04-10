package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientProductHistoryOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IProductHistoryFullView;

public interface IParentProductHistoryComponent {

    IPatientProductHistoryOverlay clickNewButton();

    IParentProductHistoryComponent isRowDisplayed(Row row, boolean isDisplayed);

    IParentProductHistoryComponent verifyComponentExist();

    IParentProductHistoryComponent openRelatedRecord(Row row);

    IProductHistoryFullView openRecord(String uniqueValue);

    IParentProductHistoryComponent verifyReactionAsReportedValue(String value);

    IParentProductHistoryComponent clickOnSubstanceInfoNewButton();
}
