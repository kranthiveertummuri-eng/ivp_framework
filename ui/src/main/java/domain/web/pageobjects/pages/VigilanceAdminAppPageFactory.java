package domain.web.pageobjects.pages;

import domain.web.pageobjects.pages.vigilanceAdminApp.AdminConsolePage;
import domain.web.pageobjects.pages.vigilanceAdminApp.IAdminConsolePage;

public class VigilanceAdminAppPageFactory extends PageFactory {

    public static IAdminConsolePage getAdminConsolePage() {
        return wrap(new AdminConsolePage(), IAdminConsolePage.class);
    }

}