package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientMedicalHistoryOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IMedicalHistoryFullView;

public interface IPatientProductMedicalComponent {

    IPatientMedicalHistoryOverlay clickNewButton();

    IPatientProductMedicalComponent isRowDisplayed(Row row, boolean isDisplayed);

    IPatientProductMedicalComponent verifyComponentExist();

    IMedicalHistoryFullView openRecord(final Row row);

    IMedicalHistoryFullView openRecord(String uniqueValue);
}
