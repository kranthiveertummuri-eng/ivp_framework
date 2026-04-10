package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import data.models.caseintake.IntakeComponentModel;

public class OpenIntakeByIdFeature extends IntakeRecordBaseFeature implements Feature {

    private final String intakeId;
    private final IntakeComponentModel intakeModel;

    public OpenIntakeByIdFeature(String intakeId, IntakeComponentModel intakeModel) {
        this.intakeId = intakeId;
        this.intakeModel = intakeModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        openIntakeById(intakeId);
    }
}