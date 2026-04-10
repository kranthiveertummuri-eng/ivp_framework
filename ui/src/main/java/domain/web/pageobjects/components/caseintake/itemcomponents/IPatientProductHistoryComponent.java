package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientProductHistoryOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IProductHistoryFullView;

public interface IPatientProductHistoryComponent {

    IPatientProductHistoryOverlay clickNewButton();

    IPatientProductHistoryComponent isRowDisplayed(Row row, boolean isDisplayed);

    IPatientProductHistoryComponent verifyComponentExist();

    IProductHistoryFullView openRelatedRecord(String productName);
    IPatientProductHistoryOverlay editRow(int productNumber);
}
