package domain.web.featuresimpl.caseintake.intermediaryReporters;

import data.models.caseintake.IntermediaryReporterComponentModel;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.IIntermediaryReportersFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class VerifyIntermediaryReporterFieldsFeature extends IntakeRecordBaseFeature implements Feature {

    private final IntermediaryReporterComponentModel intermediaryReporterComponentModel;

    public VerifyIntermediaryReporterFieldsFeature(IntermediaryReporterComponentModel intermediaryReporterComponentModel) {
        this.intermediaryReporterComponentModel = intermediaryReporterComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseProcessingComponents()
                .clickOnRecordButtonUnderSectionWithValuesInTwoColumns(Section.INTERMEDIARY_REPORTERS.getValue(), UiSheetLabelsFromSnowflake_D_L.INTERMEDIARY_REPORTER_PARTY__INTERMEDIARY_REPORTER__INTERMEDIARY_REPORTER_INFORMATION.getLocalizedLabel(), intermediaryReporterComponentModel.getIntermediaryReporterParty(), UiSheetLabelsFromSnowflake_A_C.CASE_VERSION__INTERMEDIARY_REPORTER__INTERMEDIARY_REPORTER_INFORMATION.getLocalizedLabel(), intermediaryReporterComponentModel.getCaseVersion());
        IIntermediaryReportersFullView intermediaryReportersFullView = UnifiedPageFactory.getIntermediaryReportersFullView();
        if (Objects.nonNull(intermediaryReporterComponentModel.getTitle()))
            intermediaryReportersFullView.verifyTitle(intermediaryReporterComponentModel.getTitle());
        closeActiveSubtabForCP();
    }
}