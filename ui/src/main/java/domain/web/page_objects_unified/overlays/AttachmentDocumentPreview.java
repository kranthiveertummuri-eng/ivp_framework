package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import data.constans.UIStrings;
import domain.web.page_objects_unified.pages.IAttachmentFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utils.TimeUtils;

import java.util.ArrayList;

public class AttachmentDocumentPreview implements IAttachmentDocumentPreview {
    private SelenideElement documentContainsPiiInformationHeader = Selenide.$x("//h2[text() = '" + UIStrings.DOCUMENT_CONTAINS_PII_INFORMATION + "']");

    @Override
    public IAttachmentFullView verifyIfDocumentPreviewIsAvailable(boolean shouldBeAvailable) {
        WebDriver driver = WebDriverRunner.getWebDriver();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        TimeUtils.tryWaitUntil(() -> documentContainsPiiInformationHeader.exists(), TimeUtils.TIMEOUT_L);
        if (documentContainsPiiInformationHeader.exists()) {
            verifyIfPreviewIsAvailable(!documentContainsPiiInformationHeader.exists(), shouldBeAvailable);
        } else {

            Selenide.$x("//iframe").shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL);
            driver.switchTo().frame(Selenide.$x("//iframe"));
            TimeUtils.waitABit(TimeUtils.TIMEOUT_L);
            TimeUtils.tryWaitUntil(() -> Selenide.$("header.bcpr-PreviewHeader").exists(), TimeUtils.TIMEOUT_L);
            verifyIfPreviewIsAvailable(Selenide.$("header.bcpr-PreviewHeader").exists(), shouldBeAvailable);
        }
        driver.close();
        driver.switchTo().window(tabs.get(0));
        return UnifiedPageFactory.getAttachmentFullView();
    }

    @Override
    public IAttachmentFullView verifyIfPreviewIsAvailable(boolean actualAvailable, boolean expectedAvailable) {
        Assert.assertEquals(actualAvailable, expectedAvailable, "Verifying if document preview is available");
        return UnifiedPageFactory.getAttachmentFullView();
    }

}
