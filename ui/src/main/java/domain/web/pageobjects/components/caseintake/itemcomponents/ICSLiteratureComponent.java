package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ILiteratureOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.ILiteratureFullView;

public interface ICSLiteratureComponent {

    ILiteratureOverlay openLiteratureOverlay();

    ICSLiteratureComponent verifyNewButtonDisplayed(boolean isDisplayed);

    ICSLiteratureComponent verifyEditBtnDisplayed(boolean isDisplayed);

    ICSLiteratureComponent verifyDeleteBtnDisplayed(boolean isDisplayed);

    public ILiteratureFullView openRelatedRecord(Row row);
}
