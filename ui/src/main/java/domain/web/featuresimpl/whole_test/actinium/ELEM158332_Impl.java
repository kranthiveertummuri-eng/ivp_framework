package domain.web.featuresimpl.whole_test.actinium;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class ELEM158332_Impl implements Feature {
    private final String productNameAsReported;
    private final String productNameAsReportedNotEncoded = "PRODUCT";
    private final String productIndicator;
    private final List<String> vaccinationDetailsFields;

    public ELEM158332_Impl(String productNameAsReported, String productIndicator,
                           List<String> vaccinationDetailsFields) {
        this.productNameAsReported = productNameAsReported;
        this.productIndicator = productIndicator;
        this.vaccinationDetailsFields = vaccinationDetailsFields;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductNameAsReportedPressEnterAndVerifyEncodingMessage(productNameAsReported)
                .verifyVaccinationDetailsFields(vaccinationDetailsFields)
                .clickSave()
                .clickOnProductInGrid(productNameAsReported)
                .verifyVaccinationDetailsFields(vaccinationDetailsFields)
                .clickOnEditButton()
                .verifyVaccinationDetailsFields(vaccinationDetailsFields);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .selectProductIndicator(productIndicator)
                .verifyVaccinationDetailsFields(vaccinationDetailsFields)
                .setProductNameAsReported(productNameAsReportedNotEncoded)
                .clickSave()
                .clickOnProductInGrid(productNameAsReportedNotEncoded)
                .verifyVaccinationDetailsFields(vaccinationDetailsFields)
                .clickOnEditButton()
                .verifyVaccinationDetailsFields(vaccinationDetailsFields);


    }
}
