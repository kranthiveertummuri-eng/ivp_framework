package domain.web.featuresimpl.caseintake.product;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import data.enums.caseintake.IngredientTerms;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.WaitUtils;

import java.util.List;

public class FillCPDSearchFieldsAndClickSearch_Impl implements Feature {

    private final CPDSearchFieldsForDto cpdSearchFieldsForDto;
    public FillCPDSearchFieldsAndClickSearch_Impl(CPDSearchFieldsForDto cpdSearchFieldsForDto)
    {
        this.cpdSearchFieldsForDto = cpdSearchFieldsForDto;
    }
    @Override
    public void init() {
    }

    @Override
    public void execute() {

        WaitUtils.waitForSpinnerToDisappear();

        if (cpdSearchFieldsForDto.getNameType() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .selectItem(cpdSearchFieldsForDto.getNameType());
        }
        if (cpdSearchFieldsForDto.getName() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .setName(cpdSearchFieldsForDto.getName());
        }
        if (cpdSearchFieldsForDto.getCountry() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .selectCountry(cpdSearchFieldsForDto.getCountry());
        }
        if (cpdSearchFieldsForDto.getLicenseProductTypes() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .selectLicenseProductTypes(cpdSearchFieldsForDto.getLicenseProductTypes());
        }
        if (cpdSearchFieldsForDto.getFormulation() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .setFormulation(cpdSearchFieldsForDto.getFormulation());
        }
        if (cpdSearchFieldsForDto.getIngredient() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .setIngredient(cpdSearchFieldsForDto.getIngredient());
        }
        if (cpdSearchFieldsForDto.getStrength() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .setStrength(cpdSearchFieldsForDto.getStrength());
        }
        if (cpdSearchFieldsForDto.getStrengthUnit() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .setStrengthUnit(cpdSearchFieldsForDto.getStrengthUnit());
        }
        if (cpdSearchFieldsForDto.getCompanyProductCode() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .setCompanyProductCode(cpdSearchFieldsForDto.getCompanyProductCode());
        }

        if (cpdSearchFieldsForDto.getWithdrawnLicense() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .turnWithdrawnLicenseToggleOnOff();
        }

        if (cpdSearchFieldsForDto.getIngredientsList() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .setIngredient(cpdSearchFieldsForDto.getIngredientsList());
        }

        if (cpdSearchFieldsForDto.getFullSearch() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .clickToEnableFullSearch();
        }

        if (cpdSearchFieldsForDto.getProductTypes() != null) {
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .selectProductTypes(cpdSearchFieldsForDto.getProductTypes());
        }
        UnifiedPageFactory.getCPDBrowserOverlay()
                .executeBrowserSearch();


    }
}

