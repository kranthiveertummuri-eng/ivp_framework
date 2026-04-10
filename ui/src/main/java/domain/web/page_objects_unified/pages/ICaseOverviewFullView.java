package domain.web.page_objects_unified.pages;

public interface ICaseOverviewFullView {
    ICaseOverviewFullView verifyCaseSeriousnessCriteria(String label, String value);

    ICaseOverviewFullView verifyCaseSeriousnessCriteriaCheckboxIsSelected(String label);

    ICaseOverviewFullView verifyMedicallyConfirmedValue(String MedConf);

    ICaseOverviewFullView verifyWorkFlowStateValue(String MedConf);

    ICaseOverviewFullView verifyCountryOfIncidenceValue(String country);

    ICaseOverviewFullView verifyCaseValidity(String caseValidity);

    ICaseOverviewFullView verifyLifeThreateningCheckBox(Boolean expectedCheckboxState);

    ICaseOverviewFullView verifyCaseSeriousCheckBox(Boolean expectedCheckboxState);

    ICaseOverviewFullView verifyCausedProlongedHospitalizationCheckBox(Boolean expectedCheckboxState);

    ICaseOverviewFullView verifyMrdJustification(String expectedJustification);

    ICaseOverviewFullView verifyMrd(String expectedMrd);

    ICaseOverviewFullView verifyMrdJustificationDescription(String expectedJustificationDescription);

    ICaseOverviewFullView clickOnEditButtonFullView();

}

