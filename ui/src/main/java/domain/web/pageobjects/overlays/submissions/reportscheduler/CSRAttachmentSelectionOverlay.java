package domain.web.pageobjects.overlays.submissions.reportscheduler;

import com.codeborne.selenide.*;
import domain.web.pageobjects.overlays.submissions.reportsubmission.IEmailSubmissionOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import utils.JavaScriptFunction;
import utils.WaitUtils;

import java.util.List;

import static com.codeborne.selenide.Selenide.$$x;

public class CSRAttachmentSelectionOverlay implements ICSRAttachmentSelectionOverlay {
    private final SelenideElement parent = $$x("//span[contains(text(), 'ICSR Attachments Selection')]").find(Condition.visible).ancestor("section");
    private final SelenideElement confirmBtn = parent.$x(".//button[contains(text(), 'Confirm')]");
    private final ElementsCollection fileNames = parent.$$x(".//th[@data-label='File Name']");
    private ElementsCollection xx = $$x("");

    @Override
    public ICSRAttachmentSelectionOverlay selectCheckboxDisplayedForDocuments(List<String> documentsName) {
        documentsName.forEach(documentName -> fileNames.find(Condition.text(documentName))
                .parent()
                .$x(".//td[contains(@data-col-key-value, 'SELECTABLE_CHECKBOX')]//input")
                .shouldBe(Condition.exist).click(ClickOptions.usingJavaScript()));

        return SubmissionsPageFactory.getICSRAttachmentSelectionOverlay();
    }

    @Override
    public IEmailSubmissionOverlay verifyDocumentsNames(List<String> documentsName) {
        fileNames.shouldHave(CollectionCondition.exactTexts(documentsName));
        return SubmissionsPageFactory.getEmailSubmissionOverlay();
    }

    @Override
    public void clickSendButton() {
        WaitUtils.waitForSpinnerToDisappear();
        confirmBtn.shouldBe(Condition.interactable).click();
    }
}
