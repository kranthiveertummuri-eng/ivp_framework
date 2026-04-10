package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IStudyOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.StudyComponentModel;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class FillStudyComponentFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final StudyComponentModel studyComponentModel;
    private IIntakeItemRecordPage page;
    private IStudyOverlay study;

    public FillStudyComponentFeature(InboxComponentModel model, StudyComponentModel studyComponentModel) {
        this.model = model;
        this.studyComponentModel = studyComponentModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        study = page.getStudyComponent().openStudyOverlay();
        fillStudyComponent();
        study.save();
        waitForHTML();
    }

    private void fillStudyComponent() {
        if (Objects.nonNull(studyComponentModel.getProtocolId()))
            study.fillProtocolId(studyComponentModel.getProtocolId());
        if (Objects.nonNull(studyComponentModel.getStudyType()))
            study.fillStudyType(studyComponentModel.getStudyType());
        if (Objects.nonNull(studyComponentModel.getStudyName()))
            study.fillStudyDescription(studyComponentModel.getStudyName());
        if (Objects.nonNull(studyComponentModel.getProjectId()))
            study.fillProjectId(studyComponentModel.getProjectId());
        if (Objects.nonNull(studyComponentModel.getStudySite()))
            study.fillStudySite(studyComponentModel.getStudySite());
        if (Objects.nonNull(studyComponentModel.getPhase()))
            study.fillStudyPhase(studyComponentModel.getPhase());
        if (Objects.nonNull(studyComponentModel.getStudyTitle()))
            study.fillStudyTitle(studyComponentModel.getStudyTitle());
    }
}