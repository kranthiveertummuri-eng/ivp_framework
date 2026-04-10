package domain.web.pageobjects.pages.salesforce;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;

public interface ILoginPage {
    ILoginPage setName(String name);

    ILoginPage logoutIfRequired();

    ILoginPage setPassword(String pass);

    void clickSingIn();

    ILoginPage open();

    IGlobalHeader performLoginAndSwitchApp(AppUser user, SfAppName appName);
}
