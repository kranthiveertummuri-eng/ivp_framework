package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IEventHospitalizationsOverlay;

public interface IEventHospitalizationComponent {

    IEventHospitalizationsOverlay clickNewButton();

    IEventHospitalizationComponent isRowDisplayed(Row row, boolean isDisplayed);

    IEventHospitalizationComponent verifyComponentExist();

    IEventHospitalizationsOverlay openRelatedRecord(Row row);

    IEventHospitalizationsOverlay editRecord(Row row);
}
