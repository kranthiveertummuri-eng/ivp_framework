package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.INarrativeCaseCommentsFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.NarrativeCaseCommentsModel;

import java.util.Objects;

public class VerifyNarrativeAllFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private final NarrativeCaseCommentsModel model;

    public VerifyNarrativeAllFieldsFeature(NarrativeCaseCommentsModel model) {
        this.model = model;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .getNarrativeCommentsComponent()
                .openRelatedRecord();
        INarrativeCaseCommentsFullView iNarrativeCaseCommentsFullView = UnifiedPageFactory.getNarrativeCaseCommentsFullView();
        if (Objects.nonNull(model.getCaseNarrative()))
            iNarrativeCaseCommentsFullView.verifyCaseNarrativeTextEn(model.getCaseNarrative());
        if (Objects.nonNull(model.getReporterComment()))
            iNarrativeCaseCommentsFullView.verifyReporterCommentsTextEn(model.getReporterComment());
        if (Objects.nonNull(model.getSenderComment()))
            iNarrativeCaseCommentsFullView.verifySenderCommentsTextEn(model.getSenderComment());
        if (Objects.nonNull(model.getCompanyDiagnosis()))
            iNarrativeCaseCommentsFullView.verifyCompanyDiagnosisText(model.getCompanyDiagnosis());
        if (Objects.nonNull(model.getCompanyComments()))
            iNarrativeCaseCommentsFullView.verifyCompanyCommentsTextEn(model.getCompanyComments());
        if (Objects.nonNull(model.getNarrativeSupplement()))
            iNarrativeCaseCommentsFullView.verifyNarrativeSupplementTextEn(model.getNarrativeSupplement());
    }
}
