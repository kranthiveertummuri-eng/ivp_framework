package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.CaseDetails;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.NarrativeCaseCommentsModel;
import data.sobjectfields.CSRAssessmentFields;

import java.util.Collections;
import java.util.List;

public class VerifyCaseNarrativeTranslationButtonFeature extends IntakeRecordBaseFeature implements Feature {

    private final NarrativeCaseCommentsModel caseCommentsModel;

    public VerifyCaseNarrativeTranslationButtonFeature(NarrativeCaseCommentsModel caseCommentsModel) {
        this.caseCommentsModel = caseCommentsModel;
    }

    private final List<String> multilingualFields = List.of(
            CSRAssessmentFields.NARRATIVE_SUPPLEMENT_EN.getLabel(),
            CSRAssessmentFields.NARRATIVE_TEXT_EN.getLabel(),
            CSRAssessmentFields.SENDER_COMMENTS_EN.getLabel(),
            CSRAssessmentFields.REPORTER_COMMENTS_EN.getLabel(),
            CSRAssessmentFields.COMPANY_COMMENTS_EN.getLabel(),
            CSRAssessmentFields.ANALYSIS_OF_SIMILAR_EVENTS_EN.getLabel()
    );

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        new CaseDetails().clickNewNarrative()
                .enterCaseNarrativeJa(caseCommentsModel.getCaseNarrative())
                .enterNarrativeSupplementJa(caseCommentsModel.getNarrativeSupplement())
                .enterReporterCommentsJa(caseCommentsModel.getReporterComment())
                .enterCompanyCommentsJa(caseCommentsModel.getCompanyComments())
                .enterAnalysisOfSimilarEventJa(caseCommentsModel.getAnalysisOfSimilarEvents())
                .enterSenderCommentsJa(caseCommentsModel.getSenderComment())
                .clickSave();
        new CaseDetails()
                .clickOnNarrativeInGrid(caseCommentsModel.getCaseNarrative())
                .verifyTranslationButtonIsVisible(false)
                .clickOnTranslationButton()
                .verifyTranslationButtonIsVisible(true)
                .verifyTranslatedFields(multilingualFields)
                .clickOnTranslationButton()
                .verifyTranslatedFields(Collections.emptyList());
        UnifiedPageFactory.getNarrativeCaseCommentsFullView()
                .verifyCaseNarrativeTextJa(caseCommentsModel.getCaseNarrative())
                .verifyNarrativeSupplementTextJa(caseCommentsModel.getNarrativeSupplement())
                .verifyReporterCommentsTextJa(caseCommentsModel.getReporterComment())
                .verifyCompanyCommentsTextJa(caseCommentsModel.getCompanyComments())
                .verifyAnalysisOfSimilarEventsTextJa(caseCommentsModel.getAnalysisOfSimilarEvents())
                .verifySenderCommentsTextJa(caseCommentsModel.getSenderComment());
    }
}
