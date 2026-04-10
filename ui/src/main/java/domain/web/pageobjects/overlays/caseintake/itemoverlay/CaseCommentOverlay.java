package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.enums.caseintake.Button;
import domain.web.pageobjects.overlays.caseintake.ICPOverlayTemplate;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import utils.EnumUtil;
import utils.SeleniumUtils;

import static com.codeborne.selenide.Selenide.$$;
import static data.enums.caseintake.Elements.TEXTAREA;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class CaseCommentOverlay implements ICaseCommentOverlay {

    private final SelenideElement parent = $$("h1").find(Condition.exactText("New Narrative and Case Comment")).closest(".modal-container");
    private final ICPOverlayTemplate commentOverlay = CaseIntakePageFactory.getIntakePageOverlay(parent);
    private SelenideElement cancelButton = parent.$$("button").find(Condition.exactText("Cancel"));
    private SelenideElement saveButton = parent.$x(".//button[@title ='" + Button.SAVE.getName() + "']");
    private SelenideElement caseNarrativeFld = parent.$x(".//label[text() = 'Case Narrative']/..//textarea");

    @Override
    public ICaseCommentOverlay verifyTextareaFieldsDisabled() {
        EnumUtil.getEnumString(CaseCommentOverlayFields.class, r -> r.getKey().equals(TEXTAREA.getName()))
                .forEach(r -> commentOverlay.verifyTextAreaFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getCaseCommentOverlay();
    }

    @Override
    public ICaseCommentOverlay verifyTextareaFieldsEnabled() {
        EnumUtil.getEnumString(CaseCommentOverlayFields.class, r -> r.getKey().equals(TEXTAREA.getName()))
                .forEach(r -> commentOverlay.verifyTextAreaFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getCaseCommentOverlay();
    }

    @Override
    public ICaseCommentOverlay fillCaseNarrativeField(String value) {
        caseNarrativeFld.setValue(value);
        return CaseIntakePageFactory.getCaseCommentOverlay();
    }

    @Override
    public IIntakeItemRecordPage cancel() {
        cancelButton.click();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public ICaseCommentOverlay verifyPopUp(boolean isDisplayed) {
        SeleniumUtils.verifyElementDisplayed(parent, isDisplayed);
        return CaseIntakePageFactory.getCaseCommentOverlay();
    }

    @Override
    public IIntakeItemRecordPage save() {
        waitForHTML();
        saveButton.execute(jsClick());
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Getter
    @AllArgsConstructor
    public enum CaseCommentOverlayFields {
        CASE_NARRATIVE(TEXTAREA.getName(), "Case Narrative"),
        NARRATIVE_SUPPLEMENT(TEXTAREA.getName(), "Narrative Supplement"),
        REPORTER_COMMENTS(TEXTAREA.getName(), "Reporter Comments"),
        REPORTER_COMMENTS_LOCAL_LANG(TEXTAREA.getName(), "Reporter Comments (local Language)"),
        REPORTER_LANGUAGE(TEXTAREA.getName(), "Reporter Language"),
        COMPANY_COMMENTS(TEXTAREA.getName(), "Company Comments"),
        ANALYST_OF_SIMILAR_EVENTS(TEXTAREA.getName(), "Analysis of Similar Events");

        public final String key;
        public final String name;
    }
}
