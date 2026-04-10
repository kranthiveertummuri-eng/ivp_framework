package domain.web.page_objects_unified.pages;

public interface ISubstanceInformationFullViewPage {


    ISubstanceInformationFullViewPage verifySubstanceName(String substanceName);

    ISubstanceInformationFullViewPage verifyWarningMessage(String label, String message, boolean status);

    ISubstanceInformationFullViewPage verifyUnit(String unit);

    ISubstanceInformationFullViewPage verifySubstanceNameLabel();

    ISubstanceInformationEditPage clickOnEditButton();

    ISubstanceInformationFullViewPage verifyStrengthUnitLabel();

    ISubstanceInformationFullViewPage verifyStrengthLabel();

    ISubstanceInformationFullViewPage clickOnSubstanceEditBtn();

    ISubstanceInformationFullViewPage verifySubstanceTermIDVersionLabel();

    ISubstanceInformationFullViewPage verifySubstanceTermIDVersionValue(String value);

    ISubstanceInformationFullViewPage verifySubstanceTermIDLabel();

    ISubstanceInformationFullViewPage verifySubstanceTermIDValue(String value);

    ISubstanceInformationFullViewPage verifyToolTip(String label, String toolTip);
}
