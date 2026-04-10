package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.caseintake.ICPOverlayTemplate;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import utils.EnumUtil;
import utils.JavaScriptFunction;
import utils.SeleniumUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.not;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.*;
import static data.enums.caseintake.Elements.INPUT;
import static data.enums.caseintake.Elements.TEXTAREA;
import static java.time.Duration.ofSeconds;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class StudyOverlay implements IStudyOverlay {

    private final SelenideElement parent = $$("h1").find(Condition.ownText("Study")).closest(".modal-container"),
            cancelButton = parent.$$("button").find(Condition.exactText(CANCEL.getName())),
            saveButton = $x(".//button[@title = '" + SAVE.getName() + "']"),
            studyBrowserButton = $$("button").find(Condition.attribute("title", "Study Browser")),
            protocolIdInput = $x("//label[contains(text(),'Protocol ID')]").parent().$x(".//input"),
            studyTypeInput = $x("//label[text()='Study Type']").parent().$x(".//input"),
            studyDescriptionTextArea = $x("//label[text()='Study Description']").parent().$x(".//textarea"),
            projectIdInput = $x("//label[text()='Project ID']").parent().$x(".//input"),
            studySiteInput = $x("//label[text()='Study Site']").parent().$x(".//input"),
            studyPhaseInput = $x("//label[text()='Study Phase']").parent().$x(".//input"),
            studyTitleTextArea = $x("//label[text()='Study Title']").parent().$x(".//textarea"),
            addProductButton = parent.$x(".//span[text() = 'Study Product(s)']/../../..//button[text() = 'Add']"),
            deleteProductButton = parent.$x(".//button[@name = 'delete']");

    private final ICPOverlayTemplate studyOverlay = CaseIntakePageFactory.getIntakePageOverlay(parent);


    @Override
    public IStudyOverlay verifyInputFieldsDisabled() {
        EnumUtil.getEnumString(StudyOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> studyOverlay.verifyInputFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getStudyOverlay();
    }

    @Override
    public IStudyBrowserOverlay openStudyBrowser() {
        studyBrowserButton.execute(JavaScriptFunction.jsClick());
        waitForHTML();
        waitForSpinnerToDisappear(60000);
        return CaseIntakePageFactory.getStudyBrowserOverlay();
    }

    @Override
    public IStudyBrowserOverlay addStudyProduct() {
        waitForHTML();
        addProductButton.shouldBe(visible, ofSeconds(45)).execute(jsClick());
        return CaseIntakePageFactory.getStudyBrowserOverlay();
    }

    @Override
    public IStudyOverlay verifyInputFieldsEnabled() {
        EnumUtil.getEnumString(StudyOverlayFields.class, r -> r.getKey().equals(INPUT.getName()))
                .forEach(r -> studyOverlay.verifyInputFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyTextareaFieldsDisabled() {
        EnumUtil.getEnumString(StudyOverlayFields.class, r -> r.getKey().equals(TEXTAREA.getName()))
                .forEach(r -> studyOverlay.verifyTextAreaFieldDisabled(r.getName()));
        return CaseIntakePageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay verifyTextareaFieldsEnabled() {
        EnumUtil.getEnumString(StudyOverlayFields.class, r -> r.getKey().equals(TEXTAREA.getName()))
                .forEach(r -> studyOverlay.verifyTextAreaFieldEnabled(r.getName()));
        return CaseIntakePageFactory.getStudyOverlay();
    }

    @Override
    public IIntakeItemRecordPage cancel() {
        cancelButton.execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage save() {
        saveButton.execute(JavaScriptFunction.jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IStudyOverlay fillProtocolId(String protocolId) {
        protocolIdInput.sendKeys(protocolId);
        waitForHTML();
        return CaseIntakePageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay fillStudyType(String studyType) {
        studyTypeInput.sendKeys(studyType);
        return CaseIntakePageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay fillStudyDescription(String studyDescription) {
        studyDescriptionTextArea.sendKeys(studyDescription);
        return CaseIntakePageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay fillProjectId(String projectId) {
        projectIdInput.sendKeys(projectId);
        return CaseIntakePageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay fillStudySite(String studySite) {
        studySiteInput.sendKeys(studySite);
        return CaseIntakePageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay fillStudyPhase(String studyPhase) {
        studyPhaseInput.sendKeys(studyPhase);
        return CaseIntakePageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay fillStudyTitle(String studyTitle) {
        studyTitleTextArea.sendKeys(studyTitle);
        return CaseIntakePageFactory.getStudyOverlay();
    }

    @Override
    public IStudyOverlay deleteProduct() {
        deleteProductButton.execute(jsClick());
        return CaseIntakePageFactory.getStudyOverlay();
    }

    @Getter
    @AllArgsConstructor
    public enum StudyOverlayFields {
        PROTOCOL_ID(INPUT.getName(), "Protocol ID"),
        STUDY_TYPE(INPUT.getName(), "Study Type"),
        PROJECT_ID(INPUT.getName(), "Project ID"),
        STUDY_PHASE(INPUT.getName(), "Study Phase"),
        STUDY_SITE(INPUT.getName(), "Study Site"),
        STUDY_GROUP(INPUT.getName(), "Study Group"),
        BLINDING_STATUS(INPUT.getName(), "Blinding Status"),
        STUDY_TITLE(TEXTAREA.getName(), "Study Title"),
        STUDY_NAME(TEXTAREA.getName(), "Study Name");

        public final String key;
        public final String name;
    }

}
