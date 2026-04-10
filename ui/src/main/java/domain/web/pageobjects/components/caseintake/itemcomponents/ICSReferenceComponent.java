package domain.web.pageobjects.components.caseintake.itemcomponents;

import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseReferenceTestOverlay;
import data.models.caseintake.ReferenceComponentModel;

public interface ICSReferenceComponent {
    ICaseReferenceTestOverlay openCaseReferenceOverlay();

    ICaseReferenceTestOverlay clickNewButton();

    ICaseReferenceTestOverlay clickEditButton();

    ICSReferenceComponent clickViewAll();

    ICSReferenceComponent verifyReferenceIsShown(final ReferenceComponentModel referenceModel);
}
