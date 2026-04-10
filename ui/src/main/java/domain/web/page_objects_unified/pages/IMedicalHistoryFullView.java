package domain.web.page_objects_unified.pages;


public interface IMedicalHistoryFullView {

    IMedicalHistoryFullView clickOnEditButtonFullView();

    IMedicalHistoryFullView clickOnSaveButtonFullView();

    IMedicalHistoryFullView verifyConditionType(String condType);

    IMedicalHistoryFullView verifyStartDateNFValue(String nfValue);

    IMedicalHistoryFullView verifyStartDate(String startDateValue);

    IMedicalHistoryFullView verifyEndDateNFValue(String nfValue);

    IMedicalHistoryFullView verifyEndDate(String endDateValue);

    IMedicalHistoryFullView verifyContinuing(String continuingValue);

    IMedicalHistoryFullView verifyContinuingNFValue(String nfValue);


    IMedicalHistoryFullView verifyConditionAsReported(String condAsRepoValue);

    IMedicalHistoryFullView verifyConditionMedDRALLT(String condMedDRALLTValue);

    IMedicalHistoryFullView verifyConditionMedDRAPT(String condMedDRAPTValue);

    IMedicalHistoryFullView verifyFamilyHistoryCB(String familyHistCB);

    IMedicalHistoryFullView verifyComments(String commentValue);

}
