package domain.web.page_objects_unified.pages;

import domain.web.page_objects_unified.overlays.ICPCaseNarrativeOverlay;

import java.util.List;

public interface INarrativeCaseCommentsFullViewEdit {
    INarrativeCaseCommentsFullViewEdit enterCaseNarrativeEn(String caseNarrative);

    INarrativeCaseCommentsFullViewEdit enterNarrativeSupplementEn(String narrativeSupplement);

    INarrativeCaseCommentsFullViewEdit enterReporterCommentsEn(String reporterComments);

    INarrativeCaseCommentsFullViewEdit enterSenderCommentsEn(String senderComments);

    INarrativeCaseCommentsFullViewEdit enterCompanyCommentsEn(String companyComments);

    INarrativeCaseCommentsFullViewEdit enterAnalysisOfSimilarEventEn(String similarEvents);

    INarrativeCaseCommentsFullViewEdit enterCaseNarrativeJa(String caseNarrative);

    INarrativeCaseCommentsFullViewEdit enterNarrativeSupplementJa(String narrativeSupplement);

    INarrativeCaseCommentsFullViewEdit enterReporterCommentsJa(String reporterComments);

    INarrativeCaseCommentsFullViewEdit enterSenderCommentsJa(String senderComments);

    INarrativeCaseCommentsFullViewEdit enterCompanyCommentsJa(String companyComments);

    INarrativeCaseCommentsFullViewEdit enterAnalysisOfSimilarEventJa(String similarEvents);

    ICPCaseNarrativeOverlay clickGenerateNarrativeButton();

    ICPCaseNarrativeOverlay clickReplaceButton();

    ICPCaseNarrativeOverlay clickAppendButton();

    INarrativeCaseCommentsFullViewEdit verifyCaseNarrativeTextareaValue(String caseNarrative);

    INarrativeCaseCommentsFullViewEdit verifyPhrasePresenceInCaseNarrativeTextarea(String caseNarrative, boolean shouldBePresent);

    INarrativeCaseCommentsFullViewEdit verifyPhrasePresenceInCaseNarrativeTextarea(String caseNarrative);

    INarrativeCaseCommentsFullViewEdit verifyCaseNarrativeTextareaValueEndsWith(String caseNarrativeEnds);

    ICaseDetails clickSave();

    ICaseDetails clickOnCloseThisWindowButton();

    INarrativeCaseCommentsFullViewEdit verifyCaseNarrativeExactValue(String caseNarrative);

    INarrativeCaseCommentsFullViewEdit verifyTranslationButtonIsVisible(boolean isOn);

    INarrativeCaseCommentsFullViewEdit clickOnTranslationButton();

    INarrativeCaseCommentsFullViewEdit verifyTranslatedFields(List<String> fields);

    INarrativeCaseCommentsFullViewEdit clickYesButtonOnOverwriteConfirmationDialog();

    INarrativeCaseCommentsFullViewEdit verifyMessageOfOverwriteConfirmationDialog(String expectedMessage);
}
