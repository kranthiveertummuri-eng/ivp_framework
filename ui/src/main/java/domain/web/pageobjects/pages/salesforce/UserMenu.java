package domain.web.pageobjects.pages.salesforce;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.AbstractComponent;
import domain.web.pageobjects.overlays.salesforce.IBellNotificationOverlay;
import domain.web.pageobjects.overlays.salesforce.IUserMenuOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.apache.commons.lang3.StringUtils;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForPageLoadNew;

public class UserMenu extends AbstractComponent implements IUserMenu {
    private final SelenideElement parent = $("span.button-container-a11y");
    private final SelenideElement userMenu = parent.$("span.uiImage");
    private final SelenideElement bellNotification = parent.$x(".//lightning-icon[contains(@class, 'notification')]");
    private final SelenideElement notificationCount = $x("//span[@class = 'counterLabel']");
    private final SelenideElement bellIcon = $x("//div[@class=\"unsNotificationsCounter\"]");

    @Override
    public IUserMenuOverlay openUserMenu() {
        userMenu.execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedUserMenuOverlay();
    }

    @Override
    public IBellNotificationOverlay clickBellNotification() {
        bellNotification.execute(jsClick());
        return CaseIntakePageFactory.getWrappedBellNotificationOverlay();
    }

    @Override
    public int getBellNotificationCount() {
        waitForPageLoadNew();
        bellIcon.shouldBe(Condition.visible, TimeUtils.TIMEOUT_XXL);
        if (!notificationCount.isDisplayed()) {
            return 0;
        } else if (notificationCount.getText().equals("20+")) {
            clickBellNotification();
            return 0;
        } else {
            return Integer.parseInt(notificationCount.getText());
        }
    }

    @Override
    public IUserMenu waitUntilBellNotificationAppears(Duration duration) {
        notificationCount.shouldHave(Condition.exactText("1"), duration);
        return CaseIntakePageFactory.getWrappedUserMenu();
    }

    @Override
    public IUserMenu verifyBellNotificationCounterIncreasedByOne(int count) {
        notificationCount.shouldHave(Condition.exactText(String.valueOf(count + 1)), TimeUtils.TIMEOUT_XXXL);
        return CaseIntakePageFactory.getWrappedUserMenu();
    }
}