package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import org.testng.Assert;
import utils.TimeUtils;

import static com.codeborne.selenide.Selenide.$x;

public class QueryLetterUploadFileOverlay implements IQueryLetterUploadFileOverlay {
    private SelenideElement parent = $x("//div[contains(@class, 'modal__container')][.//h1[text()='" + UIStrings.UPLOAD_FILE_SMALL_F + "']]");
    private SelenideElement fileInput = $x("//input[@type='file']");

    @Override
    public IQueryLetterUploadFileOverlay verifyThatUploadFileModalIsDisplayed() {
        TimeUtils.tryWaitUntil(() -> parent.isDisplayed());
        Assert.assertTrue(parent.isDisplayed(), "Upload File modal should be displayed");
        return UnifiedPageFactory.getQueryLetterUploadFileOverlay();
    }

    @Override
    public IQueryLetterOverlay uploadFile(String filePath) {
        switchToFileUploadFrame();
        fileInput.shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL).sendKeys(filePath);
        clickUpload();
        Selenide.switchTo().defaultContent();
        parent.shouldBe(Condition.not(Condition.visible), TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getQueryLetterOverlay();
    }

    private void switchToFileUploadFrame() {
        TimeUtils.tryWaitUntil(() ->  parent.$x(".//iframe[contains(@title, 'boxUploader')]").exists(), TimeUtils.TIMEOUT_XXL);
        Selenide.switchTo().frame(parent.$x(".//iframe[contains(@title, 'boxUploader')]").shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL));
    }
    @Override
    public IQueryLetterOverlay clickUpload() {
      $x("//button[.//text()='" + UIStrings.UPLOAD + "']").shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL).click();
        return UnifiedPageFactory.getQueryLetterOverlay();
    }
}
