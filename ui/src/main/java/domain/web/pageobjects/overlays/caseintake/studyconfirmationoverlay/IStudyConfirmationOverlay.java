package domain.web.pageobjects.overlays.caseintake.studyconfirmationoverlay;

import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;

public interface IStudyConfirmationOverlay {
    IStudyConfirmationOverlay verifyConfirmationDisplayed();

    ICaseOverviewComponent yes();

    ICaseOverviewComponent cancel();
}
