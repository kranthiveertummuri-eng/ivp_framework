package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.JavaScriptFunction;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.CANCEL;
import static data.enums.caseintake.Button.SAVE;

public class AffiliateCompleteOverlay extends AbstractOverlay implements IAffiliateCompleteOverlay {

    private final SelenideElement parent = $x("//section[@role='dialog']"),
            saveButton = parent.$$x(".//button").findBy((attribute("title", SAVE.getName()))),
            cancelButton = parent.$$x(".//button").findBy((attribute("title", CANCEL.getName()))),
            overlayMessage = parent.$x(".//h1");


    @Override
    public IAffiliateCompleteOverlay verifyPopupDisplayed() {
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedAffiliateCompletenOverlay();
    }

    @Override
    public IAffiliateCompleteOverlay verifyMessage(String message) {
        overlayMessage.shouldHave(text(message));
        return CaseIntakePageFactory.getWrappedAffiliateCompletenOverlay();
    }

    @Override
    public IAffiliateCompleteOverlay verifySaveButtonDisplayed() {
        saveButton.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedAffiliateCompletenOverlay();
    }

    @Override
    public IAffiliateCompleteOverlay verifyCancelButtonDisplayed() {
        cancelButton.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedAffiliateCompletenOverlay();
    }

    @Override
    public IInboxItemRecordPage save() {
        saveButton.shouldBe(enabled).execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public IInboxItemRecordPage close() {
        cancelButton.shouldBe(enabled).click();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

}
