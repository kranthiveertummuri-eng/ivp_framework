package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientMedicalHistoryOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IMedicalHistoryFullView;

public interface IParentProductMedicalComponent {

    IPatientMedicalHistoryOverlay clickNewButton();

    IParentProductMedicalComponent isRowDisplayed(Row row, boolean isDisplayed);

    IParentProductMedicalComponent verifyComponentExist();

    IMedicalHistoryFullView openRecord(String uniqueValue);

}
