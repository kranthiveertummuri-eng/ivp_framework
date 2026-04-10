package domain.web.pageobjects.overlays.caseintake;

import domain.web.page_objects_unified.pages.IHospitalizationFullView;

import java.util.List;

public interface IEventHospitalizationsOverlay {

    IEventHospitalizationsOverlay verifyPopupOpen();

    IEventHospitalizationsOverlay save();

    IHospitalizationFullView clickOnEventHospitalizationInGrid(String productName);

    IEventHospitalizationsOverlay verifyAndSelectNFValues(String label, List<String> nfValues, String nfValue);

    IEventHospitalizationsOverlay verifyAndSelectHospitalNameNFValues(String label, List<String> nfValues, String nfValue);

    IEventHospitalizationsOverlay cancel();

    IEventHospitalizationsOverlay fillDuration(String duration);

    IEventHospitalizationsOverlay fillStartDate(String duration);

    IEventHospitalizationsOverlay fillEndDate(String duration);

    IEventHospitalizationsOverlay verifyWarningMessage(String hospitalizationField, String errorMessage);

}
