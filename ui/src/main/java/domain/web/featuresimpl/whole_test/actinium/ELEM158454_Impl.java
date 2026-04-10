package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import static data.constans.UIStrings.*;

public class ELEM158454_Impl implements Feature {


    private String drug;
    private String vaccine;
    private String cosmetic;

    public ELEM158454_Impl(String drug, String vaccine, String cosmetic) {
        this.drug = drug;
        this.vaccine = vaccine;
        this.cosmetic = cosmetic;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        // verifying drug full edit/overlay
        UnifiedPageFactory.getCaseDetailsPage().expandProducts().clickProductEditIcon(drug)
                .verifyDrugTakenBeyondExpiryDateLabel(DRUG_TAKEN_BEYOND_EXPIRY_DATE)
                .verifyCounterfeitLabel(COUNTERFEIT)
                .clickSave();

        // verifying cosmetic  full edit/overlay
        UnifiedPageFactory.getCaseDetailsPage().clickProductEditIcon(cosmetic)
                .verifyDrugTakenBeyondExpiryDateLabel(DRUG_TAKEN_BEYOND_EXPIRY_DATE)
                .verifyCounterfeitLabel(COUNTERFEIT)
                .clickSave();


        // verifying vaccine  full edit/overlay
        UnifiedPageFactory.getCaseDetailsPage().clickProductEditIcon(vaccine)
                .verifyBestDoctorLabel(BEST_DOCTOR)
                .clickSave();

        UnifiedPageFactory.getCaseDetailsPage().verifyProductNameInProductsGrid(drug);
        UnifiedPageFactory.getCaseDetailsPage().verifyProductNameInProductsGrid(cosmetic);
        UnifiedPageFactory.getCaseDetailsPage().verifyProductNameInProductsGrid(vaccine);


        // verifying drug full view
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(drug)
                .verifyDrugTakenBeyondExpiryDateLabel(DRUG_TAKEN_BEYOND_EXPIRY_DATE)
                .verifyCounterfeitLabel(COUNTERFEIT);
        UnifiedPageFactory.getCaseProcessingComponents()
                .closeAllCaseTabs();

        // verifying cosmetic full view
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(cosmetic)
                .verifyDrugTakenBeyondExpiryDateLabel(DRUG_TAKEN_BEYOND_EXPIRY_DATE)
                .verifyCounterfeitLabel(COUNTERFEIT);
        UnifiedPageFactory.getCaseProcessingComponents()
                .closeAllCaseTabs();

        // verifying vaccine full view
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(vaccine)
                .verifyBestDoctorLabel(BEST_DOCTOR);
        UnifiedPageFactory.getCaseProcessingComponents()
                .closeAllCaseTabs();


        // Open patient in full view screen
        UnifiedPageFactory.getCaseDetailsPage()
                .expandPatients()
                .clickOnPatientInGrid(UIStrings.CLICK_TO_VIEW);


        // patient vaccine full edit/overlay
        UnifiedPageFactory.getPatientFullViewPage()
                .clickNewPatientVaccineHistory()
                .verifyMPIDLabel(MPID)
                .verifyLabelVaccineGivenWithinFourWeeks(VACCINE_GIVEN_WITHIN_4_WEEKS)
                .verifyMPIDVersionLabel(MPID_VERSION_DATE_NUMBER).clickSave();

        // patient vaccine full view
        UnifiedPageFactory.getPatientFullViewPage()
                .clickOnPatientVaccineHistoryOnGrid(CLICK_TO_VIEW)
                .verifyMPIDLabel(MPID)
                .verifyLabelVaccineGivenWithinFourWeeks(VACCINE_GIVEN_WITHIN_4_WEEKS)
                .verifyMPIDVersionLabel(MPID_VERSION_DATE_NUMBER);
    }
}
