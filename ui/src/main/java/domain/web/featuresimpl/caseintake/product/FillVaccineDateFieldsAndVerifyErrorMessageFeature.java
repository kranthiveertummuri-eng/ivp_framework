package domain.web.featuresimpl.caseintake.product;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IProductFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.StringUtilInternal;

import java.util.List;


public class FillVaccineDateFieldsAndVerifyErrorMessageFeature implements Feature {

    private String productNameAsReported;
    private List<String> inputDates;
    private String expectedErrorMessage;


    public FillVaccineDateFieldsAndVerifyErrorMessageFeature(String productNameAsReported, List<String> inputDates, String expectedErrorMessage) {
        this.productNameAsReported = productNameAsReported;
        this.inputDates = inputDates;
        this.expectedErrorMessage = expectedErrorMessage;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IProductFullViewEdit productFullViewEdit = UnifiedPageFactory.getCaseDetailsPage()
                .clickProductEditIcon(productNameAsReported);
        for (String inputDate : inputDates) {
            productFullViewEdit
                    .enterFirstDose(inputDate)
                    .enterFirstDose(inputDate)
                    .verifyFirstDoseErrorMessage(expectedErrorMessage);
        }
        productFullViewEdit.clickCancel();
    }

}
