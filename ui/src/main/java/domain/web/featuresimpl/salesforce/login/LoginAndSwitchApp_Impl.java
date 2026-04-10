package domain.web.featuresimpl.salesforce.login;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import lombok.extern.java.Log;

@Log
public class LoginAndSwitchApp_Impl implements Feature {
    private final AppUser appUser;
    private final SfAppName sfAppName;

    public LoginAndSwitchApp_Impl(AppUser appUser, SfAppName sfAppName) {
        this.appUser = appUser;
        this.sfAppName = sfAppName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedLoginPage()
                .performLoginAndSwitchApp(appUser, sfAppName);
    }

}