package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import data.models.caseintake.IntakeComponentModel;

public class OpenCaseIntakeAppAndOpenIntakeByIdFeature implements Feature {

    private final String intakeId;
    private IntakeComponentModel intakeModel;

    public OpenCaseIntakeAppAndOpenIntakeByIdFeature(String intakeId, IntakeComponentModel intakeModel) {
        this.intakeId = intakeId;
        this.intakeModel = intakeModel;
    }

    public OpenCaseIntakeAppAndOpenIntakeByIdFeature(String intakeId) {
        this.intakeId = intakeId;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        new IntakeRecordBaseFeature()
                .openCaseIntakeAppAndOpenIntakeById(intakeId);
    }
}