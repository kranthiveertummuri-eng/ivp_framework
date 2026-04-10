package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.AppUser;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;

import java.util.Objects;

public class ChangeIntakeOwnerFeature implements Feature {

    private final String intakeId;
    private final AppUser appUser;
    private AppUser queryUser;

    public ChangeIntakeOwnerFeature(String intakeId, AppUser appUser) {
        this.intakeId = intakeId;
        this.appUser = appUser;
    }

    public ChangeIntakeOwnerFeature(String intakeId, AppUser appUser, AppUser queryUser) {
        this.intakeId = intakeId;
        this.appUser = appUser;
        this.queryUser = queryUser;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (Objects.isNull(queryUser)) {
            APIPageFactory.getAPIUpdate()
                    .changeIntakeOwner(intakeId, appUser);
        } else {
            APIPageFactory.getAPIUpdate()
                    .changeIntakeOwner(intakeId, appUser, queryUser);
        }
    }
}