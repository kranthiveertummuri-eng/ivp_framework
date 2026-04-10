package domain.web.featuresimpl.caseintake.product;

import data.dto.WHODDSearchFieldsDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.WaitUtils;

public class FillWHOSearchFieldsAndClickSearch_Impl implements Feature {


    private final WHODDSearchFieldsDto whoddSearchFieldsDto;

    public FillWHOSearchFieldsAndClickSearch_Impl(WHODDSearchFieldsDto whoddSearchFieldsDto) {
        this.whoddSearchFieldsDto = whoddSearchFieldsDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IWhoDrugBrowserOverlay whoDrugBrowserOverlay = UnifiedPageFactory.getWhoDrugBrowserOverlay();
        WaitUtils.waitForSpinnerToDisappear();
        whoDrugBrowserOverlay.setCountryText("");
        if (whoddSearchFieldsDto.getFullSearch() != null) {
            whoDrugBrowserOverlay.turnFullSearch(whoddSearchFieldsDto.getFullSearch());
        }
        if (whoddSearchFieldsDto.getCountry() != null) {
            whoDrugBrowserOverlay.setCountryText(whoddSearchFieldsDto.getCountry());
        }
        if (whoddSearchFieldsDto.getProductName() != null) {
            whoDrugBrowserOverlay.setProductName(whoddSearchFieldsDto.getProductName());
        }
        if (whoddSearchFieldsDto.getIngredient() != null) {
            whoDrugBrowserOverlay.setIngredient(whoddSearchFieldsDto.getIngredient());
        }
        if (whoddSearchFieldsDto.getFormulation() != null) {
            whoDrugBrowserOverlay.setFormulation(whoddSearchFieldsDto.getFormulation());
        }
        if (whoddSearchFieldsDto.getStrengthAndUnit() != null) {
            whoDrugBrowserOverlay.setStrengthAndUnit(whoddSearchFieldsDto.getStrengthAndUnit());
        }
        if (whoddSearchFieldsDto.getMah() != null) {
            whoDrugBrowserOverlay.setMAH(whoddSearchFieldsDto.getMah());
        }
        whoDrugBrowserOverlay.expandAdvancedSearch();
        if (whoddSearchFieldsDto.getMedicalProductId() != null) {
            whoDrugBrowserOverlay.setMedicalProductId(whoddSearchFieldsDto.getMedicalProductId());
        }
        if (whoddSearchFieldsDto.getAtcCodeDescription() != null) {
            whoDrugBrowserOverlay.setAtcCodeDescription(whoddSearchFieldsDto.getAtcCodeDescription());
        }
        if (whoddSearchFieldsDto.getIngredientsList() != null) {
            whoDrugBrowserOverlay.setIngredient(whoddSearchFieldsDto.getIngredientsList());
        }
        whoDrugBrowserOverlay.executeSearch();
    }
}

