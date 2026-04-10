package domain.web.featuresimpl.caseintake.product;

import data.dto.CPDSearchFieldsForDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.ICPDBrowserOverlay;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class VerifyCPDProductSearchResultsGrid_Impl implements Feature {

    private final CPDSearchFieldsForDto cpdSearchFieldsForDto;

    public VerifyCPDProductSearchResultsGrid_Impl(CPDSearchFieldsForDto cpdSearchFieldsForDto) {
        this.cpdSearchFieldsForDto = cpdSearchFieldsForDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        ICPDBrowserOverlay cpdBrowserOverlay = UnifiedPageFactory.getCPDBrowserOverlay();
        if (Objects.nonNull(cpdSearchFieldsForDto.getName())) {
            cpdBrowserOverlay
                    .verifyAllApprovalNameColumnCellsContainsValueInSearchResults(cpdSearchFieldsForDto.getName());
        }
        if (Objects.nonNull(cpdSearchFieldsForDto.getLicenseProductTypes())) {
            cpdBrowserOverlay
                    .verifyAllLicenseTypeColumnCellsContainsOneOfPossibleValuesInSearchResults(cpdSearchFieldsForDto.getLicenseProductTypes());
        }
        // Add custom fields to this condition, if they needs to be verified
        if (Objects.nonNull(cpdSearchFieldsForDto.getCompanyProductCode())) {
            cpdBrowserOverlay
                    .clickGearIcon()
                    .moveAllAvailableFieldsToSelectedOnSettingsPopUp()
                    .saveSettings();
        }
        if (Objects.nonNull(cpdSearchFieldsForDto.getCompanyProductCode())) {
            cpdBrowserOverlay
                    .verifyAllCompanyProductCodeColumnCellsContainsValueInSearchResults(cpdSearchFieldsForDto.getCompanyProductCode());
        }

        if (Objects.nonNull(cpdSearchFieldsForDto.getIngredientsList())) {
            cpdBrowserOverlay
                    .verifyListOfIngredientsColumnCellsContainValueInSearchResults(cpdSearchFieldsForDto.getIngredientsList());
        }
    }

}
