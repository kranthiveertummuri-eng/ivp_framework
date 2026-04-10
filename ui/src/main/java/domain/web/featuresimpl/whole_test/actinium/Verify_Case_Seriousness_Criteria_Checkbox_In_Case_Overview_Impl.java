package domain.web.featuresimpl.whole_test.actinium;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class Verify_Case_Seriousness_Criteria_Checkbox_In_Case_Overview_Impl implements Feature {

    public Verify_Case_Seriousness_Criteria_Checkbox_In_Case_Overview_Impl(List<String> labels) {
               this.labels = labels;
    }

    List<String> labels;

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        labels.forEach(label-> UnifiedPageFactory.getCaseOverviewFullView()
             .verifyCaseSeriousnessCriteriaCheckboxIsSelected(label));
    }
}
