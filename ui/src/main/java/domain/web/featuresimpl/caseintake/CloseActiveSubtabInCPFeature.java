package domain.web.featuresimpl.caseintake;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;

public class CloseActiveSubtabInCPFeature extends IntakeRecordBaseFeature implements Feature {

    public CloseActiveSubtabInCPFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        closeActiveSubtabForCP();
    }
}