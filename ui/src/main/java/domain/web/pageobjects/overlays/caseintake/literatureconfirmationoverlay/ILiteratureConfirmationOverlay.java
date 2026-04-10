package domain.web.pageobjects.overlays.caseintake.literatureconfirmationoverlay;

import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;

public interface ILiteratureConfirmationOverlay {

    ILiteratureConfirmationOverlay verifyConfirmationDisplayed();

    ICaseOverviewComponent yes();

    ICaseOverviewComponent cancel();
}
