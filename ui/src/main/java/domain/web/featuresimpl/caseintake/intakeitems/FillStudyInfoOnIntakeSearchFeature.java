package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IIntakeSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.StudyComponentModel;

public class FillStudyInfoOnIntakeSearchFeature extends IntakeRecordBaseFeature implements Feature {

    private final StudyComponentModel studyModel;
    private final IIntakeSearchPage intakeSearchPage = UnifiedPageFactory.getIntakeSearchPage();

    public FillStudyInfoOnIntakeSearchFeature(StudyComponentModel studyModel) {
        this.studyModel = studyModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (null != studyModel.getProtocolId()) {
            intakeSearchPage.fillStudyProtocolID(studyModel.getProtocolId());
        }
    }
}