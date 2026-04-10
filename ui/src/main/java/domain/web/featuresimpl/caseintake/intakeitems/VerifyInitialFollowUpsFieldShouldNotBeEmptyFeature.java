package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IInitialFollowUpOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyInitialFollowUpsFieldShouldNotBeEmptyFeature extends IntakeRecordBaseFeature implements Feature {

    private IInitialFollowUpOverlay initialFollowUpOverlay;
    private String fieldLabel;

    public VerifyInitialFollowUpsFieldShouldNotBeEmptyFeature(String fieldLabel) {
        this.fieldLabel = fieldLabel;
    }

    @Override
    public void init() {
        initialFollowUpOverlay = CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public void execute() {
        initialFollowUpOverlay.verifyFieldShouldNotBeEmptyAlertMessage(fieldLabel);
    }
}
