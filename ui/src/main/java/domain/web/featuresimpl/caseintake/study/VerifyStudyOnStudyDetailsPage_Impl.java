package domain.web.featuresimpl.caseintake.study;

import data.models.caseintake.StudyComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsFeature;

import java.util.List;


public class VerifyStudyOnStudyDetailsPage_Impl implements Feature {

    private final StudyComponentModel studyComponentModel;

    public VerifyStudyOnStudyDetailsPage_Impl(StudyComponentModel studyComponentModel) {
        this.studyComponentModel = studyComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

    }
}
