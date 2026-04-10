package domain.web.page_objects_unified.pages;

public interface ICompanyDiagnosisFullViewEdit {
    ICompanyDiagnosisFullViewEdit setCompanyDiagnosisAndPressEnter(String companyDiagnosis);

    ICompanyDiagnosisFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose();

    ICompanyDiagnosisFullViewEdit verifyCompanyDiagnosis(String companyDiagnosis);

    ICompanyDiagnosisFullViewEdit verifyCompanyDiagnosisMedDraLLT(String companyDiagnosisMedDraLLT);

    ICompanyDiagnosisFullViewEdit verifyCompanyDiagnosisMedDraPT(String companyDiagnosisMedDraPT);
}
