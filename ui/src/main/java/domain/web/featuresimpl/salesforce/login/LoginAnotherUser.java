package domain.web.featuresimpl.salesforce.login;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import data.enums.AppUser;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.NoAlertPresentException;
import utils.JavaScriptFunction;

public class LoginAnotherUser extends UserMenuBaseFeature {

    private final AppUser userModel;
    private static LoginAnotherUser loginAnotherUser;

    public LoginAnotherUser(AppUser userModel) {
        this.userModel = userModel;
    }

    public void logoutUser() {
        logout();
    }

    public void loginAgain() {
        CaseIntakePageFactory.getWrappedLoginPage()
                .setName(userModel.getUsername())
                .setPassword(userModel.getPassword())
                .setName(userModel.getUsername())
                .clickSingIn();
    }

    public static void logoutAndLoginAnotherUser(AppUser user) {
        loginAnotherUser = new LoginAnotherUser(user);
        loginAnotherUser.logoutUser();
        try {
            WebDriverRunner.getWebDriver().switchTo().alert().accept();
        } catch (NoAlertPresentException ignored) {
        }
        Selenide.sleep(2000);
        JavaScriptFunction.waitForPageLoadChromium();
        loginAnotherUser.loginAgain();
        Selenide.sleep(3000);
        JavaScriptFunction.waitForPageLoadNew();
    }
}
