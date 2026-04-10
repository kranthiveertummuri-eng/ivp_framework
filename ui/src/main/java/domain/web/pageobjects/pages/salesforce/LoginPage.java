package domain.web.pageobjects.pages.salesforce;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.SystemProperties;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.pages.AbstractPage;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TestContext;

import static com.codeborne.selenide.Selenide.$;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class LoginPage extends AbstractPage implements ILoginPage {
    private final SelenideElement usernameInput = $("#username"),
            passwordInput = $("#password"),
            loginBtn = $("#Login"),
            header = $("#oneHeader"),
            cancelChangePassword = $("#cancel-button");


    @Override
    public ILoginPage setName(String name) {
        usernameInput.setValue(name);
        return this;
    }
    @Override
    public ILoginPage logoutIfRequired() {
        if(usernameInput.is(Condition.not(Condition.exist))) {
            CaseIntakePageFactory.getWrappedUserMenu().openUserMenu().logOut();
        }
        return this;
    }
    @Override
    public ILoginPage setPassword(String pass) {
        passwordInput.setValue(pass);
        return this;
    }

    @Override
    public void clickSingIn() {
        loginBtn.shouldBe(Condition.visible).execute(jsClick());
        if (cancelChangePassword.exists()) {
            cancelChangePassword.click();
        }
        waitForHTML();
        CaseIntakePageFactory.getWrappedCanvasOverlay().closeCanvasError();

        if (CaseIntakePageFactory.getWrappedLogInOverlay().isLoginOverlayDisplayed()) {
            CaseIntakePageFactory.getWrappedLogInOverlay().clickLogIn();
        }
        try{
            header.shouldBe(Condition.visible.because("Login failed"));
        }catch (Exception e){
            Selenide.refresh();
            waitForHTML();
            header.shouldBe(Condition.visible.because("Login failed"));
        }
    }

    @Override
    public ILoginPage open() {
        String loginUrl = "true".equals(SystemProperties.SANDBOX_ENV) ? "https://test.salesforce.com/" : "https://login.salesforce.com/";
        Selenide.open(loginUrl);
        // WebDriverRunner.getWebDriver().manage().window().maximize();
        return CaseIntakePageFactory.getWrappedLoginPage();
    }

    @Override
    public IGlobalHeader performLoginAndSwitchApp(AppUser user, SfAppName appName) {
        TestContext.setAppUser(user);
        TestContext.setSfApp(appName);
        // Perform login as user
        open()
                .logoutIfRequired()
                .setName(user.getUsername())
                .setPassword(user.getPassword())
                .clickSingIn();

        CaseIntakePageFactory.getWrappedGlobalHeader()
                .closePopUpIfPresent()
                // Switch app and close tabs
                .openApp(LocalizationUtils.translate(appName.getValue()));
        JavaScriptFunction.waitForHTML();
        CaseIntakePageFactory.getWrappedGlobalHeader()
                .closeAllTabs();
        return CaseIntakePageFactory.getWrappedGlobalHeader();
    }

}
