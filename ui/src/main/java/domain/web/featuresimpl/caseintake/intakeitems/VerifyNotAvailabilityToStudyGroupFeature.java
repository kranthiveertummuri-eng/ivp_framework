package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IStudyOverlay;
import domain.web.page_objects_unified.overlays.NoticeOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.StudyComponentModel;

import java.util.Objects;

public class VerifyNotAvailabilityToStudyGroupFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel intakeModel;
    private final StudyComponentModel studyModel;
    private IIntakeItemRecordPage page;
    private IStudyOverlay studyOverlay;

    public VerifyNotAvailabilityToStudyGroupFeature(InboxComponentModel intakeModel, StudyComponentModel studyModel) {
        this.intakeModel = intakeModel;
        this.studyModel = studyModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, intakeModel);
    }

    @Override
    public void execute() {
        studyOverlay = page.getStudyComponent().openStudyOverlay();
        fillProduct();
        studyOverlay.openStudyBrowser();
        new NoticeOverlay().verifyNoRecordsFoundError();
    }

    private void fillProduct() {
        if (Objects.nonNull(studyModel.getProjectId()))
            studyOverlay.fillProjectId(studyModel.getProjectId());
        if (Objects.nonNull(studyModel.getProtocolId()))
            studyOverlay.fillProtocolId(studyModel.getProtocolId());
    }
}
