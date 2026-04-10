package web.salesforce;

import com.codeborne.selenide.WebDriverRunner;
import com.slack.api.bolt.App;
import data.enums.AppUser;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.FeatureExecutor;
import domain.web.pageobjects.pages.salesforce.LoginPage;
import lombok.extern.java.Log;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import org.openqa.selenium.WebDriverException;
import org.testng.annotations.AfterMethod;
import web.BaseWebTest;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static com.codeborne.selenide.Selenide.open;

@Log
public class SFBaseWebTest extends BaseWebTest {
    protected final List<Feature> features = new ArrayList<>();
    protected List<InboxComponentModel> inboxItemModels = new ArrayList<>();

    public SFBaseWebTest add(Feature feature) {
        features.add(feature);
        return this;
    }

    public void trigger() {
        openSalesforce();
        WebDriverRunner.getWebDriver().manage().timeouts().pageLoadTimeout(30, TimeUnit.SECONDS);
        new FeatureExecutor(features).execute();
        features.clear();
    }

    protected void openSalesforce() {
        openSalesforce(testEnvironment.getEnvUrl());
        logInSalesforce(AppUser.US_GLOBAL_INTAKE_USER_1);
    }

    protected void openSalesforce(AppUser userModel) {
        openSalesforce(testEnvironment.getEnvUrl());
        logInSalesforce(userModel);
    }

    protected void openSalesforce(String url) {
        open(url);
        try{
            WebDriverRunner.getWebDriver().manage().window().maximize();
        }catch (WebDriverException ex) {
            ex.getMessage();
        }
    }

    protected void logInSalesforce(UserModel user) {
        new LoginPage()
                .setName(user.getUsername())
                .setPassword(user.getPassword())
                .clickSingIn();
    }

    protected void logInSalesforce(AppUser user) {
        new LoginPage()
                .setName(user.getUsername())
                .setPassword(user.getPassword())
                .clickSingIn();
    }

    @AfterMethod(alwaysRun = true)
    public void clearFeatures() {
        features.clear();
    }
}