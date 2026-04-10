package domain.web.featuresimpl.whole_test.beryllium.whodd;

import data.dto.WHODDSearchFieldsDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM_166532_Impl implements Feature {
    private final String productType = "Concomitant";
    private final String productNameAsReported = "Zimaina";
    private final String country = "Unspecified";
    private final String countryWhereDrugObtained = "";
    private final String drugAuthorizationCountry = "";
    private final String licenseCountry = "";

    private final WHODDSearchFieldsDto whoddSearchFieldsDto;

    public ELEM_166532_Impl(WHODDSearchFieldsDto whoddSearchFieldsDto) {
        this.whoddSearchFieldsDto = whoddSearchFieldsDto;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWhoDrugBrowserOverlay()
                .selectItemOne()
                .clickSelectBtn()
                .clickConfirmSelectionBtn()
                .setProductNameAsReported(whoddSearchFieldsDto.getProductName())
                .verifyCountryWhereDrugWasObtained(whoddSearchFieldsDto.getCountry())
                .verifyConcentration(whoddSearchFieldsDto.getConcentration())
                .saveProductDetails();

        UnifiedPageFactory.getCaseDetailsPage()
                .verifyProductEncoding(whoddSearchFieldsDto.getProductName(), true)
                .clickOnProductInGrid(whoddSearchFieldsDto.getProductName())
                .verifyCountryWhereDrugobtained(whoddSearchFieldsDto.getCountry())
                .verifyConcentration(whoddSearchFieldsDto.getConcentration())
                .verifyConcentrationUnit(whoddSearchFieldsDto.getConcentrationUnit())
                .verifyFormulation(whoddSearchFieldsDto.getFormulation());

    }
}
