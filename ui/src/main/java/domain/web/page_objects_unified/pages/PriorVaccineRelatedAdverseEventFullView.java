package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.GridComponent;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.LocalizationUtils.translate;

public class PriorVaccineRelatedAdverseEventFullView implements IPriorVaccineRelatedAdverseEventFullView {

    private final SelenideElement parent = $x("//p[contains(@id,'CSR_Patient_Vaccine_Hist_Reaction')]");

    private final GridComponent gridComponent = new GridComponent(parent);

    @Override
    public IPriorVaccineRelatedAdverseEventFullView verifyPatientRelation(String patientRelationValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Patient Relation", patientRelationValue);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullView verifyProductNameAsReported(String prodNameRepoValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Product Name As Reported", prodNameRepoValue);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullView verifyProductName(String prodNameValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, translate("Product Name"), prodNameValue);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullView verifyGenericName(String genericNameValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, translate("Generic Name"), genericNameValue);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullView verifyNumberOfDoses(String numDoseValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Number of Doses", numDoseValue);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullView verifyAgeIntervalAtVaccination(String ageIntAtVacValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Age Interval at Vaccination", ageIntAtVacValue);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullView verifyAEAsReported(String aeAsRepoValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "AE as Reported", aeAsRepoValue);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullView verifyAEMedDRALLT(String aeMedDRALLT) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "AE - MedDRA LLT", aeMedDRALLT);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewPage();
    }

    @Override
    public IPriorVaccineRelatedAdverseEventFullView verifyAEMedDRAPT(String aeMedDRAPT) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "AE - MedDRA PT", aeMedDRAPT);
        return UnifiedPageFactory.getPriorVaccineRelatedAdverseEventFullViewPage();
    }


}
