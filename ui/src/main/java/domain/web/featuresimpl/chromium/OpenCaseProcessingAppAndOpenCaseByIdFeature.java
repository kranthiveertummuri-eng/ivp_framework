package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;

public class OpenCaseProcessingAppAndOpenCaseByIdFeature implements Feature {

    private final String caseId;

    public OpenCaseProcessingAppAndOpenCaseByIdFeature(String caseId) {
        this.caseId = caseId;
    }
    @Override
    public void init() {

    }

    @Override
    public void execute() {
        new IntakeRecordBaseFeature()
                .openCaseProcessingAppAndOpenCaseById(caseId);
    }

}
