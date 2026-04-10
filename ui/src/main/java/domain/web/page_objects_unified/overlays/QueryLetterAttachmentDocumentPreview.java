package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import org.testng.Assert;
import utils.TimeUtils;

import static com.codeborne.selenide.Selenide.$x;

public class QueryLetterAttachmentDocumentPreview implements IQueryLetterAttachmentDocumentPreview {

    private SelenideElement parent = $x(".//div[contains(@id, 'canvasapp') and contains(@class, 'forceCanvasApp')]");
    private SelenideElement textContentElement = $x(".//code");

    @Override
    public IQueryLetterAttachmentDocumentPreview verifyAttachmentTextContent(String expectedTextContent) {
        switchToAttachmentContentFrame();
        TimeUtils.tryWaitUntil(() -> !textContentElement.getText().isEmpty());
        Assert.assertEquals(textContentElement.getText(), expectedTextContent);
        return UnifiedPageFactory.getQueryLetterAttachmentDocumentPreview();
    }

    private void switchToAttachmentContentFrame() {
        Selenide.switchTo().frame(parent.$x(".//iframe[contains(@id, 'Box_Preview')]").shouldBe(Condition.exist, TimeUtils.TIMEOUT_XXL));
        Selenide.switchTo().frame($x(".//iframe[contains(@id, 'Box_Preview')]").shouldBe(Condition.exist));
    }

}
