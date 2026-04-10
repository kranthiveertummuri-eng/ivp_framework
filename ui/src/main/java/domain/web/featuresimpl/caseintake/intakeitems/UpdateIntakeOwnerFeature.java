package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.AppUser;
import domain.web.featuresimpl.Feature;
import helpers.SOQLHelpers;
import data.models.caseintake.InboxComponentModel;
import repository.intake.ConsumerIntakeRecordDataRepo;

import static org.testng.Assert.assertEquals;

public class UpdateIntakeOwnerFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel intakeModel;
    private final AppUser user;

    public UpdateIntakeOwnerFeature(InboxComponentModel intakeModel, AppUser user) {
        this.intakeModel = intakeModel;
        this.user = user;
    }

    @Override
    public void init() {
        new ConsumerIntakeRecordDataRepo().updateIntakeOwner(user, intakeModel.getId());
    }

    @Override
    public void execute() {
        assertEquals(SOQLHelpers.getOwnerByIntakeId(intakeModel.getId()), user.getName());
    }
}
