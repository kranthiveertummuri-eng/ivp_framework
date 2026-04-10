package domain.web.featuresimpl.whole_test.beryllium.jdrug;

import data.picklists.ProductTypeSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import static utils.LocalizationUtils.translate;

public class ELEM_120269_Impl implements Feature {

    private final String vaccineProductName = "Covishield";
    private final String concomitantProductName = "アジマルリン";


    @Override
    public void init() {

    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .selectProductIndicator(translate("Vaccine"))
                .selectProductType(ProductTypeSnowflake.TREATMENT.getLabelLocalized())
                .setProductNameAsReportedPressEnterAndVerifyEncodingMessage(concomitantProductName)
                .clickSave()
                .verifyProductEncoding(concomitantProductName, true);
    }

}