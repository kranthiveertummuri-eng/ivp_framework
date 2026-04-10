package domain.web.featuresimpl.salesforce.login;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class Logout_Impl implements Feature {

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedUserMenu().openUserMenu().logOut();
    }
}
