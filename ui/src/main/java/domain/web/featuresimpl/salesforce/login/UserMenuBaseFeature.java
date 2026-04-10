package domain.web.featuresimpl.salesforce.login;

import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.salesforce.ILoginPage;

public class UserMenuBaseFeature {

    ILoginPage logout() {
        return CaseIntakePageFactory.getWrappedUserMenu().openUserMenu().logOut();
    }
}
