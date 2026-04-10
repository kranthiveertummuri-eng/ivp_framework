package domain.web.featuresimpl.caseintake.product;

import data.dto.CPDSearchFieldsForDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.List;
import java.util.Objects;

public class ReEncodeProductViaManualFlow_Impl implements Feature {

    private final String originalProductNameAsReported;
    private final String newProductNameAsReported;
    private final CPDSearchFieldsForDto cpdSearchFieldsForDto;
    private List<String> ingredientsToBeDeselected;

    public ReEncodeProductViaManualFlow_Impl(String originalProductNameAsReported, String newProductNameAsReported, CPDSearchFieldsForDto cpdSearchFieldsForDto, List<String> ingredientsToBeDeselected) {
        this.originalProductNameAsReported = originalProductNameAsReported;
        this.newProductNameAsReported = newProductNameAsReported;
        this.cpdSearchFieldsForDto = cpdSearchFieldsForDto;
        this.ingredientsToBeDeselected = ingredientsToBeDeselected;
    }

    public ReEncodeProductViaManualFlow_Impl(String originalProductNameAsReported, String newProductNameAsReported, CPDSearchFieldsForDto cpdSearchFieldsForDto) {
        this.originalProductNameAsReported = originalProductNameAsReported;
        this.newProductNameAsReported = newProductNameAsReported;
        this.cpdSearchFieldsForDto = cpdSearchFieldsForDto;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickProductEditIcon(originalProductNameAsReported)
                .setProductNameAsReported(newProductNameAsReported)
                .clickCPDBrowserIcon();
        if (UnifiedPageFactory.getWrappedGlobalHeader().verifyIfNoticeIsDisplayed(true)) {
            UnifiedPageFactory.getWrappedGlobalHeader()
                    .clickCloseOnNoticePopUp();
        }
        if (Objects.nonNull(ingredientsToBeDeselected)) {
            for (String ingredient : ingredientsToBeDeselected) {
                UnifiedPageFactory.getCPDBrowserOverlay()
                        .deSelectIngredient(ingredient);
            }
            UnifiedPageFactory.getCPDBrowserOverlay()
                    .fillAllFields(cpdSearchFieldsForDto)
                    .executeBrowserSearch()
                    .selectItemOne()
                    .clickSelectBtn();
            UnifiedPageFactory.getProductFullViewEdit()
                    .verifyEncodedSuccessfullyMessage()
                    .waitUntilDisplayed()
                    .clickSave();
        }
    }
}

