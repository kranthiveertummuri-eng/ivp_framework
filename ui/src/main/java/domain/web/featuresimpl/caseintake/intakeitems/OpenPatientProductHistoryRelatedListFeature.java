package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIStrings;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class OpenPatientProductHistoryRelatedListFeature extends IntakeRecordBaseFeature implements Feature {
    ProductComponentModel productModel;

    public OpenPatientProductHistoryRelatedListFeature(ProductComponentModel productModel) {
        this.productModel = productModel;
    }

    @Override
    public void init() {}

    @Override
    public void execute() {
        waitForHTML();
        if (Objects.nonNull(productModel.getIndicationAsReported())) {
            UnifiedPageFactory.getCaseIntakeComponents().clickGridLink(UIStrings.INDICATION_AS_REPORTED, productModel.getIndicationAsReported());
        } else {
            UnifiedPageFactory.getCaseIntakeComponents().clickGridLink(UIStrings.PRODUCT_NAME_AS_REPORTED, productModel.getProductNameAsReported());
        }
    }
}