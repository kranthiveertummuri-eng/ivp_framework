package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.picklists.ProductTypeSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import static data.constans.UIWarnings.INVALID_PRODUCT_TYPE_SELECTED;

public class Verify_Case_Seriousness_Criteria_In_Case_Overview_Impl implements Feature {

    public Verify_Case_Seriousness_Criteria_In_Case_Overview_Impl(String label,String value) {
        this.value = value;
        this.label = label;
    }

    String value;
    String label;

    @Override
    public void init() {
    }

    @Override
    public void execute() {

     UnifiedPageFactory.getCaseOverviewFullView()
             .verifyCaseSeriousnessCriteria(label,value);
    }
}
