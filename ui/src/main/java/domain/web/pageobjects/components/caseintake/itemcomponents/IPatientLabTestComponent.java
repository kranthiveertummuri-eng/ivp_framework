package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPatientLabTestOverlay;

public interface IPatientLabTestComponent {

    IPatientLabTestOverlay clickNewButton();

    IPatientLabTestComponent isRowDisplayed(Row row, boolean isDisplayed);

    IPatientLabTestComponent verifyComponentExist();
    IPatientLabTestOverlay clickViewAll();

    boolean isViewAllDisplayed();
}
