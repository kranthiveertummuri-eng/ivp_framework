package domain.web.page_objects_unified.pages;

public interface IPatientMedicalHistoryFullView {
    IPatientMedicalHistoryFullView verifyConditionAsReported(String conditionAsReported);

    IPatientMedicalHistoryFullViewEdit clickOnEditButtonFullView();

    IPatientMedicalHistoryFullView verifyStartDate(String date);

    IPatientMedicalHistoryFullView verifyEndDate(String date);
}
