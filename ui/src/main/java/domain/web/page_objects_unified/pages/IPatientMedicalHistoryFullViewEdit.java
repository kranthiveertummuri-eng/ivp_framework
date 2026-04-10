package domain.web.page_objects_unified.pages;

import domain.web.page_objects_unified.overlays.IMeddraBrowserSectionOverlay;

public interface IPatientMedicalHistoryFullViewEdit {
    IPatientMedicalHistoryFullViewEdit setConditionAsReportedAndPressEnter(String conditionAsReported);

    IMeddraBrowserSectionOverlay clickOnMedDraLauncher();

    IPatientMedicalHistoryFullViewEdit setStartDate(String date);

    IPatientMedicalHistoryFullViewEdit setEndDate(String date);

    IPatientMedicalHistoryFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose();

    IPatientFullView clickSave();

    IPatientMedicalHistoryFullView clickOnSaveButton();
}
