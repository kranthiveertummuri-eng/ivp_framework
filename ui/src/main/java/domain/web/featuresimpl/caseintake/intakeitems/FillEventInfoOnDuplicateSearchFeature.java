package domain.web.featuresimpl.caseintake.intakeitems;

import data.models.caseintake.EventComponentModel;
import data.picklists.Section;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class FillEventInfoOnDuplicateSearchFeature implements Feature {

    private final EventComponentModel eventComponentModel;
    private final IDuplicateSearchPage duplicateSearchPage = UnifiedPageFactory.getDuplicateSearchPage();

    public FillEventInfoOnDuplicateSearchFeature(EventComponentModel eventComponentModel) {
        this.eventComponentModel = eventComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (null != eventComponentModel.getEventAsReported()) {
            duplicateSearchPage.fillEventAsReported(eventComponentModel.getEventAsReported());
        }
        if (null != eventComponentModel.getMedDraPT()) {
            duplicateSearchPage.fillEventPT(eventComponentModel.getMedDraPT());
        }
        duplicateSearchPage.scrollAndVerifySection(Section.EVENT.getValue());
    }
}
