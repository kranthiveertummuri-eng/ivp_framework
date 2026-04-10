package domain.web.page_objects_unified.pages;


import data.models.caseprocessing.LocalNarrativeAndCaseCommentsComponentModel;

public interface ILocalPacketNarrativeCommentsView {

    ILocalPacketNarrativeCommentsView clickOnEditButtonFullView();

    ILocalPacketNarrativeCommentsView verifyCaseNarrative(String value);

    ILocalPacketNarrativeCommentsView verifyCaseNarrativeReportingLanguage(String value);

    ILocalPacketNarrativeCommentsView verifyNarrativeSupplement(String value);

    ILocalPacketNarrativeCommentsView verifyReporterComments(String value);

    ILocalPacketNarrativeCommentsView verifyReporterCommentsLanguage(String value);

    ILocalPacketNarrativeCommentsView verifyLocalCommentsLanguage(String value);

    ILocalPacketNarrativeCommentsView verifyAllFields(LocalNarrativeAndCaseCommentsComponentModel narrativeModel);
}
