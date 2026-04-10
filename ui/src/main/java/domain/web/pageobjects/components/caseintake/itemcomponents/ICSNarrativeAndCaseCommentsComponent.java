package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.page_objects_unified.pages.INarrativeCaseCommentsFullView;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.INarrativeOverlay;

public interface ICSNarrativeAndCaseCommentsComponent {

    INarrativeOverlay openNarrativeOverlay();

    INarrativeOverlay editRow(Row row);

    ICSNarrativeAndCaseCommentsComponent verifyNewButtonDisplayed(boolean isDisplayed);

    ICSNarrativeAndCaseCommentsComponent verifyEditBtnDisplayed(boolean isDisplayed);

    ICSNarrativeAndCaseCommentsComponent verifyDeleteBtnDisplayed(boolean isDisplayed);

    boolean isPatientRecordExist();

    INarrativeCaseCommentsFullView openRelatedRecord();
}
