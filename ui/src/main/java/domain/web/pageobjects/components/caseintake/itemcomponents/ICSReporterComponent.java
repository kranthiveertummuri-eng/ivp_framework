package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.page_objects_unified.pages.IReporterFullView;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IDeleteRowOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IReporterOverlay;

public interface ICSReporterComponent {

    IReporterOverlay openReporterOverlay();

    IReporterOverlay editRow();

    IDeleteRowOverlay deleteRow();

    ICSReporterComponent verifyNewButtonDisplayed(boolean isDisplayed);

    ICSReporterComponent verifyEditBtnDisplayed(boolean isDisplayed);

    ICSReporterComponent verifyDeleteBtnDisplayed(boolean isDisplayed);

    IReporterOverlay clickReporterLink();

    IReporterOverlay edit();
}
