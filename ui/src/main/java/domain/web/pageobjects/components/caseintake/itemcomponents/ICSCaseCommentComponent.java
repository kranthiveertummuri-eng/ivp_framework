package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseCommentOverlay;

public interface ICSCaseCommentComponent {
    ICaseCommentOverlay openNarrativeAndCaseCommentOverlay();

    ICSCaseCommentComponent verifyNewButtonDisplayed(boolean isDisplayed);

    ICSCaseCommentComponent verifyEditBtnDisplayed(boolean isDisplayed);

    ICSCaseCommentComponent verifyDeleteBtnDisplayed(boolean isDisplayed);

    boolean isEditBtnDisplayed();
}
