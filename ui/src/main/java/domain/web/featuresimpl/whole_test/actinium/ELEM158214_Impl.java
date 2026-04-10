package domain.web.featuresimpl.whole_test.actinium;
import data.enums.caseintake.ProductEncodingTerms;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM158214_Impl implements Feature {

    private String drug;
    private String vaccine;
    private String cosmetic;
    private String drugEDQM="PDF-10219000";
    private String vaccineEDQM="PFT-22010";
    private String cosmeticEDQM="PFT-22010";
    public ELEM158214_Impl(String drug, String vaccine, String cosmetic) {
        this.drug = drug;
        this.vaccine = vaccine;
        this.cosmetic = cosmetic;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductNameAsReported(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH)
                .verifyFormulationEDQMLabelAndFieldIsDisabled()
                .clickSave();
         // verifying drug full view
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(drug)
                .verifyFormulationEDQM(drugEDQM);
        UnifiedPageFactory.getCaseProcessingComponents()
                .closeAllCaseTabs();

        // verifying cosmetic full view
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(cosmetic)
                .verifyFormulationEDQM(cosmeticEDQM);

        UnifiedPageFactory.getCaseProcessingComponents()
                .closeAllCaseTabs();

        // verifying vaccine full view
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(vaccine)
                .verifyFormulationEDQM(vaccineEDQM);
        UnifiedPageFactory.getCaseProcessingComponents()
                .closeAllCaseTabs();

    }
}
