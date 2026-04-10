package domain.web.page_objects_unified.overlays;

import domain.web.page_objects_unified.pages.INarrativeCaseCommentsFullViewEdit;

public interface ICPCaseNarrativeOverlay {

    ICPCaseNarrativeOverlay caseNarrative(String value);
    ICPCaseNarrativeOverlay caseNarrative_LocalLanguage(String value);
    ICPCaseNarrativeOverlay narrativeSupplement(String value);
    ICPCaseNarrativeOverlay reporterComments(String value);
    ICPCaseNarrativeOverlay reporterComments_Local_Language(String value);
    ICPCaseNarrativeOverlay localComments_Local_Language(String value);
    ICPCaseNarrativeOverlay selectTemplates(String template);
    INarrativeCaseCommentsFullViewEdit clickSelect();
}
