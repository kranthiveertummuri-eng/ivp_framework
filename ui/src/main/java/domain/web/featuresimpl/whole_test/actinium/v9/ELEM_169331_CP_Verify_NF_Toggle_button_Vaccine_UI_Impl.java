package domain.web.featuresimpl.whole_test.actinium.v9;

import data.constans.UIStrings;
import data.enums.caseintake.ProductEncodingTerms;
import data.picklists.NF;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class ELEM_169331_CP_Verify_NF_Toggle_button_Vaccine_UI_Impl implements Feature {
    private String vaccinationFacility;
    private List<String> vaccinationFacilityNFValues;
    private String vaccinationFacilityNFValue;

    private String vaccinationFacilityType;
    private List<String> vaccinationFacilityTypeNFValues;
    private String vaccinationFacilityTypeNFValue;

    private String militaryFlag;
    private List<String> militaryFlagNFValues;
    private String militaryFlagNFValue;


    private String vaccinationSite;
    private List<String> vaccinationSiteNFValues;
    private String vaccinationSiteNFValue;

    @Override
    public void init() {

        vaccinationFacility = UIStrings.VACCINATION_FACILITY;
        vaccinationFacilityNFValues = List.of(NF.NI.getText());
        vaccinationFacilityNFValue = vaccinationFacilityNFValues.get(0);

        vaccinationFacilityType = UIStrings.VACCINATION_FACILITY_TYPE;
        vaccinationFacilityTypeNFValues = List.of(NF.OTH.getText(), NF.UNK.getText());
        vaccinationFacilityTypeNFValue = vaccinationFacilityTypeNFValues.get(0);

        militaryFlag = UIStrings.MILITARY_FLAG;
        militaryFlagNFValues = List.of(NF.NI.getText());
        militaryFlagNFValue = militaryFlagNFValues.get(0);


        vaccinationSite = UIStrings.VACCINATION_SITE;
        vaccinationSiteNFValues = List.of(NF.MASKED.getText(), NF.ASKU.getText(), NF.NASK.getText());
        vaccinationSiteNFValue = vaccinationSiteNFValues.get(0);

    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .selectProductIndicator(ProductEncodingTerms.VACCINE);

        UnifiedPageFactory.getProductFullViewEdit()
                .verifyAndSelectNFValues(vaccinationFacility, vaccinationFacilityNFValues, vaccinationFacilityNFValue)
                .verifyAndSelectNFValues(vaccinationFacilityType, vaccinationFacilityTypeNFValues, vaccinationFacilityTypeNFValues.get(0))
                .verifyAndSelectNFValues(militaryFlag, militaryFlagNFValues, militaryFlagNFValues.get(0))
                .clickSave()
                .clickOnProductInGrid(UIStrings.CLICK_TO_VIEW);
        UnifiedPageFactory.getProductFullView()
                .verifyVaccinationFacilityNFValue(vaccinationFacilityNFValue)
                .verifyVaccinationFacilityTypeNFValue(vaccinationFacilityTypeNFValue)
                .verifyMilitaryFlagNFValue(militaryFlagNFValue)
                .clickNewDosageInformation()
                .verifyAndSelectNFValues(vaccinationSite, vaccinationSiteNFValues, vaccinationSiteNFValue)
                .clickProdDosageSaveButton()
                .clickProdDosageGridLink(UIStrings.CLICK_TO_VIEW)
                .verifyVaccinationSiteNFValue(vaccinationSiteNFValue);
    }
}
