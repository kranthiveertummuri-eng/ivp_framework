package domain.web.featuresimpl.salesforce.login;

import data.enums.AppUser;
import domain.web.featuresimpl.Feature;
import utils.TestContext;

public class LoginAnotherUserFeature implements Feature {

    private final AppUser appUser;

    public LoginAnotherUserFeature(AppUser appUser) {

        this.appUser = appUser;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        LoginAnotherUser.logoutAndLoginAnotherUser(appUser);
        TestContext.setAppUser(appUser);
    }
}
