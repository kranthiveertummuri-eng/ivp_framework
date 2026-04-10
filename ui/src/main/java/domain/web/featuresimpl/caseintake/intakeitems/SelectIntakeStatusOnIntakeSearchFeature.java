package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class SelectIntakeStatusOnIntakeSearchFeature extends IntakeRecordBaseFeature implements Feature {

    private final String intakeStatus;

    public SelectIntakeStatusOnIntakeSearchFeature(String intakeStatus) {
        this.intakeStatus = intakeStatus;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getIntakeSearchPage()
                .selectIntakeStatusData(intakeStatus)
                .verifySelectedIntakeStatus(intakeStatus);
    }

}
