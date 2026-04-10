package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.SelenideElement;
import data.enums.caseintake.Button;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import org.testng.Assert;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.waitUntil;

public class ToasterOverlay implements IToasterOverlay {
    SelenideElement toasterParent = $x("//div[@class='forceVisualMessageQueue']"),
            toasterTitle = toasterParent.$x(".//div[contains(@class,'toastTitle')]"),
            toasterMessage = toasterParent.$x(".//span[contains(@class,'toastMessage')]"),
            closeToasterBtn = toasterParent.$$x(".//button").findBy(attribute("title", Button.CLOSE.getName()));

    @Override
    public IToasterOverlay verifyToasterTitle(String title) {
        TimeUtils.tryWaitUntil(() -> toasterParent.exists());
        Assert.assertEquals(toasterTitle.getText(), title);
        return UnifiedPageFactory.getToasterOverlay();
    }

    @Override
    public IToasterOverlay verifyToasterMessage(String message) {
        TimeUtils.tryWaitUntil(() -> toasterParent.exists());
        Assert.assertEquals(toasterMessage.getText(), message);
        return UnifiedPageFactory.getToasterOverlay();
    }

    @Override
    public IToasterOverlay closeToaster() {
        closeToasterBtn.shouldBe(enabled).execute(jsClick());
        toasterParent.shouldNot(visible, Duration.ofSeconds(12));
        return UnifiedPageFactory.getToasterOverlay();
    }

}
