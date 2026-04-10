package domain.web.page_objects_unified.pages;

import java.util.List;

public interface INarrativeCaseCommentsFullView {
    INarrativeCaseCommentsFullView verifyCompanyDiagnosisText(String CDtext);

    INarrativeCaseCommentsFullView verifyNarrativeSupplementTextEn(String NStext);

    INarrativeCaseCommentsFullView verifyReporterCommentsTextEn(String RCtext);

    INarrativeCaseCommentsFullView verifyCompanyCommentsTextEn(String CCtext);

    INarrativeCaseCommentsFullView verifyCaseNarrativeTextEn(String text);

    INarrativeCaseCommentsFullView verifySenderCommentsTextEn(String text);

    INarrativeCaseCommentsFullView verifyAnalysisOfSimilarEventsTextEn(String ASEtext);


    INarrativeCaseCommentsFullView verifyNarrativeSupplementTextJa(String NStext);

    INarrativeCaseCommentsFullView verifyReporterCommentsTextJa(String RCtext);

    INarrativeCaseCommentsFullView verifyCompanyCommentsTextJa(String CCtext);

    INarrativeCaseCommentsFullView verifyCaseNarrativeTextJa(String text);

    INarrativeCaseCommentsFullView verifySenderCommentsTextJa(String text);

    INarrativeCaseCommentsFullView verifyAnalysisOfSimilarEventsTextJa(String ASEtext);

    ICompanyDiagnosisFullViewEdit clickNewCompanyDiagnosis();

    INarrativeCaseCommentsFullView verifyCaseNarrativeExactValue(String caseNarrative);

    INarrativeCaseCommentsFullView verifyTranslationButtonIsVisible(boolean isOn);

    INarrativeCaseCommentsFullView clickOnTranslationButton();

    INarrativeCaseCommentsFullViewEdit clickOnEditButton();

    INarrativeCaseCommentsFullView verifyTranslatedFields(List<String> fields);
}
