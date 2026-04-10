package domain.web.page_objects_unified.pages;


public interface IMedicalHistoryFullViewEdit {


    IMedicalHistoryFullViewEdit selectConditionType(String condType);

    IMedicalHistoryFullViewEdit selectStartDateNFValue(String nfValue);

    IMedicalHistoryFullViewEdit setStartDate(String startDateValue);

    IMedicalHistoryFullViewEdit selectEndDateNFValue(String nfValue);

    IMedicalHistoryFullViewEdit setEndDate(String endDateValue);

    IMedicalHistoryFullViewEdit checkEndDateFieldDisabled();

    IMedicalHistoryFullViewEdit selectContinuing(String continuingValue);

    IMedicalHistoryFullViewEdit selectContinuingNFValue(String nfValue);


    IMedicalHistoryFullViewEdit setConditionAsReported(String condAsRepoValue);

    IMedicalHistoryFullViewEdit checkConditionMedDRALLTFieldDisabled();

    IMedicalHistoryFullViewEdit checkConditionMedDRAPTFieldDisabled();

    IMedicalHistoryFullViewEdit selectFamilyHistoryCB(String familyHistCB);

    IMedicalHistoryFullViewEdit setComments(String commentValue);


}
