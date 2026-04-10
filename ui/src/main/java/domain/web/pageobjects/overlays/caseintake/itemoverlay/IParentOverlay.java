package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public interface IParentOverlay {
    IParentOverlay verifyInputFieldsDisabled();

    IParentOverlay verifyInputFieldsEnabled();

    IParentOverlay verifyTextareaFieldsDisabled();

    IParentOverlay verifyTextareaFieldsNotVisible();

    IParentOverlay verifyTextareaFieldsEnabled();

    IParentOverlay verifyComboboxFieldsDisabled();

    IParentOverlay verifyComboboxFieldsEnabled();

    IParentOverlay verifyComboboxFieldsNotVisible();

    IParentOverlay verifyInputFieldsNotVisible();

    IParentOverlay verifyAllFieldsDisabled();

    IParentOverlay verifyAllFieldsEnabled();

    IIntakeItemRecordPage cancel();

    IIntakeItemRecordPage save();

    IParentOverlay fillDateOfBirth(String dateOfBirthValue);

    IParentOverlay fillAge(int ageValue);

    IParentOverlay fillUnit(String unitValue);

    IParentOverlay fillGender(String genderType);
    IParentOverlay fillLastMenstrualPeriod(String genderType);

    IParentOverlay fillDueDate(String genderType);

    IParentOverlay fillPregnant();
}
