package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import utils.JavaScriptFunction;

import static com.codeborne.selenide.Condition.not;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static data.enums.caseintake.Button.SAVE;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.waitUntil;

public class NarrativeCaseOverlay implements INarrativeOverlay {
    private final SelenideElement parent = $$("h2").find(Condition.ownText("Narrative and Case Comment")).closest(".slds-modal__container"),
            saveButton = parent.$$("button").find(Condition.exactText(SAVE.getName()));


    @Override
    public IIntakeItemRecordPage save() {
        saveButton.execute(jsClick());
        waitUntil(saveButton, not(visible));
        JavaScriptFunction.waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }
}
