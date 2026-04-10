package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.OverlaysComponent;
import data.sobjectfields.CSRAssessmentFields;
import domain.web.page_objects_unified.overlays.ICPCaseNarrativeOverlay;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TimeUtils;
import data.constans.UIStrings;
import utils.WaitUtils;

import java.util.List;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class NarrativeCaseCommentsFullViewEdit implements INarrativeCaseCommentsFullViewEdit {
    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");
    private final SelenideElement caseNarrativeTextBox = $x("//textarea[contains(@name,'Narrative_Text_EN__c') or contains(@name,'Narrative_Text_JA__c')]");
    private final SelenideElement narrativeSupplementTextBox = $x("//textarea[contains(@name,'Narrative_Supplement_EN__c')]");
    private final SelenideElement reporterCommentsTextBox = $x("//textarea[contains(@name,'Reporter_Comment_EN__c')]");
    private final SelenideElement senderCommentsTextBox = $x("//textarea[contains(@name,'License_Partner_Comment_EN__c')]");
    private final SelenideElement companyCommentsTextBox = $x("//textarea[contains(@name,'Company_Comment_EN__c')]");
    private final SelenideElement analysisOfSimilarEventsTextBox = $x("//textarea[contains(@name,'Evaluation_Comment_EN__c')]");
    private final SelenideElement parentForNewEditNarrativeDialog = $x("//div[@role='dialog'][.//p[contains(@id, '__CSR_Assessment__')]]");
    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parentForNewEditNarrativeDialog);
    private OverlaysComponent overlaysComponent = new OverlaysComponent($x("//div[@role='dialog'][.//*[text()=('" + UIStrings.DO_YOU_WANT_TO_OVERWRITE_NARRATIVE + "')]]"));

    private By inputLocator(String filedName) {
        return By.xpath("//textarea[contains(@name,'" + filedName + "')]");
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit enterCaseNarrativeEn(String caseNarrative) {
        Selenide.$(inputLocator(CSRAssessmentFields.NARRATIVE_TEXT_EN.getName())).shouldBe(visible).setValue(caseNarrative);
        JavaScriptFunction.waitForPageLoadNew();
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit enterNarrativeSupplementEn(String narrativeSupplement) {
        Selenide.$(inputLocator(CSRAssessmentFields.NARRATIVE_SUPPLEMENT_EN.getName())).shouldBe(visible).setValue(narrativeSupplement);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit enterReporterCommentsEn(String reporterComments) {
        Selenide.$(inputLocator(CSRAssessmentFields.REPORTER_COMMENTS_EN.getName())).shouldBe(visible).setValue(reporterComments);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit enterSenderCommentsEn(String senderComments) {
        Selenide.$(inputLocator(CSRAssessmentFields.SENDER_COMMENTS_EN.getName())).shouldBe(visible).setValue(senderComments);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit enterCompanyCommentsEn(String companyComments) {
        Selenide.$(inputLocator(CSRAssessmentFields.COMPANY_COMMENTS_EN.getName())).shouldBe(visible).setValue(companyComments);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit enterAnalysisOfSimilarEventEn(String similarEvents) {
        Selenide.$(inputLocator(CSRAssessmentFields.ANALYSIS_OF_SIMILAR_EVENTS_EN.getName())).shouldBe(visible).setValue(similarEvents);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit enterCaseNarrativeJa(String caseNarrative) {
        Selenide.$(inputLocator(CSRAssessmentFields.NARRATIVE_TEXT_JA.getName())).shouldBe(visible).setValue(caseNarrative);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit enterNarrativeSupplementJa(String narrativeSupplement) {
        Selenide.$(inputLocator(CSRAssessmentFields.NARRATIVE_SUPPLEMENT_JA.getName())).shouldBe(visible).setValue(narrativeSupplement);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit enterReporterCommentsJa(String reporterComments) {
        Selenide.$(inputLocator(CSRAssessmentFields.REPORTER_COMMENTS_JA.getName())).shouldBe(visible).setValue(reporterComments);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit enterSenderCommentsJa(String senderComments) {
        Selenide.$(inputLocator(CSRAssessmentFields.SENDER_COMMENTS_JA.getName())).shouldBe(visible).setValue(senderComments);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit enterCompanyCommentsJa(String companyComments) {
        Selenide.$(inputLocator(CSRAssessmentFields.COMPANY_COMMENTS_JA.getName())).shouldBe(visible).setValue(companyComments);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit enterAnalysisOfSimilarEventJa(String similarEvents) {
        Selenide.$(inputLocator(CSRAssessmentFields.ANALYSIS_OF_SIMILAR_EVENTS_JA.getName())).shouldBe(visible).setValue(similarEvents);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public ICPCaseNarrativeOverlay clickGenerateNarrativeButton() {
        fullViewEditComponent.clickButton(UIStrings.GENERATE_NARRATIVE);
        return UnifiedPageFactory.getCaseNarrativeOverlay();
    }

    @Override
    public ICPCaseNarrativeOverlay clickReplaceButton() {
        fullViewEditComponent.clickButton(UIStrings.REPLACE);
        return UnifiedPageFactory.getCaseNarrativeOverlay();
    }

    @Override
    public ICPCaseNarrativeOverlay clickAppendButton() {
        fullViewEditComponent.clickButton(UIStrings.APPEND);
        return UnifiedPageFactory.getCaseNarrativeOverlay();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit verifyCaseNarrativeTextareaValue(String caseNarrative) {
        JavaScriptFunction.increaseFieldHeightToLargeSize(caseNarrativeTextBox);
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.getFieldTextAreaText(CSRAssessmentFields.NARRATIVE_TEXT_EN.getLabel()).contains(caseNarrative));
        Assert.assertTrue(fullViewEditComponent.getFieldTextAreaText(CSRAssessmentFields.NARRATIVE_TEXT_EN.getLabel()).contains(caseNarrative), "Case Narrative does not contain " + caseNarrative);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit verifyPhrasePresenceInCaseNarrativeTextarea(String caseNarrative, boolean shouldBePresent) {
        JavaScriptFunction.increaseFieldHeightToLargeSize(caseNarrativeTextBox);
        Assert.assertEquals(fullViewEditComponent.getFieldTextAreaText(CSRAssessmentFields.NARRATIVE_TEXT_EN.getLabel()).contains(caseNarrative), shouldBePresent);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit verifyPhrasePresenceInCaseNarrativeTextarea(String caseNarrative) {
        verifyPhrasePresenceInCaseNarrativeTextarea(caseNarrative, true);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit verifyCaseNarrativeTextareaValueEndsWith(String caseNarrativeEnds) {
        Assert.assertTrue(fullViewEditComponent.getFieldTextAreaText(CSRAssessmentFields.NARRATIVE_TEXT_EN.getLabel())
                .endsWith(caseNarrativeEnds));
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public ICaseDetails clickSave() {
        JavaScriptFunction.waitForPageLoadNew();
        fullViewEditComponent.clickButton(UIStrings.SAVE);
        WaitUtils.waitForSpinnerToDisappear();
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public ICaseDetails clickOnCloseThisWindowButton() {
        fullViewEditComponent.clickOnCloseThisWindowButton();
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit verifyCaseNarrativeExactValue(String caseNarrative) {
        JavaScriptFunction.increaseFieldHeightToLargeSize(caseNarrativeTextBox);
        TimeUtils.tryWaitUntil(() -> caseNarrative.equals(fullViewEditComponent.getFieldTextAreaText(CSRAssessmentFields.NARRATIVE_TEXT_EN.getLabel())));
        Assert.assertEquals(fullViewEditComponent.getFieldTextAreaText(CSRAssessmentFields.NARRATIVE_TEXT_EN.getLabel()), caseNarrative);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }
    @Override
    public INarrativeCaseCommentsFullViewEdit clickYesButtonOnOverwriteConfirmationDialog() {
        overlaysComponent.clickButton(UIStrings.YES);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit verifyTranslationButtonIsVisible(boolean isOn) {
        Assert.assertEquals(fullViewEditComponent.isTranslationButtonOn(), isOn);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit clickOnTranslationButton() {
        fullViewEditComponent.clickOnTranslationButton();
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit verifyTranslatedFields(List<String> fields) {
        List<String> multilingualFields = fullViewEditComponent.getMultilingualFields();
        Assert.assertEquals(multilingualFields, fields);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }
    @Override
    public INarrativeCaseCommentsFullViewEdit verifyMessageOfOverwriteConfirmationDialog(String expectedMessage) {
        Assert.assertEquals(new OverlaysComponent($x("//div[@role='dialog'][.//*[text()=('" + UIStrings.DO_YOU_WANT_TO_OVERWRITE_NARRATIVE + "')]]")).getDialogMessage(), expectedMessage);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

}
