package domain.web.featuresimpl.caseprocessing.localmanagement;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyLocalUpcomingTasksListIsNotEmptyInTheWidgetFeature implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .verifyUpcomingAndOverdueTasksListIsNotEmpty();
    }
}
