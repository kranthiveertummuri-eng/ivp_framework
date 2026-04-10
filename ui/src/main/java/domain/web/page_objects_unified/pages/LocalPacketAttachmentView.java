package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class LocalPacketAttachmentView implements ILocalPacketAttachmentView {

    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");
    SelenideElement addAttachment_LHS_Btn = $x("//section[contains(@class,'tabContent active')]//span[contains(text(), 'Attachments')]/ancestor::header//button[text()='Add Attachment']");
    SelenideElement addAttachment_RHS_Btn = $x("//article//button[text()='Add Attachment']");

    @Override
    public ILocalPacketAttachmentView clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getLocalPacketAttachmentView();
    }

    @Override
    public ILocalPacketAttachmentView clickRHSAddAttachmentButton() {
        addAttachment_RHS_Btn.scrollTo();
        addAttachment_RHS_Btn.shouldBe(visible);
        addAttachment_RHS_Btn.shouldBe(visible, Duration.ofSeconds(5)).click(ClickOptions.usingJavaScript());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getLocalPacketAttachmentView();
    }

    @Override
    public ILocalPacketAttachmentView clickLHSAddAttachmentButton() {
        addAttachment_LHS_Btn.scrollIntoView(true).shouldBe(visible);
        addAttachment_LHS_Btn.shouldBe(visible, Duration.ofSeconds(5)).click(ClickOptions.usingJavaScript());
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getLocalPacketAttachmentView();
    }


}
