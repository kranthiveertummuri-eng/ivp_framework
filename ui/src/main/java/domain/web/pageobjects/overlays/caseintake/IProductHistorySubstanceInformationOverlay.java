package domain.web.pageobjects.overlays.caseintake;

public interface IProductHistorySubstanceInformationOverlay {
    IProductHistorySubstanceInformationOverlay fillSubstanceName(String value);

    IProductHistorySubstanceInformationOverlay fillStrength(String value);

    IProductHistorySubstanceInformationOverlay fillSubstanceTermIDVersion(String value);

    IProductHistorySubstanceInformationOverlay fillSubstanceTermID(String value);

    IProductHistorySubstanceInformationOverlay fillStrengthUnit(String value);

    IProductHistorySubstanceInformationOverlay verifyPopupOpen();

    IProductHistorySubstanceInformationOverlay save();
}