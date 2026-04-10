package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.StudyComponentModel;

public class FillStudyInfoOnDuplicateSearchFeature implements Feature {

    private final StudyComponentModel studyModel;
    private final IDuplicateSearchPage duplicateSearchPage = UnifiedPageFactory.getDuplicateSearchPage();

    public FillStudyInfoOnDuplicateSearchFeature(StudyComponentModel studyModel) {
        this.studyModel = studyModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (null != studyModel.getProtocolId()) {
            duplicateSearchPage.fillStudyProtocolID(studyModel.getProtocolId());
        }
    }
}