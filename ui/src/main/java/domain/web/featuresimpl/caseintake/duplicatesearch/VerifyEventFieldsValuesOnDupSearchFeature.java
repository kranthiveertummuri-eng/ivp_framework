package domain.web.featuresimpl.caseintake.duplicatesearch;

import data.models.caseintake.EventComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.IIntakeSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyEventFieldsValuesOnDupSearchFeature extends IntakeRecordBaseFeature implements Feature {

    private final EventComponentModel eventComponentModel;
    private final IDuplicateSearchPage duplicateSearchPage = UnifiedPageFactory.getDuplicateSearchPage();

    public VerifyEventFieldsValuesOnDupSearchFeature(EventComponentModel eventComponentModel) {
        this.eventComponentModel = eventComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (null != eventComponentModel.getMedDraPT()) {
            duplicateSearchPage.verifyPT(eventComponentModel.getMedDraPT());
        }
    }
}