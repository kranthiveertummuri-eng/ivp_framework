package domain.web.featuresimpl.caseintake.inboxitems;

import domain.web.featuresimpl.Feature;

public class ChangeBusinessUnitAssignBackToTheCurrentBusinessUnitOnInboxWorklistFeature implements Feature {


    private final String inboxName;

    public ChangeBusinessUnitAssignBackToTheCurrentBusinessUnitOnInboxWorklistFeature(String inboxName) {
        this.inboxName = inboxName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        System.out.println();
    }
}