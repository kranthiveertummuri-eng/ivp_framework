package domain.web.page_objects_unified.pages;


import java.util.List;

public interface ISubstanceInformationEditPage {


    ISubstanceInformationEditPage verifyFieldIsDisableSubstanceName();

    ISubstanceInformationEditPage verifyFieldIsDisableStrength();

    ISubstanceInformationEditPage verifyFieldIsDisableStrengthUnit();

    ISubstanceInformationEditPage enterSubstanceStrength(String strength);
    ISubstanceInformationEditPage enterSubstanceStrengthUnit(String unit);

    ISubstanceInformationEditPage verifySubstanceTermIdVersionMaxLength(String expected);

    ISubstanceInformationEditPage enterSubstanceTermIdVersion(String value);

    ISubstanceInformationEditPage enterSubstanceTermId(String value);

    ISubstanceInformationEditPage verifySubstanceTermIdMaxLength(String expected);
    ISubstanceInformationEditPage verifySubstanceNameMaxLength(String expected);
    ISubstanceInformationEditPage verifyStrengthNumericField();
    ISubstanceInformationEditPage verifyStrengthUnitValues(List<String> expected);
    ISubstanceInformationEditPage enterSubstanceName(String name);

    ISubstanceInformationEditPage selectSubstanceUnit(String unit);

    ISubstanceInformationEditPage clickOnSustanceSaveButton();

    ISubstanceInformationFullViewPage clickOnFullViewEditSaveButton();

    IPatientProductHistoryFullView clickOnSave();

    ISubstanceInformationEditPage clickOnSustanceCancelButton();
}
