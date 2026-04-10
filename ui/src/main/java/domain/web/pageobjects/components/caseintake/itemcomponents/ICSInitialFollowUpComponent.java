package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.overlays.caseintake.itemoverlay.IInitialFollowUpOverlay;

public interface ICSInitialFollowUpComponent {

    IInitialFollowUpOverlay openInitialFollowUpOverlay();

    IInitialFollowUpOverlay editRow();

    ICSInitialFollowUpComponent verifyEditBtnDisplayed(boolean isDisplayed);

    ICSInitialFollowUpComponent verifyDeleteBtnDisplayed(boolean isDisplayed);
}
