package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IPriorVaccineRelatedAdverseEventOverlay;

public interface IPriorVaccineRelatedAdverseEventsComponent {

    IPriorVaccineRelatedAdverseEventOverlay clickNewButton();

    IPriorVaccineRelatedAdverseEventsComponent isRowDisplayed(Row row, boolean isDisplayed);

    IPriorVaccineRelatedAdverseEventsComponent verifyComponentExist();
}
