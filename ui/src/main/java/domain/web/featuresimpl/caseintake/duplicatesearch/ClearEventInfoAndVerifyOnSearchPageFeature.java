package domain.web.featuresimpl.caseintake.duplicatesearch;

import data.models.caseintake.EventComponentModel;
import data.picklists.Section;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ClearEventInfoAndVerifyOnSearchPageFeature implements Feature {

    private final EventComponentModel eventComponentModel;
    private final IDuplicateSearchPage duplicateSearchPage = UnifiedPageFactory.getDuplicateSearchPage();

    public ClearEventInfoAndVerifyOnSearchPageFeature(EventComponentModel eventComponentModel) {
        this.eventComponentModel = eventComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (null != eventComponentModel.getMedDraPT()) {
            duplicateSearchPage.removeEventPT();
        }
        duplicateSearchPage.scrollAndVerifySection(Section.EVENT.getValue());
    }
}