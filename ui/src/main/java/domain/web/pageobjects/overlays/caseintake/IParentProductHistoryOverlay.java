package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICPDBrowserOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;

public interface IParentProductHistoryOverlay {

    IParentProductHistoryOverlay verifyPopupOpen();

    IParentProductHistoryOverlay fillProductNameAsReported(String value);

    ICPDBrowserOverlay openCPDBrowser();

    IWhoDrugBrowserOverlay openWhoDrugBrowser();

    IParentProductHistoryOverlay save();

    IParentProductHistoryOverlay fillStartDate(String startDate);

    IParentProductHistoryOverlay fillEndDate(String endDate);

    IParentProductHistoryOverlay fillReactionAsReported(String reactionAsReported);

    IParentProductHistoryOverlay fillIndicationAsReported(String indicationAsReported);
}
