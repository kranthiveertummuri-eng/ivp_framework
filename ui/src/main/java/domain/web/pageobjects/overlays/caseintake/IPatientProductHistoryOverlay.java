package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import data.models.caseintake.ProductComponentModel;

public interface IPatientProductHistoryOverlay {

    IPatientProductHistoryOverlay verifyPopupOpen();

    IPatientProductHistoryOverlay fillProductNameAsReported(String value);

    IWhoDrugBrowserOverlay openWhoDrugBrowser();

    IPatientProductHistoryOverlay save();


    IPatientProductHistoryOverlay fillReactionAsReported(String value);

    IPatientProductHistoryOverlay fillIndicationAsReported(String value);

    IMedDRABrowserOverlay openMedDRABrowser(ProductComponentModel model);

    IPatientProductHistoryOverlay verifyIndicationMedDRALLT(String encodedValue);

    IPatientProductHistoryOverlay verifyReactionMedDRALLT(String encodedValue);

    IPatientProductHistoryOverlay fillStartDate(String value);

    IPatientProductHistoryOverlay verifyDATEErrorMessage(String dvcMessage);

    IPatientProductHistoryOverlay fillEndDate(String value);

    IPatientProductHistoryOverlay verifyWDBrowserCoded(boolean isCoded);

    IPatientProductHistoryOverlay cancel();
}
