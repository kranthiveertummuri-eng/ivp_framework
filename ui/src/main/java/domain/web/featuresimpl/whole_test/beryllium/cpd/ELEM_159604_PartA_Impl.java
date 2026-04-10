package domain.web.featuresimpl.whole_test.beryllium.cpd;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

import static data.enums.caseintake.ProductEncodingTerms.PLACEBO_DOMINGO_BE;

public class ELEM_159604_PartA_Impl implements Feature {

    private final CPDSearchFieldsForDto cpdSearchFieldsForDto;


    public ELEM_159604_PartA_Impl(CPDSearchFieldsForDto cpdSearchFieldsForDto) {
        this.cpdSearchFieldsForDto = cpdSearchFieldsForDto;
        }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .clickCPDBrowserIcon()
                .setName(cpdSearchFieldsForDto.getName())
                .selectProductTypes(cpdSearchFieldsForDto.getProductTypes())
                .selectCountry(cpdSearchFieldsForDto.getCountry())
                .executeBrowserSearch()
                .clickGearIcon()
                .moveSpecificAvailableFieldsToSelectedOnSettingsPopUp(UIStrings.NON_COMPANY_PRODUCT)
                .saveSettings()
                .verifyNonCompanyProductInSearchResults(UIStrings.FLAG_Y)
                .selectItemByApprovalname(cpdSearchFieldsForDto.getName())
                .clickSelectBtn();
        UnifiedPageFactory.getProductFullViewEdit()
                .waitUntilDisplayed()
                .setProductNameAsReported(cpdSearchFieldsForDto.getName())
                .clickSave();

    }
}

