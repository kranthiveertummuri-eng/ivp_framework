package domain.web.featuresimpl.api;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import data.models.caseintake.IntakeComponentModel;
import data.enums.AppUser;

public class CreateIntakeFeature implements Feature {


    private final AppUser appUser;
    private final IntakeComponentModel intakeModel;

    public CreateIntakeFeature(AppUser appUser, IntakeComponentModel intakeModel) {
        this.appUser = appUser;
        this.intakeModel = intakeModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        APIPageFactory.getAPIInsert().createIntake(appUser, intakeModel);
    }
}
