package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.NarrativeCaseCommentsModel;
import data.sobjectfields.CSRAssessmentFields;

import java.util.Collections;
import java.util.List;

public class VerifyCaseNarrativeEditTranslationButtonFeature extends IntakeRecordBaseFeature implements Feature {

    private final NarrativeCaseCommentsModel caseCommentsModel;

    public VerifyCaseNarrativeEditTranslationButtonFeature(NarrativeCaseCommentsModel caseCommentsModel) {
        this.caseCommentsModel = caseCommentsModel;
    }

    private final List<String> multilingualFields = List.of(
            CSRAssessmentFields.NARRATIVE_TEXT_EN.getLabel(),
            CSRAssessmentFields.NARRATIVE_SUPPLEMENT_EN.getLabel(),
            CSRAssessmentFields.REPORTER_COMMENTS_EN.getLabel(),
            CSRAssessmentFields.SENDER_COMMENTS_EN.getLabel(),
            CSRAssessmentFields.COMPANY_COMMENTS_EN.getLabel(),
            CSRAssessmentFields.ANALYSIS_OF_SIMILAR_EVENTS_EN.getLabel()
    );

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getNarrativeCaseCommentsFullView()
                .clickOnEditButton()
                .verifyTranslationButtonIsVisible(false)
                .verifyTranslatedFields(Collections.emptyList())
                .clickOnTranslationButton()
                .verifyTranslationButtonIsVisible(true)
                .verifyTranslatedFields(multilingualFields)
                .enterCaseNarrativeEn(caseCommentsModel.getCaseNarrative())
                .enterNarrativeSupplementEn(caseCommentsModel.getNarrativeSupplement())
                .enterReporterCommentsEn(caseCommentsModel.getReporterComment())
                .enterCompanyCommentsEn(caseCommentsModel.getCompanyComments())
                .enterAnalysisOfSimilarEventEn(caseCommentsModel.getAnalysisOfSimilarEvents())
                .enterSenderCommentsEn(caseCommentsModel.getSenderComment())
                .clickSave();

        UnifiedPageFactory.getNarrativeCaseCommentsFullView()
                .verifyCaseNarrativeTextEn(caseCommentsModel.getCaseNarrative())
                .verifyNarrativeSupplementTextEn(caseCommentsModel.getNarrativeSupplement())
                .verifyReporterCommentsTextEn(caseCommentsModel.getReporterComment())
                .verifyCompanyCommentsTextEn(caseCommentsModel.getCompanyComments())
                .verifyAnalysisOfSimilarEventsTextEn(caseCommentsModel.getAnalysisOfSimilarEvents())
                .verifySenderCommentsTextEn(caseCommentsModel.getSenderComment());
    }
}
