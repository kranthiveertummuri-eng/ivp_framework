package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import data.enums.AppUser;

public class WaitUntilFollowUpCreatedFeature implements Feature {

    private final String intakeId;
    private final AppUser appUser;

    public WaitUntilFollowUpCreatedFeature(String intakeId, AppUser appUser) {

        this.intakeId = intakeId;
        this.appUser = appUser;
    }
    @Override
    public void init() {

    }

    @Override
    public void execute() {
        new IntakeRecordBaseFeature().waitUntilFollowUpCreated(intakeId, appUser);
    }
}
