package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IIntakeSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.EventComponentModel;
import utils.LocalizationUtils;

public class FillEventInfoOnIntakeSearchFeature extends IntakeRecordBaseFeature implements Feature {

    private final EventComponentModel eventComponentModel;
    private final IIntakeSearchPage intakeSearchPage = UnifiedPageFactory.getIntakeSearchPage();

    public FillEventInfoOnIntakeSearchFeature(EventComponentModel eventComponentModel) {
        this.eventComponentModel = eventComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (null != eventComponentModel.getEventAsReported()) {
            intakeSearchPage.fillEventAsReported(LocalizationUtils.translate(eventComponentModel.getEventAsReported()));
        }
        if (null != eventComponentModel.getStartDate()) {
            intakeSearchPage.fillEventStartDate(eventComponentModel.getStartDate());
        }
    }
}