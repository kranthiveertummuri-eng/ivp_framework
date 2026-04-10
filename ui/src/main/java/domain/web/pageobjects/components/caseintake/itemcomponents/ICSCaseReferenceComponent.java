package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseReferenceOverlay;

public interface ICSCaseReferenceComponent {


    ICaseReferenceOverlay openCaseReferenceOverlay();

    ICSCaseReferenceComponent verifyAddCaseLinkButtonDisplayed(boolean isDisplayed);

    ICSCaseReferenceComponent verifyEditBtnDisplayed(boolean isDisplayed);

    ICSCaseReferenceComponent verifyDeleteBtnDisplayed(boolean isDisplayed);
}
