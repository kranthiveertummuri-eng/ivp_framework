package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientVaccineHistoryOverlay;

public interface IPatientVaccineHistoryComponent {

    IPatientVaccineHistoryOverlay clickNewButton();

    IPatientVaccineHistoryComponent isRowDisplayed(Row row, boolean isDisplayed);

    IPatientVaccineHistoryComponent verifyComponentExist();
}
