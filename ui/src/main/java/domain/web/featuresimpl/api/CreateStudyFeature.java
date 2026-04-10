package domain.web.featuresimpl.api;

import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.StudyComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;

public class CreateStudyFeature implements Feature {
    private final String caseId;
    private final StudyComponentModel caseModel;

    public CreateStudyFeature(String caseId, StudyComponentModel caseModel) {
        this.caseId = caseId;
        this.caseModel = caseModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        APIPageFactory.getAPIInsert().createStudyForCase(caseId, caseModel);
    }
}
