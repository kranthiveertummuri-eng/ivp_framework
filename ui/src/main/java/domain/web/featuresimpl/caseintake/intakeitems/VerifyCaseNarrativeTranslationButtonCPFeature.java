package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.NarrativeCaseCommentsModel;
import data.sobjectfields.CSRAssessmentFields;

import java.util.List;

public class VerifyCaseNarrativeTranslationButtonCPFeature extends IntakeRecordBaseFeature implements Feature {

    private final NarrativeCaseCommentsModel caseCommentsModel;


    public VerifyCaseNarrativeTranslationButtonCPFeature(NarrativeCaseCommentsModel caseCommentsModel) {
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
        CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .getNarrativeCommentsComponent()
                .openRelatedRecord();
        UnifiedPageFactory.getNarrativeCaseCommentsFullView()
                .clickOnEditButton()
                .enterCaseNarrativeJa(caseCommentsModel.getCaseNarrative())
                .enterNarrativeSupplementJa(caseCommentsModel.getNarrativeSupplement())
                .enterReporterCommentsJa(caseCommentsModel.getReporterComment())
                .enterCompanyCommentsJa(caseCommentsModel.getCompanyComments())
                .enterAnalysisOfSimilarEventJa(caseCommentsModel.getAnalysisOfSimilarEvents())
                .enterSenderCommentsJa(caseCommentsModel.getSenderComment())
                .clickSave();

        UnifiedPageFactory.getNarrativeCaseCommentsFullView().verifyTranslationButtonIsVisible(false)
                .clickOnTranslationButton()
                .verifyTranslationButtonIsVisible(true)
                .verifyTranslatedFields(multilingualFields)
                .clickOnTranslationButton();
    }
}
