package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class CompanyDiagnosisFullView implements ICompanyDiagnosisFullView {
    private final SelenideElement parent = $x("//P[contains(@id,'CSR_Company_Diagnosis')]");

    //private final SelenideElement parentfullviewci=$x("//section[@class='tabContent active']");
    @Override
    public ICompanyDiagnosisFullView verifyCompanyDiagnosis(String compdiagText) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Company Diagnosis", compdiagText);
        return UnifiedPageFactory.getCompanyDiagnosisFullView();
    }

    @Override
    public ICompanyDiagnosisFullView verifyCompanyDiagnosisMedDRALLT(String CDMedDRALLT) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Company Diagnosis", CDMedDRALLT);
        return UnifiedPageFactory.getCompanyDiagnosisFullView();
    }

    @Override
    public ICompanyDiagnosisFullView verifyCompanyDiagnosisMedDRAPT(String CDMedDRAPT) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Company Diagnosis", CDMedDRAPT);
        return UnifiedPageFactory.getCompanyDiagnosisFullView();
    }
}
