package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.ICompanyDiagnosisOverlay;

public interface ICompanyDiagnosisComponent {

    ICompanyDiagnosisOverlay clickNewButton();

    ICompanyDiagnosisComponent isRowDisplayed(Row row, boolean isDisplayed);

    ICompanyDiagnosisComponent verifyComponentExist();

}
