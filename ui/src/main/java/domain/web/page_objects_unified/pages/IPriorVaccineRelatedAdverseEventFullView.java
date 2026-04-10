package domain.web.page_objects_unified.pages;

public interface IPriorVaccineRelatedAdverseEventFullView {

    IPriorVaccineRelatedAdverseEventFullView verifyPatientRelation(String patientRelationValue);

    IPriorVaccineRelatedAdverseEventFullView verifyProductNameAsReported(String prodNameRepoValue);

    IPriorVaccineRelatedAdverseEventFullView verifyProductName(String prodNameValue);

    IPriorVaccineRelatedAdverseEventFullView verifyGenericName(String genericNameValue);

    IPriorVaccineRelatedAdverseEventFullView verifyNumberOfDoses(String numDoseValue);

    IPriorVaccineRelatedAdverseEventFullView verifyAgeIntervalAtVaccination(String ageIntAtVacValue);

    IPriorVaccineRelatedAdverseEventFullView verifyAEAsReported(String aeAsRepoValue);

    IPriorVaccineRelatedAdverseEventFullView verifyAEMedDRALLT(String aeMedDRALLT);

    IPriorVaccineRelatedAdverseEventFullView verifyAEMedDRAPT(String aeMedDRAPT);


}
