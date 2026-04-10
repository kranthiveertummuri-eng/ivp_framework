package domain.web.featuresimpl.whole_test.beryllium.study;

import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.UiStringUtils;

import java.util.List;

public class ELEM_124204_Impl implements Feature {
    private final String protocolId;
    private final String studyArmName;
    private final String studyProductName;
    private final String studyProductNameShort;
    private final List<String> activeSubstance;
    private final String licenseNumber;
    private final String licenseCountryRegion;
    private final String licenseName;
    private final String licenseCodeType;

    private final String newCountryWhereDrugWasObtained = CountrySnowflake.FR.getLabelLocalized();
    private final String newDrugAuthorizationCountry = CountrySnowflake.JP.getLabelLocalized();


    public ELEM_124204_Impl(String protocolId, String studyArmName, String studyProductName, List<String> activeSubstance, String licenseNumber, String licenseCountryRegion, String licenseName, String licenseCodeType) {
        this.protocolId = protocolId;
        this.studyArmName = studyArmName;
        this.studyProductName = studyProductName;
        this.studyProductNameShort = UiStringUtils.getShortProductNameFromFullProductName(studyProductName);
        this.activeSubstance = activeSubstance;
        this.licenseNumber = licenseNumber;
        this.licenseCountryRegion = licenseCountryRegion;
        this.licenseName = licenseName;
        this.licenseCodeType = licenseCodeType;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewStudy()
                .clickStudyBrowser()
                .enterProtocolInBrowser(protocolId)
                .clickSearchButton()
                .selectStudyByStudyArmName(studyArmName)
                .clickStudyBrowserSelectionBtn()
                .selectStudyProduct(studyProductName)
                .addProduct()
                .clickSaveButton()
                .clickOnProductInGrid(studyProductNameShort)
                .expandAdditionalInformationSection()
                .verifyLicenseNumber(licenseNumber)
                .verifyLicenseCountryRegion(licenseCountryRegion)
                .verifyLicenseName(licenseName)
                .verifyLicenseCodeType(licenseCodeType)
                .clickOnEditButtonFullView()
                .setCountryWhereDrugWasObtained(newCountryWhereDrugWasObtained)
                .setDrugAuthorizationCountry(newDrugAuthorizationCountry)
                .clickSave();
        UnifiedPageFactory.getProductFullView()
                .verifyCountryWhereDrugobtained(newCountryWhereDrugWasObtained)
                .verifyDrugAuthorization(newDrugAuthorizationCountry)
                .expandSubstanceInformation()
                .clickOnViewAllSubstanceInformation();
        for (String substance : activeSubstance) {
            UnifiedPageFactory.getProductFullView()
                    .verifyThatSubstanceInformationGridContainsItem(substance);
        }
    }
}