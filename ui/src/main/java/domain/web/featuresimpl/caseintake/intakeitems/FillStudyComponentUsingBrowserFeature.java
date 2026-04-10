package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IStudyOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.StudyComponentModel;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class FillStudyComponentUsingBrowserFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final StudyComponentModel studyComponentModel;
    private IIntakeItemRecordPage page;
    private IStudyOverlay study;
    private int studyNumber;

    public FillStudyComponentUsingBrowserFeature(InboxComponentModel model, StudyComponentModel studyComponentModel, int studyNumber) {
        this.model = model;
        this.studyComponentModel = studyComponentModel;
        this.studyNumber = studyNumber;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        study = page.getStudyComponent().openStudyOverlay();
        fillStudyComponent();
        study.openStudyBrowser()
                .clickSearchBtn()
                .selectRecordByIndex(studyNumber)
                .addStudyProduct();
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