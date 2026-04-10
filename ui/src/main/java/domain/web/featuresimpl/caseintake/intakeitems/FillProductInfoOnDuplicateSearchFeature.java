package domain.web.featuresimpl.caseintake.intakeitems;

import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class FillProductInfoOnDuplicateSearchFeature implements Feature {

    private final ProductComponentModel productComponentModel;
    private final IDuplicateSearchPage duplicateSearchPage = UnifiedPageFactory.getDuplicateSearchPage();

    public FillProductInfoOnDuplicateSearchFeature(ProductComponentModel productComponentModel) {
        this.productComponentModel = productComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (null != productComponentModel.getProductName()) {
            duplicateSearchPage.fillProductName(productComponentModel.getProductName());
        }
        if (null != productComponentModel.getGenericName()) {
            duplicateSearchPage.fillProductGenericName(productComponentModel.getGenericName());
        }
    }
}
