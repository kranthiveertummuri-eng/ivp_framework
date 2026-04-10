package domain.web.page_objects_unified.pages;

public interface ICompanyDiagnosisFullView {
    ICompanyDiagnosisFullView verifyCompanyDiagnosis(String compdiagText);

    ICompanyDiagnosisFullView verifyCompanyDiagnosisMedDRALLT(String CDMedDRALLT);

    ICompanyDiagnosisFullView verifyCompanyDiagnosisMedDRAPT(String CDMedDRAPT);
}
