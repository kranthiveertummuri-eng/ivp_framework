package domain.web.featuresimpl.caseprocessing.localmanagement;

import data.models.caseprocessing.LocalEventComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyLocalEventFieldsFeature implements Feature {

    private final LocalEventComponentModel localEventComponentModel;

    public VerifyLocalEventFieldsFeature(LocalEventComponentModel localEventComponentModel) {
        this.localEventComponentModel = localEventComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .clickEventsGridLink(localEventComponentModel.getEventAsReported());
        UnifiedPageFactory.getLocalPacketEventView()
                .verifyAllFields(localEventComponentModel);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }
}
