package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyDuplicateSearchCheckboxesFeature extends IntakeRecordBaseFeature implements Feature {

    public VerifyDuplicateSearchCheckboxesFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage()
                .verifyIfSimpleSearchCheckboxIsVisible(true)
                .verifyIfIncludeInvalidCasesCheckboxIsVisible(true)
                .verifyIfIncludeDeletedCasesCheckboxIsVisible(true)
                .verifyIfIncludeAllReferencesCheckboxIsVisible(true)
                .verifyIncludeMappedCategories_Chkbx();
    }
}