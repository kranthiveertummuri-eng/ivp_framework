package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.ICauseOfDeathAutopsyOverlay;

public interface ICauseOfDeathAutopsyComponent {

    ICauseOfDeathAutopsyOverlay clickNewButton();

    ICauseOfDeathAutopsyComponent isRowDisplayed(Row row, boolean isDisplayed);

    ICauseOfDeathAutopsyComponent verifyComponentExist();

    ICauseOfDeathAutopsyComponent openRelatedRecord(Row row);

    ICauseOfDeathAutopsyComponent verifyDescriptionAsReportedValue(String value);

}
