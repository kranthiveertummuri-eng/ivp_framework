package domain.web.pageobjects.overlays.salesforce;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.salesforce.ILoginPage;
import utils.JavaScriptFunction;

import static com.codeborne.selenide.Selenide.$;

public class UserMenuOverlay extends AbstractOverlay implements IUserMenuOverlay {
    private final SelenideElement parent = $("div.userProfilePanel "),
            logOutButton = parent.$("a.logout ");

    @Override
    public ILoginPage logOut() {
        logOutButton.execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedLoginPage();
    }
}